/**
 * DoConnect Dashboard Page JavaScript
 * 
 * Manages the main user dashboard displaying approved questions.
 * Handles question loading, search, filtering by category, and navigation.
 * Provides real-time question updates and search functionality.
 */
document.addEventListener('DOMContentLoaded', () => {
  // Import utility functions from common.js
  const {
    API,
    truncate,
    escapeHtml,
    formatDate,
    fetchJson,
    updateNavbarUser,
    bindLogout,
    requireUser,
  } = window.DoConnect;

  // Require authenticated user - redirects to login if not authenticated
  const auth = requireUser();
  if (!auth) return;

  /**
   * Application state object
   * Maintains questions list, filters, and loading state
   */
  const state = {
    questions: [], // All loaded questions
    filteredQuestions: [], // Questions after applying filters
    searchTerm: '', // Current search term
    selectedCategory: 'all', // Selected category filter
    isFetchingQuestions: false, // Flag to prevent duplicate requests
  };

  // Get DOM elements
  const dashboardSearch = document.getElementById('dashboard-search');
  const dashboardCategory = document.getElementById('dashboard-category');
  const questionsGrid = document.getElementById('questions-grid');
  const questionsEmpty = document.getElementById('questions-empty');
  const dashboardLoading = document.getElementById('dashboard-loading');

  // Initialize UI elements
  updateNavbarUser(); // Update navbar with current username
  bindLogout(); // Bind logout button functionality

  // Bind refresh button click handler
  const refreshBtn = document.querySelector(
    'button[data-action="refresh-questions"]'
  );
  if (refreshBtn) {
    refreshBtn.addEventListener('click', () => {
      // Reload questions with current search term if applicable
      loadQuestions({
        search: state.searchTerm.length >= 3 ? state.searchTerm : undefined,
      });
    });
  }

  // Bind search input handler - triggers search when 3+ characters entered
  if (dashboardSearch) {
    dashboardSearch.addEventListener('input', (event) => {
      const value = event.target.value.trim();
      state.searchTerm = value;

      // If search term is 3+ characters, perform API search
      if (value.length >= 3) {
        loadQuestions({ search: value });
      } else {
        // Otherwise, apply local filters to existing questions
        applyFilters();
        // If search cleared, reload all questions
        if (!value) {
          loadQuestions();
        }
      }
    });
  }

  // Bind category filter change handler
  if (dashboardCategory) {
    dashboardCategory.addEventListener('change', (event) => {
      state.selectedCategory = event.target.value;
      applyFilters(); // Apply category filter to existing questions
    });
  }

  // Bind click handler for question cards - navigates to answer page
  questionsGrid?.addEventListener('click', (event) => {
    const btn = event.target.closest('button[data-id]');
    if (!btn) return;
    const id = btn.dataset.id;
    if (!id) return;
    // Navigate to answer page with question ID
    window.location.href = `./answer.html?id=${encodeURIComponent(id)}`;
  });

  // Load questions on page load
  loadQuestions();

  /**
   * Loads questions from the API
   * Uses search API if search term provided, otherwise loads approved questions
   * @param {Object} options - Options object with optional 'search' property
   */
  async function loadQuestions(options = {}) {
    // Prevent duplicate concurrent requests
    if (state.isFetchingQuestions) return;
    state.isFetchingQuestions = true;
    toggleDashboardLoading(true);
    
    const { search } = options;
    // Determine which API endpoint to use based on search term
    const url =
      typeof search === 'string' && search.length >= 3
        ? API.questions.search(search)
        : API.questions.approved;

    try {
      // Use authenticated fetch if user is logged in
      const token = auth.token || window.DoConnect.getToken();
      let data;
      if (token) {
        data = await window.DoConnect.fetchJsonAuth(url, [], {});
      } else {
        data = await fetchJson(url, []);
      }
      // Update state with loaded questions
      state.questions = Array.isArray(data) ? data : [];
      // Apply current filters to loaded questions
      applyFilters();
    } finally {
      // Reset loading state
      state.isFetchingQuestions = false;
      toggleDashboardLoading(false);
    }
  }

  /**
   * Applies current filters (category and search) to questions
   * Updates filteredQuestions and re-renders the question grid
   */
  function applyFilters() {
    let list = [...state.questions];
    if (state.selectedCategory !== 'all') {
      list = list.filter(
        (q) =>
          (q.topic || '').toLowerCase() ===
          state.selectedCategory.toLowerCase()
      );
    }

    if (state.searchTerm && state.searchTerm.length < 3) {
      const term = state.searchTerm.toLowerCase();
      list = list.filter(
        (q) =>
          (q.title || '').toLowerCase().includes(term) ||
          (q.description || '').toLowerCase().includes(term)
      );
    }

    // Update filtered questions list
    state.filteredQuestions = list;
    // Re-render the question grid with filtered results
    renderQuestions();
  }

  /**
   * Renders the filtered questions to the DOM
   * Shows empty state if no questions match filters
   */
  function renderQuestions() {
    if (!questionsGrid || !questionsEmpty) return;
    const { filteredQuestions } = state;

    if (!filteredQuestions.length) {
      questionsGrid.innerHTML = '';
      questionsEmpty.classList.remove('hidden');
      return;
    }

    questionsEmpty.classList.add('hidden');
    questionsGrid.innerHTML = filteredQuestions
      .map(
        (question) => `
        <article class="question-card">
          <div class="question-topic">${escapeHtml(
            question.topic || 'General'
          )}</div>
          <h2 class="question-title">${escapeHtml(
            question.title || 'Untitled'
          )}</h2>
          <p>${escapeHtml(
            truncate(
              question.description || 'No description provided.',
              140
            )
          )}</p>
          <div class="question-meta">
            <span>${escapeHtml(question.postedBy || 'Anonymous')}</span>
            <span>${formatDate(question.postedAt)}</span>
          </div>
          <button class="btn btn-secondary" data-id="${question.id}">
            View Discussion
          </button>
        </article>`
      )
      .join('');
  }

  /**
   * Toggles the loading indicator visibility
   * @param {boolean} show - Whether to show the loading indicator
   */
  function toggleDashboardLoading(show) {
    dashboardLoading?.classList.toggle('hidden', !show);
  }
});


