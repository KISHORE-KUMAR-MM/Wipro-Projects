/**
 * DoConnect Answer Page JavaScript
 * 
 * Displays question details and answers, allows users to submit new answers.
 * Includes like functionality (client-side), answer rendering, and form submission.
 */
document.addEventListener('DOMContentLoaded', () => {
  // Import utility functions from common.js
  const {
    API,
    showStatus,
    hideStatus,
    setButtonLoading,
    formatDate,
    escapeHtml,
    fetchJson,
    updateNavbarUser,
    bindLogout,
    requireUser,
  } = window.DoConnect;

  // Require authenticated user - redirects to login if not authenticated
  const auth = requireUser();
  if (!auth) return;

  // Get question ID from URL parameters
  const params = new URLSearchParams(window.location.search);
  const questionId = params.get('id');
  // Redirect to dashboard if no question ID provided
  if (!questionId) {
    window.location.href = './dashboard.html';
    return;
  }

  const answerLoading = document.getElementById('answer-loading');
  const answerContent = document.getElementById('answer-content');
  const answerQuestion = document.getElementById('answer-question');
  const answersList = document.getElementById('answers-list');
  const answersEmpty = document.getElementById('answers-empty');
  const answerForm = document.getElementById('answer-form');
  const answerError = document.querySelector('[data-role="answer-error"]');
  const answerSuccess = document.querySelector('[data-role="answer-success"]');
  const answerSubmit = document.querySelector('[data-role="answer-submit"]');

  updateNavbarUser();
  bindLogout();

  if (answerSubmit && !answerSubmit.dataset.defaultLabel) {
    answerSubmit.dataset.defaultLabel = answerSubmit.textContent.trim();
  }

  // ======================================================
  // LIKE FUNCTIONALITY (Client-side using localStorage)
  // ======================================================
  
  /**
   * Retrieves like data for an answer from localStorage
   * @param {string|number} answerId - The answer ID
   * @returns {Object} Object with count and likedBy array
   */
  function getLikesForAnswer(answerId) {
    const likesKey = `answer_likes_${answerId}`;
    const likesData = localStorage.getItem(likesKey);
    if (!likesData) return { count: 0, likedBy: [] };
    try {
      return JSON.parse(likesData);
    } catch {
      return { count: 0, likedBy: [] };
    }
  }

  function toggleLike(answerId) {
    const likesKey = `answer_likes_${answerId}`;
    const currentLikes = getLikesForAnswer(answerId);
    const username = auth.username;
    
    const likedIndex = currentLikes.likedBy.indexOf(username);
    if (likedIndex > -1) {
      // Unlike
      currentLikes.likedBy.splice(likedIndex, 1);
      currentLikes.count = Math.max(0, currentLikes.count - 1);
    } else {
      // Like
      currentLikes.likedBy.push(username);
      currentLikes.count = currentLikes.count + 1;
    }
    
    localStorage.setItem(likesKey, JSON.stringify(currentLikes));
    return currentLikes;
  }

  /**
   * Checks if current user has liked an answer
   * @param {string|number} answerId - The answer ID
   * @returns {boolean} True if user has liked the answer
   */
  function isLikedByUser(answerId) {
    const currentLikes = getLikesForAnswer(answerId);
    return currentLikes.likedBy.includes(auth.username);
  }

  loadQuestionThread(questionId);

  if (answerForm) {
    answerForm.addEventListener('submit', async (event) => {
      event.preventDefault();
      hideStatus(answerError);
      hideStatus(answerSuccess);
      setButtonLoading(answerSubmit, true, 'Submitting...');

      const formData = new FormData(event.target);
      const answerText = formData.get('answerText');

      if (!answerText || !answerText.trim()) {
        showStatus(
          answerError,
          'Please write an answer before submitting.',
          'error'
        );
        setButtonLoading(answerSubmit, false);
        return;
      }

      try {
        const token = auth.token || window.DoConnect.getToken();
        const body = {
          questionId: parseInt(questionId, 10),
          answerText: answerText.trim(),
          answeredBy: auth.username,
          createdAt: new Date().toISOString(),
        };

        const headers = {
          'Content-Type': 'application/json',
        };
        
        if (token) {
          headers['Authorization'] = `Bearer ${token}`;
        }

        console.log('Submitting answer to:', API.answers.post);
        console.log('Request body:', body);
        console.log('Token present:', !!token);

        const response = await fetch(API.answers.post, {
          method: 'POST',
          headers: headers,
          body: JSON.stringify(body),
        });

        console.log('Response status:', response.status);
        console.log('Response ok:', response.ok);

        if (response.ok) {
          const responseData = await response.json();
          console.log('Answer submitted successfully:', responseData);
          
          showStatus(
            answerSuccess,
            'Answer submitted for review.',
            'success'
          );
          event.target.reset();
          
          // Reload answers after a short delay
          setTimeout(() => {
            loadQuestionThread(questionId);
          }, 1000);
        } else {
          const errorText = await response.text();
          console.error('Failed to submit answer:', {
            status: response.status,
            statusText: response.statusText,
            error: errorText
          });
          
          let errorMessage = 'Failed to submit answer. Please try again.';
          try {
            const errorData = JSON.parse(errorText);
            errorMessage = errorData.error || errorData.message || errorMessage;
          } catch (e) {
            if (errorText) {
              errorMessage = errorText.length > 100 
                ? errorText.substring(0, 100) + '...' 
                : errorText;
            }
          }
          
          if (response.status === 401 || response.status === 403) {
            errorMessage = 'Authentication required. Please log in again.';
            setTimeout(() => {
              window.location.href = './index.html';
            }, 2000);
          }
          
          showStatus(answerError, errorMessage, 'error');
        }
      } catch (error) {
        console.error('Error submitting answer:', error);
        let errorMessage = 'Unable to reach the server.';
        if (error.message) {
          errorMessage = error.message;
        }
        showStatus(answerError, errorMessage, 'error');
      } finally {
        setButtonLoading(answerSubmit, false);
      }
    });
  }

  async function loadQuestionThread(id) {
    if (!answerLoading || !answerContent) return;
    answerLoading.classList.remove('hidden');
    answerContent.classList.add('hidden');

    try {
      // Use authenticated fetch if available, otherwise use regular fetch
      const token = auth.token || window.DoConnect.getToken();
      let question, answers;
      
      if (token && window.DoConnect.fetchJsonAuth) {
        // Try authenticated fetch first
        try {
          [question, answers] = await Promise.all([
            window.DoConnect.fetchJsonAuth(API.questions.get(id), null, {}),
            window.DoConnect.fetchJsonAuth(API.answers.forQuestion(id), [], {}),
          ]);
        } catch (authError) {
          // Fallback to regular fetch if auth fails
          console.warn('Auth fetch failed, trying regular fetch:', authError);
          [question, answers] = await Promise.all([
            fetchJson(API.questions.get(id)),
            fetchJson(API.answers.forQuestion(id), []),
          ]);
        }
      } else {
        // Use regular fetch
        [question, answers] = await Promise.all([
          fetchJson(API.questions.get(id)),
          fetchJson(API.answers.forQuestion(id), []),
        ]);
      }

      if (!question) {
        throw new Error('Question not found');
      }

      renderQuestionDetails(question);
      renderAnswers(Array.isArray(answers) ? answers : []);
    } catch (error) {
      console.error('Error loading question thread:', error);
      if (answerQuestion) {
        answerQuestion.innerHTML =
          '<p class="status-message status-error">Unable to load question. Please check if the question exists and try again.</p>';
      }
      if (answersList) {
        answersList.innerHTML = '';
      }
      if (answersEmpty) {
        answersEmpty.classList.remove('hidden');
      }
    } finally {
      answerLoading.classList.add('hidden');
      answerContent.classList.remove('hidden');
    }
  }

  function renderQuestionDetails(question) {
    if (!answerQuestion) return;
    if (!question) {
      answerQuestion.innerHTML =
        '<p class="status-message status-error">Question not found.</p>';
      return;
    }

    answerQuestion.innerHTML = `
      <div class="question-card" style="border: none; box-shadow: none; padding: 0;">
        <div class="question-topic">${escapeHtml(
          question.topic || 'General'
        )}</div>
        <h1>${escapeHtml(question.title || 'Untitled')}</h1>
        <p>${escapeHtml(question.description || '')}</p>
        <div class="question-meta">
          <span>${escapeHtml(question.postedBy || 'Anonymous')}</span>
          <span>${formatDate(question.postedAt)}</span>
        </div>
      </div>
    `;
  }

  function renderAnswers(answers) {
    if (!answersList || !answersEmpty) return;
    if (!answers.length) {
      answersList.innerHTML = '';
      answersEmpty.classList.remove('hidden');
      return;
    }

    answersEmpty.classList.add('hidden');
    answersList.innerHTML = answers
      .map(
        (answer) => {
          const answerId = answer.id;
          const likesData = getLikesForAnswer(answerId);
          const isLiked = isLikedByUser(answerId);
          const likeCount = likesData.count || 0;
          
          return `
        <div class="answer-card" data-answer-id="${answerId}">
          <p>${escapeHtml(answer.answerText || '')}</p>
          <div class="question-meta" style="display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 0.5rem;">
            <div style="display: flex; gap: 1rem; align-items: center;">
              <span>${escapeHtml(answer.answeredBy || 'Anonymous')}</span>
              <span>${formatDate(answer.createdAt)}</span>
            </div>
            <button class="btn btn-ghost like-btn" 
                    data-action="like-answer" 
                    data-answer-id="${answerId}"
                    style="display: flex; align-items: center; gap: 0.5rem; padding: 0.5rem 1rem; ${isLiked ? 'color: #ef4444;' : ''}">
              <span style="font-size: 1.2rem;">${isLiked ? '❤️' : '🤍'}</span>
              <span data-role="like-count-${answerId}">${likeCount}</span>
            </button>
          </div>
        </div>`;
        }
      )
      .join('');
    
    // Bind like button event listeners
    document.querySelectorAll('[data-action="like-answer"]').forEach(btn => {
      btn.addEventListener('click', (e) => {
        e.preventDefault();
        const answerId = btn.dataset.answerId;
        if (!answerId) return;
        
        const updatedLikes = toggleLike(answerId);
        const isLiked = isLikedByUser(answerId);
        
        // Update button appearance
        const heartIcon = btn.querySelector('span:first-child');
        const countSpan = btn.querySelector(`[data-role="like-count-${answerId}"]`);
        
        if (heartIcon) {
          heartIcon.textContent = isLiked ? '❤️' : '🤍';
        }
        if (countSpan) {
          countSpan.textContent = updatedLikes.count;
        }
        
        // Update button style
        if (isLiked) {
          btn.style.color = '#ef4444';
        } else {
          btn.style.color = '';
        }
      });
    });
  }
});


