/**
 * DoConnect Admin Dashboard Page JavaScript
 * 
 * Comprehensive admin interface for managing questions, answers, and users.
 * Provides moderation capabilities including approve/reject, edit, delete operations.
 * Includes tab-based navigation, statistics, and real-time data updates.
 */
document.addEventListener('DOMContentLoaded', () => {
  // Import utility functions from common.js
  const {
    API,
    showStatus,
    hideStatus,
    fetchJsonAdminAuth,
    formatDate,
    escapeHtml,
    requireAdmin,
  } = window.DoConnect;

  // Require authenticated admin - redirects to admin login if not authenticated
  const auth = requireAdmin();
  if (!auth) return;
  
  // Debug: Log admin authentication info
  console.log('Admin dashboard loaded - Auth info:', {
    adminUsername: auth.adminUsername,
    hasAdminToken: !!auth.adminToken,
    tokenPreview: auth.adminToken ? auth.adminToken.substring(0, 20) + '...' : 'No token',
    tokenValid: auth.adminToken ? window.DoConnect.isTokenValid(auth.adminToken) : false
  });
  
  // Update token status indicator
  function updateTokenStatus() {
    const tokenStatusEl = document.querySelector('[data-role="token-status"]');
    if (!tokenStatusEl) return;
    
    const token = auth.adminToken || window.DoConnect.getAdminToken();
    if (!token) {
      tokenStatusEl.textContent = 'No Token';
      tokenStatusEl.style.background = '#ffcccc';
      return;
    }
    
    const isValid = window.DoConnect.isTokenValid(token);
    if (isValid) {
      try {
        const payload = JSON.parse(atob(token.split('.')[1]));
        const expiration = payload.exp * 1000;
        const now = Date.now();
        const timeLeft = expiration - now;
        const minutesLeft = Math.floor(timeLeft / 60000);
        
        if (minutesLeft > 30) {
          tokenStatusEl.textContent = `Token Valid (${minutesLeft}m left)`;
          tokenStatusEl.style.background = '#ccffcc';
        } else if (minutesLeft > 10) {
          tokenStatusEl.textContent = `Token Valid (${minutesLeft}m left)`;
          tokenStatusEl.style.background = '#ffffcc';
        } else {
          tokenStatusEl.textContent = `Token Expiring Soon (${minutesLeft}m left)`;
          tokenStatusEl.style.background = '#ffcccc';
        }
      } catch (e) {
        tokenStatusEl.textContent = 'Token Valid';
        tokenStatusEl.style.background = '#ccffcc';
      }
    } else {
      tokenStatusEl.textContent = 'Token Expired';
      tokenStatusEl.style.background = '#ffcccc';
    }
  }
  
  // Update token status on load and every minute
  //updateTokenStatus();
  //setInterval(updateTokenStatus, 60000); // Update every minute

  const state = {
    adminTab: 'questions',
    adminData: {
      pendingQuestions: [],
      pendingAnswers: [],
      allQuestions: [],
      users: [],
    },
    adminLoading: false,
  };

  const adminName = document.querySelector('[data-role="admin-name"]');
  const pendingQuestionsCount = document.querySelector(
    '[data-role="pending-questions-count"]'
  );
  const pendingAnswersCount = document.querySelector(
    '[data-role="pending-answers-count"]'
  );
  const adminLoading = document.getElementById('admin-loading');
  const adminContent = document.getElementById('admin-content');
  const adminBanner = document.querySelector('[data-role="admin-banner"]');

  if (adminName) {
    adminName.textContent = auth.adminUsername || 'Admin';
  }

  let adminBannerTimer;

  document.body.addEventListener('click', (event) => {
    const actionEl = event.target.closest('[data-action]');
    if (!actionEl) return;
    const action = actionEl.dataset.action;

    switch (action) {
      case 'admin-tab':
        state.adminTab = actionEl.dataset.tab || 'questions';
        updateAdminTabs();
        renderAdminContent();
        break;
      case 'approve-question':
        adminApproveQuestion(actionEl.dataset.id);
        break;
      case 'reject-question':
        adminRejectQuestion(actionEl.dataset.id);
        break;
      case 'edit-question':
        adminEditQuestion(actionEl.dataset.id);
        break;
      case 'delete-question':
        adminDeleteQuestion(actionEl.dataset.id);
        break;
      case 'approve-answer':
        adminApproveAnswer(actionEl.dataset.id);
        break;
      case 'reject-answer':
        adminRejectAnswer(actionEl.dataset.id);
        break;
      case 'toggle-user':
        adminToggleUser(actionEl.dataset.id, actionEl.dataset.status);
        break;
      case 'admin-refresh':
        loadAdminData();
        break;
      case 'admin-logout':
        logoutAdmin();
        break;
      case 'admin-cancel-add':
        // Handled in bindAddQuestionForm
        break;
      default:
        break;
    }
  });

  loadAdminData();

  async function loadAdminData() {
    if (state.adminLoading) return;
    state.adminLoading = true;
    adminLoading?.classList.remove('hidden');
    try {
      console.log('Loading admin data...');
      console.log('API endpoints:', {
        pendingQuestions: API.questions.pending,
        pendingAnswers: API.answers.pending,
        allQuestions: API.questions.all,
        allUsers: API.users.all
      });
      
      const token = auth.adminToken || window.DoConnect.getAdminToken();
      console.log('Token present:', !!token);
      
      const [pendingQuestions, pendingAnswers, allQuestions, users] =
        await Promise.all([
          fetchJsonAdminAuth(API.questions.pending, []).catch(err => {
            console.error('Error fetching pending questions:', err);
            return [];
          }),
          fetchJsonAdminAuth(API.answers.pending, []).catch(err => {
            console.error('Error fetching pending answers:', err);
            return [];
          }),
          fetchJsonAdminAuth(API.questions.all, []).catch(err => {
            console.error('Error fetching all questions:', err);
            return [];
          }),
          fetchJsonAdminAuth(API.users.all, []).catch(err => {
            console.error('Error fetching all users:', err);
            return [];
          }),
        ]);

      console.log('Data loaded:', {
        pendingQuestions: pendingQuestions?.length || 0,
        pendingAnswers: pendingAnswers?.length || 0,
        allQuestions: allQuestions?.length || 0,
        users: users?.length || 0
      });

      state.adminData = {
        pendingQuestions: Array.isArray(pendingQuestions) ? pendingQuestions : [],
        pendingAnswers: Array.isArray(pendingAnswers) ? pendingAnswers : [],
        allQuestions: Array.isArray(allQuestions) ? allQuestions : [],
        users: Array.isArray(users) ? users : [],
      };

      console.log('State updated:', {
        pendingQuestions: state.adminData.pendingQuestions.length,
        pendingAnswers: state.adminData.pendingAnswers.length,
        allQuestions: state.adminData.allQuestions.length,
        users: state.adminData.users.length
      });

      updateAdminStats();
      renderAdminContent();
    } catch (error) {
      console.error('Error loading admin data:', error);
      console.error('Error details:', {
        name: error.name,
        message: error.message,
        stack: error.stack
      });
      showAdminBanner('Failed to load admin data. Please check console for details.', 'error');
    } finally {
      state.adminLoading = false;
      adminLoading?.classList.add('hidden');
    }
  }

  function updateAdminStats() {
    if (pendingQuestionsCount) {
      pendingQuestionsCount.textContent =
        state.adminData.pendingQuestions.length;
    }
    if (pendingAnswersCount) {
      pendingAnswersCount.textContent = state.adminData.pendingAnswers.length;
    }
    
    // Update user count if element exists
    const userCountEl = document.querySelector('[data-role="users-count"]');
    if (userCountEl) {
      const totalUsers = state.adminData.users?.length || 0;
      userCountEl.textContent = totalUsers;
    }
    
    updateAdminTabs();
  }

  function updateAdminTabs() {
    document.querySelectorAll('[data-action="admin-tab"]').forEach((btn) => {
      btn.classList.toggle('active', btn.dataset.tab === state.adminTab);
    });
  }

  function renderAdminContent() {
    if (!adminContent) {
      console.error('adminContent element not found!');
      return;
    }
    
    const tab = state.adminTab;
    console.log('Rendering admin content for tab:', tab);
    console.log('Current state data:', {
      pendingQuestions: state.adminData.pendingQuestions?.length || 0,
      pendingAnswers: state.adminData.pendingAnswers?.length || 0,
      allQuestions: state.adminData.allQuestions?.length || 0,
      users: state.adminData.users?.length || 0
    });
    
    let content = '';

    if (tab === 'questions') {
      content = renderPendingQuestions(state.adminData.pendingQuestions);
    } else if (tab === 'answers') {
      content = renderPendingAnswers(state.adminData.pendingAnswers);
    } else if (tab === 'all') {
      content = renderAllQuestions(state.adminData.allQuestions);
      console.log('All questions content length:', content.length);
    } else if (tab === 'add-question') {
      content = renderAddQuestionForm();
    } else if (tab === 'users') {
      content = renderUsers(state.adminData.users);
      console.log('Users content length:', content.length);
    } else {
      content = '<p>Unknown tab selected.</p>';
    }

    adminContent.innerHTML = content || '<p>No data available.</p>';
    console.log('Content rendered, innerHTML length:', adminContent.innerHTML.length);
    
    // Bind form if add-question tab is active
    if (tab === 'add-question') {
      bindAddQuestionForm();
    }
  }

  function renderPendingQuestions(questions = []) {
    if (!questions || !Array.isArray(questions) || questions.length === 0) {
      return '<div class="panel"><p>No pending questions 🎉</p></div>';
    }

    return `<div class="admin-list">
      ${questions
        .map(
          (q) => `
          <div class="admin-card">
            <header>
              <strong>${escapeHtml(q.title || 'Untitled')}</strong>
              <span class="badge badge-info">${escapeHtml(
                q.topic || 'General'
              )}</span>
            </header>
            <p>${escapeHtml(q.description || '')}</p>
            <div class="question-meta">
              <span>${escapeHtml(q.postedBy || 'Anonymous')}</span>
              <span>${formatDate(q.postedAt)}</span>
            </div>
            <div class="admin-actions">
              <button class="btn btn-primary" data-action="approve-question" data-id="${
                q.id
              }">Approve</button>
              <button class="btn btn-danger" data-action="reject-question" data-id="${
                q.id
              }">Reject</button>
            </div>
          </div>`
        )
        .join('')}
    </div>`;
  }

  function renderPendingAnswers(answers = []) {
    if (!answers || !Array.isArray(answers) || answers.length === 0) {
      return '<div class="panel"><p>No pending answers.</p></div>';
    }

    return `<div class="admin-list">
      ${answers
        .map(
          (answer) => `
          <div class="admin-card">
            <header>
              <strong>${escapeHtml(answer.questionTitle || 'Question')}</strong>
              <span class="badge badge-muted">Answer by ${escapeHtml(
                answer.answeredBy || 'User'
              )}</span>
            </header>
            <p>${escapeHtml(answer.answerText || '')}</p>
            <div class="question-meta">
              <span>${formatDate(answer.createdAt)}</span>
            </div>
            <div class="admin-actions">
              <button class="btn btn-primary" data-action="approve-answer" data-id="${
                answer.id
              }">Approve</button>
              <button class="btn btn-danger" data-action="reject-answer" data-id="${
                answer.id
              }">Reject</button>
            </div>
          </div>`
        )
        .join('')}
    </div>`;
  }

  function renderAllQuestions(questions = []) {
    console.log('Rendering all questions:', questions?.length || 0);
    
    if (!questions || !Array.isArray(questions) || questions.length === 0) {
      return '<div class="panel"><p>No questions found. Questions will appear here once they are created.</p></div>';
    }

    return `<div class="admin-list">
      ${questions
        .map(
          (q) => `
          <div class="admin-card">
            <header>
              <strong>${escapeHtml(q.title || 'Untitled')}</strong>
              <span class="badge badge-info">${escapeHtml(
                q.topic || 'General'
              )}</span>
              ${q.status ? `<span class="badge ${q.status === 'APPROVED' ? 'badge-success' : q.status === 'PENDING' ? 'badge-warning' : 'badge-muted'}">${escapeHtml(q.status)}</span>` : ''}
            </header>
            <p>${escapeHtml(q.description || '')}</p>
            <div class="question-meta">
              <span>${escapeHtml(q.postedBy || 'Anonymous')}</span>
              <span>${formatDate(q.postedAt)}</span>
            </div>
            <div class="admin-actions">
              <button class="btn btn-secondary" data-action="edit-question" data-id="${
                q.id
              }">Edit</button>
              <button class="btn btn-danger" data-action="delete-question" data-id="${
                q.id
              }">Delete</button>
            </div>
          </div>`
        )
        .join('')}
    </div>`;
  }

  function renderAddQuestionForm() {
    return `
      <div class="panel">
        <div class="status-message status-error hidden" data-role="add-question-error"></div>
        <div class="status-message status-success hidden" data-role="add-question-success"></div>
        <form id="admin-add-question-form" class="form-grid">
          <div class="form-group">
            <label for="admin-question-topic">Topic *</label>
            <select id="admin-question-topic" name="topic" required>
              <option value="">Select topic</option>
              <option value="Technology">Technology</option>
              <option value="Science">Science</option>
              <option value="Health">Health</option>
              <option value="Business">Business</option>
              <option value="Education">Education</option>
              <option value="Other">Other</option>
            </select>
          </div>
          <div class="form-group">
            <label for="admin-question-title">Title *</label>
            <input id="admin-question-title" name="title" placeholder="Short descriptive title" required />
          </div>
          <div class="form-group">
            <label for="admin-question-description">Question Description *</label>
            <textarea id="admin-question-description" name="description" rows="6" required></textarea>
            <span class="char-count" data-role="admin-question-char-count">0 / 2000</span>
          </div>
          <div class="form-group" style="flex-direction: row; gap: 0.75rem">
            <button type="submit" class="btn btn-primary" data-role="admin-add-question-submit">Add Question</button>
            <button type="button" class="btn btn-secondary" data-action="admin-cancel-add">Cancel</button>
          </div>
        </form>
      </div>
    `;
  }

  function bindAddQuestionForm() {
    const form = document.getElementById('admin-add-question-form');
    const errorEl = document.querySelector('[data-role="add-question-error"]');
    const successEl = document.querySelector('[data-role="add-question-success"]');
    const submitBtn = document.querySelector('[data-role="admin-add-question-submit"]');
    const descriptionEl = document.getElementById('admin-question-description');
    const charCountEl = document.querySelector('[data-role="admin-question-char-count"]');
    
    if (!form) return;
    
    // Character count for description
    if (descriptionEl && charCountEl) {
      const updateCharCount = () => {
        const value = descriptionEl.value || '';
        const truncated = value.slice(0, 2000);
        if (truncated !== value) {
          descriptionEl.value = truncated;
        }
        charCountEl.textContent = `${truncated.length} / 2000`;
      };
      descriptionEl.addEventListener('input', updateCharCount);
      updateCharCount();
    }
    
    // Cancel button
    const cancelBtn = document.querySelector('[data-action="admin-cancel-add"]');
    if (cancelBtn) {
      cancelBtn.addEventListener('click', () => {
        form.reset();
        if (charCountEl) charCountEl.textContent = '0 / 2000';
        hideStatus(errorEl);
        hideStatus(successEl);
      });
    }
    
    // Form submission
    form.addEventListener('submit', async (event) => {
      event.preventDefault();
      hideStatus(errorEl);
      hideStatus(successEl);
      
      const formData = new FormData(form);
      const payload = Object.fromEntries(formData.entries());
      
      if (!payload.title || !payload.topic || !payload.description) {
        showStatus(errorEl, 'Please fill in all required fields.', 'error');
        return;
      }
      
      // Set button loading
      const defaultLabel = submitBtn.textContent;
      submitBtn.disabled = true;
      submitBtn.textContent = 'Adding...';
      
      try {
        const token = auth.adminToken || window.DoConnect.getAdminToken();
        
        if (!token || !window.DoConnect.isTokenValid(token)) {
          throw new Error('Session expired. Please log in again.');
        }
        
        const body = {
          ...payload,
          postedBy: auth.adminUsername || 'Admin',
          status: 'APPROVED' // Admin-created questions are auto-approved
        };
        
        const response = await fetch(API.questions.ask, {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
          },
          body: JSON.stringify(body)
        });
        
        if (!response.ok) {
          const errorText = await response.text();
          let errorMessage = 'Failed to add question.';
          try {
            const errorData = JSON.parse(errorText);
            errorMessage = errorData.error || errorData.message || errorMessage;
          } catch (e) {
            if (errorText) errorMessage = errorText;
          }
          throw new Error(errorMessage);
        }
        
        const question = await response.json();
        
        // Update status to APPROVED (since admin created it)
        if (question.id) {
          try {
            await fetch(API.questions.approve(question.id), {
              method: 'PUT',
              headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
              },
              body: JSON.stringify({ approvedBy: auth.adminUsername || 'Admin' })
            });
          } catch (e) {
            console.warn('Failed to auto-approve question:', e);
          }
        }
        
        showStatus(successEl, 'Question added successfully and approved!', 'success');
        form.reset();
        if (charCountEl) charCountEl.textContent = '0 / 2000';
        
        // Refresh questions list
        setTimeout(() => {
          loadAdminData();
          state.adminTab = 'all';
          updateAdminTabs();
          renderAdminContent();
        }, 1500);
        
      } catch (error) {
        console.error('Error adding question:', error);
        showStatus(errorEl, error.message || 'Failed to add question. Please try again.', 'error');
      } finally {
        submitBtn.disabled = false;
        submitBtn.textContent = defaultLabel;
      }
    });
  }

  function renderUsers(users = []) {
    console.log('Rendering users:', users?.length || 0);
    
    if (!users || !Array.isArray(users) || users.length === 0) {
      return '<div class="panel"><p>No users found. Users will appear here once they register.</p></div>';
    }

    const activeUsers = users.filter(u => u.status === 'ACTIVE').length;
    const inactiveUsers = users.filter(u => u.status === 'INACTIVE' || !u.status).length;

    return `
      <div class="panel" style="margin-bottom: 1.5rem;">
        <div style="display: flex; gap: 1rem; flex-wrap: wrap;">
          <div class="question-card" style="flex: 1; min-width: 150px;">
            <p class="muted">Total Users</p>
            <h2>${users.length}</h2>
          </div>
          <div class="question-card" style="flex: 1; min-width: 150px;">
            <p class="muted">Active Users</p>
            <h2 style="color: #22c55e;">${activeUsers}</h2>
          </div>
          <div class="question-card" style="flex: 1; min-width: 150px;">
            <p class="muted">Inactive Users</p>
            <h2 style="color: #6b7280;">${inactiveUsers}</h2>
          </div>
        </div>
      </div>
      <div class="admin-list">
        ${users
          .map(
            (user) => {
              const isActive = user.status === 'ACTIVE';
              const statusBadgeClass = isActive ? 'badge-success' : 'badge-muted';
              const statusText = isActive ? 'ACTIVE' : (user.status || 'INACTIVE');
              const buttonText = isActive ? 'Deactivate' : 'Activate';
              const buttonClass = isActive ? 'btn btn-warning' : 'btn btn-primary';
              
              return `
              <div class="admin-card">
                <header>
                  <strong>${escapeHtml(user.username || 'Unknown')}</strong>
                  <span class="badge badge-info">${escapeHtml(
                    user.role || 'User'
                  )}</span>
                  <span class="badge ${statusBadgeClass}">${escapeHtml(statusText)}</span>
                </header>
                <div style="margin: 0.75rem 0;">
                  <p><strong>Email:</strong> ${escapeHtml(user.email || 'N/A')}</p>
                  ${user.id ? `<p><strong>User ID:</strong> ${escapeHtml(user.id)}</p>` : ''}
                  ${user.createdAt ? `<p><strong>Registered:</strong> ${formatDate(user.createdAt)}</p>` : ''}
                </div>
                <div class="admin-actions">
                  <button class="${buttonClass}"
                    data-action="toggle-user"
                    data-id="${user.id}"
                    data-status="${user.status || 'INACTIVE'}">
                    ${buttonText}
                  </button>
                </div>
              </div>`;
            }
          )
          .join('')}
      </div>`;
  }

  function logoutAdmin() {
    localStorage.removeItem('admin');
    localStorage.removeItem('adminUsername');
    window.location.href = './admin-login.html';
  }

  async function adminApproveQuestion(id) {
    if (!id) return;
    
    // Validate token before action
    const token = auth.adminToken || window.DoConnect.getAdminToken();
    if (!token || !window.DoConnect.isTokenValid(token)) {
      showAdminBanner('Session expired. Please log in again.', 'error');
      setTimeout(() => {
        window.location.href = './admin-login.html';
      }, 2000);
      return;
    }
    
    const username = auth.adminUsername || localStorage.getItem('adminUsername') || 'Admin';
    console.log('Approving question:', id, 'by:', username);
    await adminAction(
      API.questions.approve(id),
      'Question approved.',
      {
        method: 'PUT',
        body: JSON.stringify({ approvedBy: username }),
      }
    );
  }

  async function adminRejectQuestion(id) {
    if (!id) return;
    
    // Validate token before action
    const token = auth.adminToken || window.DoConnect.getAdminToken();
    if (!token || !window.DoConnect.isTokenValid(token)) {
      showAdminBanner('Session expired. Please log in again.', 'error');
      setTimeout(() => {
        window.location.href = './admin-login.html';
      }, 2000);
      return;
    }
    
    const username = auth.adminUsername || localStorage.getItem('adminUsername') || 'Admin';
    console.log('Rejecting question:', id, 'by:', username);
    await adminAction(
      API.questions.reject(id),
      'Question rejected.',
      {
        method: 'PUT',
        body: JSON.stringify({ rejectedBy: username }),
      }
    );
  }

  async function adminEditQuestion(id) {
    if (!id) return;
    
    // Validate token
    const token = auth.adminToken || window.DoConnect.getAdminToken();
    if (!token || !window.DoConnect.isTokenValid(token)) {
      showAdminBanner('Session expired. Please log in again.', 'error');
      setTimeout(() => {
        window.location.href = './admin-login.html';
      }, 2000);
      return;
    }
    
    const question = state.adminData.allQuestions.find(
      (q) => String(q.id) === String(id)
    );
    
    if (!question) {
      showAdminBanner('Question not found.', 'error');
      return;
    }
    
    // Create a simple edit form using prompts
    const newTitle = window.prompt('Question Title:', question.title || '');
    if (newTitle === null) return; // User cancelled
    
    const newTopic = window.prompt('Question Topic (Technology, Science, Health, Business, Education, Other):', question.topic || '');
    if (newTopic === null) return; // User cancelled
    
    const newDescription = window.prompt('Question Description:', question.description || '');
    if (newDescription === null) return; // User cancelled
    
    if (!newTitle.trim() || !newDescription.trim()) {
      showAdminBanner('Title and description are required.', 'error');
      return;
    }

    await adminAction(
      API.questions.update(id),
      'Question updated successfully.',
      {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ 
          title: newTitle.trim(),
          topic: newTopic.trim() || 'Other',
          description: newDescription.trim()
        }),
      },
      true
    );
  }

  async function adminDeleteQuestion(id) {
    if (!id) return;
    if (!window.confirm('Delete this question permanently?')) return;
    await adminAction(
      API.questions.delete(id),
      'Question deleted.',
      { method: 'DELETE' }
    );
  }

  async function adminApproveAnswer(id) {
    if (!id) return;
    
    // Validate token before action
    const token = auth.adminToken || window.DoConnect.getAdminToken();
    if (!token || !window.DoConnect.isTokenValid(token)) {
      showAdminBanner('Session expired. Please log in again.', 'error');
      setTimeout(() => {
        window.location.href = './admin-login.html';
      }, 2000);
      return;
    }
    
    const username = auth.adminUsername || localStorage.getItem('adminUsername') || 'Admin';
    console.log('Approving answer:', id, 'by:', username);
    await adminAction(
      API.answers.approve(id),
      'Answer approved.',
      {
        method: 'PUT',
        body: JSON.stringify({ approvedBy: username }),
      }
    );
  }

  async function adminRejectAnswer(id) {
    if (!id) return;
    
    // Validate token before action
    const token = auth.adminToken || window.DoConnect.getAdminToken();
    if (!token || !window.DoConnect.isTokenValid(token)) {
      showAdminBanner('Session expired. Please log in again.', 'error');
      setTimeout(() => {
        window.location.href = './admin-login.html';
      }, 2000);
      return;
    }
    
    const username = auth.adminUsername || localStorage.getItem('adminUsername') || 'Admin';
    console.log('Rejecting answer:', id, 'by:', username);
    await adminAction(
      API.answers.reject(id),
      'Answer rejected.',
      {
        method: 'PUT',
        body: JSON.stringify({ rejectedBy: username }),
      }
    );
  }

  async function adminToggleUser(id, currentStatus) {
    if (!id) {
      showAdminBanner('Invalid user ID. Cannot toggle status.', 'error');
      return;
    }
    
    // Validate token before action
    const token = auth.adminToken || window.DoConnect.getAdminToken();
    if (!token || !window.DoConnect.isTokenValid(token)) {
      showAdminBanner('Session expired. Please log in again.', 'error');
      setTimeout(() => {
        window.location.href = './admin-login.html';
      }, 2000);
      return;
    }
    
    const nextStatus = currentStatus === 'ACTIVE' ? 'INACTIVE' : 'ACTIVE';
    const actionText = nextStatus === 'ACTIVE' ? 'activated' : 'deactivated';
    
    console.log('Toggling user status:', {
      userId: id,
      currentStatus: currentStatus,
      nextStatus: nextStatus
    });
    
    await adminAction(
      API.users.toggle(id),
      `User ${actionText} successfully.`,
      {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ status: nextStatus }),
      },
      true
    );
  }

  async function adminAction(
    url,
    successMessage,
    options = {},
    reloadUsersOnly = false
  ) {
    try {
      // Always get fresh token
      const token = window.DoConnect.getAdminToken();
      
      if (!token) {
        console.error('No admin token found! Redirecting to login...');
        showAdminBanner('Session expired. Please log in again.', 'error');
        setTimeout(() => {
          window.location.href = './admin-login.html';
        }, 2000);
        return;
      }

      console.log('Admin action - URL:', url);
      console.log('Admin action - Token present:', !!token);
      console.log('Admin action - Token preview:', token.substring(0, 20) + '...');
      console.log('Admin action - Method:', options.method || 'PUT');
      console.log('Admin action - Body:', options.body);

      const config = {
        method: options.method || 'PUT',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`,
          ...options.headers,
        },
        body: options.body,
      };
      
      // Ensure Authorization header is set (in case options.headers overwrote it)
      if (!config.headers['Authorization']) {
        config.headers['Authorization'] = `Bearer ${token}`;
      }
      
      if (!config.body && Object.keys(config.headers).length === 1 && config.headers['Content-Type']) {
        delete config.headers['Content-Type'];
      }

      console.log('Admin action - Request config:', {
        method: config.method,
        url: url,
        headers: { ...config.headers, Authorization: 'Bearer ***' },
        hasBody: !!config.body
      });

      const response = await fetch(url, config);
      
      console.log('Admin action - Response status:', response.status);
      console.log('Admin action - Response ok:', response.ok);
      
      if (!response.ok) {
        const errorText = await response.text();
        console.error('Admin action failed:', {
          status: response.status,
          statusText: response.statusText,
          error: errorText,
          url: url
        });
        
        let errorMessage = 'Action failed. Please try again.';
        try {
          const errorData = JSON.parse(errorText);
          errorMessage = errorData.error || errorData.message || errorMessage;
        } catch (e) {
          if (errorText) {
            errorMessage = errorText.length > 100 ? errorText.substring(0, 100) + '...' : errorText;
          }
        }
        
        if (response.status === 401 || response.status === 403) {
          errorMessage = 'Authentication failed. Please log in again.';
          setTimeout(() => {
            window.location.href = './admin-login.html';
          }, 2000);
        } else if (response.status === 500) {
          errorMessage = 'Server error occurred. Please check the backend logs and try again.';
          console.error('Server error details:', {
            url: url,
            method: config.method,
            error: errorText
          });
        }
        
        showAdminBanner(errorMessage, 'error');
        return;
      }
      
      const responseData = await response.text();
      console.log('Admin action - Response data:', responseData);
      
      showAdminBanner(successMessage, 'success');
      if (reloadUsersOnly) {
        if (url.includes('/users/') || url.includes('/status/')) {
          console.log('Reloading users after status change...');
          try {
            const users = await fetchJsonAdminAuth(API.users.all, []);
            state.adminData.users = Array.isArray(users) ? users : [];
            console.log('Users reloaded:', state.adminData.users.length);
            // Only re-render if we're on the users tab
            if (state.adminTab === 'users') {
              renderAdminContent();
            }
          } catch (error) {
            console.error('Error reloading users:', error);
            // Still show success but log the error
          }
        } else if (url.includes('/questions/update') || url.includes('/question/update')) {
          const allQuestions = await fetchJsonAdminAuth(API.questions.all, []);
          state.adminData.allQuestions = Array.isArray(allQuestions) ? allQuestions : [];
          if (state.adminTab === 'all') {
            renderAdminContent();
          }
        } else {
          renderAdminContent();
        }
      } else {
        loadAdminData();
      }
    } catch (error) {
      console.error('Admin action error:', {
        name: error.name,
        message: error.message,
        stack: error.stack
      });
      
      let errorMessage = 'Action failed. Please try again.';
      if (error.message && error.message.includes('fetch')) {
        errorMessage = 'Unable to connect to server. Please check your connection.';
      } else if (error.message) {
        errorMessage = error.message;
      }
      
      showAdminBanner(errorMessage, 'error');
    }
  }

  function showAdminBanner(message, type = 'success') {
    if (!adminBanner) return;
    adminBanner.textContent = message;
    adminBanner.classList.remove('hidden');
    adminBanner.classList.toggle('status-error', type === 'error');
    adminBanner.classList.toggle('status-success', type === 'success');
    clearTimeout(adminBannerTimer);
    adminBannerTimer = setTimeout(() => {
      adminBanner.classList.add('hidden');
    }, 2500);
  }
});


