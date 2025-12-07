/**
 * DoConnect Common JavaScript Utilities
 * 
 * This file provides shared functionality used across all pages in the DoConnect application.
 * It includes API endpoint definitions, authentication helpers, utility functions, and
 * common UI manipulation functions.
 * 
 * All functions are exposed through the global window.DoConnect object.
 */
(function () {
  // ======================================================
  // API ENDPOINT CONFIGURATION
  // ======================================================
  // API Gateway base URL - All requests go through the gateway for routing
  const API_BASE_URL = 'http://localhost:9000';
  
  /**
   * API endpoint definitions organized by service/feature
   * All endpoints route through the API Gateway at port 9000
   */
  const API = {
    auth: {
      login: `${API_BASE_URL}/api/auth/login`,
      register: `${API_BASE_URL}/api/auth/register`,
    },
    adminAuth: `${API_BASE_URL}/api/admin/auth/login`,
    questions: {
      approved: `${API_BASE_URL}/api/questions/approved`,
      pending: `${API_BASE_URL}/api/questions/pending`,
      search: (term) => `${API_BASE_URL}/api/questions/search?keyword=${encodeURIComponent(term)}`,
      ask: `${API_BASE_URL}/api/questions/ask`,
      get: (id) => `${API_BASE_URL}/api/questions/${id}`,
      all: `${API_BASE_URL}/api/questions/all`,
      approve: (id) => `${API_BASE_URL}/api/questions/approve/${id}`,
      reject: (id) => `${API_BASE_URL}/api/questions/reject/${id}`,
      update: (id) => `${API_BASE_URL}/api/questions/update/${id}`,
      delete: (id) => `${API_BASE_URL}/api/questions/${id}`,
    },
    answers: {
      forQuestion: (id) => `${API_BASE_URL}/api/answers/question/${id}`,
      post: `${API_BASE_URL}/api/answers/post`,
      pending: `${API_BASE_URL}/api/answers/pending`,
      approve: (id) => `${API_BASE_URL}/api/answers/approve/${id}`,
      reject: (id) => `${API_BASE_URL}/api/answers/reject/${id}`,
    },
    users: {
      all: `${API_BASE_URL}/api/users/all`,
      toggle: (id) => `${API_BASE_URL}/api/users/status/${id}`,
    },
    chat: {
      history: (sessionId) => `${API_BASE_URL}/api/chat/history/${sessionId}`,
      userMessages: (username) => `${API_BASE_URL}/api/chat/user/${username}`,
      // WebSocket: For now, connect directly to ChatService. 
      // Spring Cloud Gateway WebSocket support requires additional configuration.
      websocket: 'ws://localhost:8084/ws',
    },
  };

  // ======================================================
  // UI UTILITY FUNCTIONS
  // ======================================================
  
  /**
   * Displays a status message in the specified element
   * @param {HTMLElement} element - The element to display the message in
   * @param {string} message - The message text to display
   * @param {string} type - The message type: 'error' or 'success'
   */
  function showStatus(element, message, type) {
    if (!element) return;
    element.textContent = message;
    element.classList.remove('hidden');
    element.classList.toggle('status-error', type === 'error');
    element.classList.toggle('status-success', type === 'success');
  }

  /**
   * Hides a status message element
   * @param {HTMLElement} element - The element to hide
   */
  function hideStatus(element) {
    element?.classList.add('hidden');
  }

  /**
   * Formats a date string into a readable format
   * @param {string} dateString - ISO date string to format
   * @returns {string} Formatted date string or 'N/A' if invalid
   */
  function formatDate(dateString) {
    if (!dateString) return 'N/A';
    const date = new Date(dateString);
    if (Number.isNaN(date.getTime())) return 'N/A';
    return date.toLocaleDateString('en-US', {
      month: 'short',
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit',
    });
  }

  /**
   * Truncates text to a specified length with ellipsis
   * @param {string} text - Text to truncate
   * @param {number} length - Maximum length before truncation
   * @returns {string} Truncated text with ellipsis if needed
   */
  function truncate(text, length) {
    if (!text) return '';
    return text.length > length ? `${text.slice(0, length)}…` : text;
  }

  /**
   * Escapes HTML special characters to prevent XSS attacks
   * @param {string} value - String to escape
   * @returns {string} Escaped string safe for HTML insertion
   */
  function escapeHtml(value) {
    return (value || '')
      .toString()
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;');
  }

  /**
   * Fetches JSON data from a URL with error handling
   * @param {string} url - URL to fetch from
   * @param {*} fallback - Value to return if fetch fails (default: null)
   * @returns {Promise<*>} Parsed JSON data or fallback value
   */
  async function fetchJson(url, fallback = null) {
    try {
      const response = await fetch(url);
      if (!response.ok) {
        throw new Error(`Request failed: ${response.status}`);
      }
      return await response.json();
    } catch (error) {
      console.warn('Request failed', error);
      return fallback;
    }
  }

  /**
   * Safely parses a JSON string, returning null on error
   * @param {string} value - JSON string to parse
   * @returns {Object|null} Parsed object or null if parsing fails
   */
  function safeParse(value) {
    if (!value) return null;
    try {
      return JSON.parse(value);
    } catch {
      return null;
    }
  }

  /**
   * Sets a button's loading state (disabled with loading text)
   * @param {HTMLButtonElement} button - Button element to modify
   * @param {boolean} loading - Whether button should be in loading state
   * @param {string} loadingLabel - Text to show while loading (default: 'Loading...')
   */
  function setButtonLoading(button, loading, loadingLabel = 'Loading...') {
    if (!button) return;
    const defaultLabel = button.dataset.defaultLabel || button.textContent;
    if (loading) {
      button.disabled = true;
      button.textContent = loadingLabel;
    } else {
      button.disabled = false;
      button.textContent = defaultLabel;
    }
  }

  // ======================================================
  // JWT TOKEN MANAGEMENT
  // ======================================================
  
  /**
   * Retrieves the JWT token from localStorage
   * @returns {string|null} JWT token or null if not found
   */
  function getToken() {
    return localStorage.getItem('token') || null;
  }

  /**
   * Stores or removes the JWT token in localStorage
   * @param {string|null} token - JWT token to store, or null to remove
   */
  function setToken(token) {
    if (token) {
      localStorage.setItem('token', token);
    } else {
      localStorage.removeItem('token');
    }
  }

  /**
   * Validates if a JWT token is still valid (not expired)
   * Note: This only checks expiration, not signature verification
   * @param {string} token - JWT token to validate
   * @returns {boolean} True if token exists and is not expired
   */
  function isTokenValid(token) {
    if (!token) return false;
    try {
      // Decode JWT without verification (just to check expiration)
      const payload = JSON.parse(atob(token.split('.')[1]));
      const expiration = payload.exp * 1000; // Convert to milliseconds
      return Date.now() < expiration;
    } catch (error) {
      console.warn('Invalid token format:', error);
      return false;
    }
  }

  /**
   * Clears all authentication data from localStorage
   * Removes token, user data, username, and role
   */
  function clearAuth() {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    localStorage.removeItem('username');
    localStorage.removeItem('role');
  }

  // ======================================================
  // AUTHENTICATED FETCH FUNCTIONS
  // ======================================================
  
  /**
   * Performs an authenticated fetch request with JWT token
   * Automatically redirects to login if token is missing or invalid
   * @param {string} url - URL to fetch from
   * @param {Object} options - Fetch options (headers, method, body, etc.)
   * @returns {Promise<Response>} Fetch response
   * @throws {Error} If authentication fails
   */
  async function fetchAuth(url, options = {}) {
    const token = getToken();
    
    // Validate token before making request
    if (!token || !isTokenValid(token)) {
      clearAuth();
      if (window.location.pathname !== '/frontend/index.html' && 
          window.location.pathname !== '/index.html') {
        window.location.href = './index.html';
      }
      throw new Error('Authentication required. Please log in again.');
    }

    const headers = {
      'Content-Type': 'application/json',
      ...options.headers,
      'Authorization': `Bearer ${token}`,
    };

    const response = await fetch(url, {
      ...options,
      headers,
    });

    // Handle 401 Unauthorized - token expired or invalid
    if (response.status === 401) {
      clearAuth();
      if (window.location.pathname !== '/frontend/index.html' && 
          window.location.pathname !== '/index.html') {
        window.location.href = './index.html';
      }
      throw new Error('Session expired. Please log in again.');
    }

    return response;
  }

  /**
   * Performs an authenticated fetch and returns parsed JSON
   * @param {string} url - URL to fetch from
   * @param {*} fallback - Value to return if fetch fails
   * @param {Object} options - Fetch options
   * @returns {Promise<*>} Parsed JSON data or fallback value
   */
  async function fetchJsonAuth(url, fallback = null, options = {}) {
    try {
      const response = await fetchAuth(url, options);
      if (!response.ok) {
        throw new Error(`Request failed: ${response.status}`);
      }
      return await response.json();
    } catch (error) {
      if (error.message.includes('Authentication') || error.message.includes('Session expired')) {
        throw error; // Re-throw auth errors
      }
      console.warn('Request failed', error);
      return fallback;
    }
  }

  // ======================================================
  // USER MANAGEMENT
  // ======================================================
  
  /**
   * Retrieves current user information from localStorage
   * @returns {Object} User object with username, user, role, and token
   */
  function getCurrentUser() {
    const username = localStorage.getItem('username') || '';
    const user = safeParse(localStorage.getItem('user'));
    const role = localStorage.getItem('role') || '';
    const token = getToken();
    return { username, user, role, token };
  }

  /**
   * Requires a valid authenticated user, redirects to login if not authenticated
   * @returns {Object|null} Current user object or null if not authenticated
   */
  function requireUser() {
    const { username, token } = getCurrentUser();
    
    // Check if token exists and is valid
    if (!token || !isTokenValid(token)) {
      clearAuth();
      window.location.href = './index.html';
      return null;
    }
    
    if (!username) {
      window.location.href = './index.html';
      return null;
    }
    
    return getCurrentUser();
  }

  /**
   * Retrieves admin JWT token from localStorage
   * Falls back to regular token if admin token not found
   * @returns {string|null} Admin token or null
   */
  function getAdminToken() {
    return localStorage.getItem('adminToken') || localStorage.getItem('token') || null;
  }

  /**
   * Retrieves current admin information from localStorage
   * @returns {Object} Admin object with adminUsername, admin, and adminToken
   */
  function getCurrentAdmin() {
    const adminUsername = localStorage.getItem('adminUsername') || '';
    const admin = safeParse(localStorage.getItem('admin'));
    const adminToken = getAdminToken();
    return { adminUsername, admin, adminToken };
  }

  /**
   * Requires a valid authenticated admin, redirects to admin login if not authenticated
   * @returns {Object|null} Current admin object or null if not authenticated
   */
  function requireAdmin() {
    const { adminUsername, admin, adminToken } = getCurrentAdmin();
    if (!adminUsername) {
      window.location.href = './admin-login.html';
      return null;
    }
    
    // Validate admin token expiration (tokens expire in 1 hour = 3600000ms)
    if (adminToken && !isTokenValid(adminToken)) {
      console.warn('Admin token has expired. Redirecting to login...');
      localStorage.removeItem('adminToken');
      localStorage.removeItem('admin');
      localStorage.removeItem('adminUsername');
      window.location.href = './admin-login.html';
      return null;
    }
    
    return { adminUsername, admin, adminToken };
  }

  // ======================================================
  // ADMIN AUTHENTICATED FETCH FUNCTIONS
  // ======================================================
  
  /**
   * Performs an authenticated fetch request with admin JWT token
   * Automatically redirects to admin login if token is missing or invalid
   * @param {string} url - URL to fetch from
   * @param {Object} options - Fetch options (headers, method, body, etc.)
   * @returns {Promise<Response>} Fetch response
   * @throws {Error} If authentication fails
   */
  async function fetchAdminAuth(url, options = {}) {
    const token = getAdminToken();
    
    // Validate token before making request
    if (!token || !isTokenValid(token)) {
      localStorage.removeItem('adminToken');
      localStorage.removeItem('admin');
      localStorage.removeItem('adminUsername');
      if (window.location.pathname !== '/frontend/admin-login.html' && 
          window.location.pathname !== '/admin-login.html') {
        window.location.href = './admin-login.html';
      }
      throw new Error('Authentication required. Please log in again.');
    }

    const headers = {
      'Content-Type': 'application/json',
      ...options.headers,
      'Authorization': `Bearer ${token}`,
    };

    const response = await fetch(url, {
      ...options,
      headers,
    });

    // Handle 401 Unauthorized - token expired or invalid
    if (response.status === 401) {
      localStorage.removeItem('adminToken');
      localStorage.removeItem('admin');
      localStorage.removeItem('adminUsername');
      if (window.location.pathname !== '/frontend/admin-login.html' && 
          window.location.pathname !== '/admin-login.html') {
        window.location.href = './admin-login.html';
      }
      throw new Error('Session expired. Please log in again.');
    }

    return response;
  }

  /**
   * Performs an authenticated admin fetch and returns parsed JSON
   * @param {string} url - URL to fetch from
   * @param {*} fallback - Value to return if fetch fails
   * @param {Object} options - Fetch options
   * @returns {Promise<*>} Parsed JSON data or fallback value
   */
  async function fetchJsonAdminAuth(url, fallback = null, options = {}) {
    try {
      const response = await fetchAdminAuth(url, options);
      if (!response.ok) {
        const errorText = await response.text();
        console.error(`Request failed for ${url}:`, {
          status: response.status,
          statusText: response.statusText,
          error: errorText
        });
        throw new Error(`Request failed: ${response.status} - ${errorText}`);
      }
      const data = await response.json();
      console.log(`Successfully fetched from ${url}:`, Array.isArray(data) ? `${data.length} items` : 'data received');
      return data;
    } catch (error) {
      if (error.message.includes('Authentication') || error.message.includes('Session expired')) {
        throw error; // Re-throw auth errors
      }
      console.error(`Request failed for ${url}:`, {
        name: error.name,
        message: error.message,
        stack: error.stack
      });
      return fallback;
    }
  }

  /**
   * Updates the navbar with current user's username
   * Updates both the nav chip and welcome message
   */
  function updateNavbarUser() {
    const { username } = getCurrentUser();
    const label = username || 'Guest';
    const chip = document.querySelector('[data-role="nav-username"]');
    const welcome = document.querySelector('[data-role="welcome-name"]');
    if (chip) chip.textContent = label;
    if (welcome) welcome.textContent = label;
  }

  /**
   * Binds logout functionality to the logout button
   * Clears authentication and redirects to login page
   */
  function bindLogout() {
    const btn = document.querySelector('button[data-action="logout"]');
    if (!btn) return;
    if (!btn.dataset.defaultLabel) {
      btn.dataset.defaultLabel = btn.textContent.trim();
    }
    btn.addEventListener('click', () => {
      clearAuth();
      window.location.href = './index.html';
    });
  }

  // ======================================================
  // EXPOSE FUNCTIONS TO GLOBAL SCOPE
  // ======================================================
  // All utility functions are exposed through window.DoConnect
  // for use across all pages in the application
  window.DoConnect = {
    API,
    showStatus,
    hideStatus,
    formatDate,
    truncate,
    escapeHtml,
    fetchJson,
    fetchAuth,
    fetchJsonAuth,
    fetchAdminAuth,
    fetchJsonAdminAuth,
    safeParse,
    setButtonLoading,
    getToken,
    setToken,
    getAdminToken,
    isTokenValid,
    clearAuth,
    getCurrentUser,
    requireUser,
    getCurrentAdmin,
    requireAdmin,
    updateNavbarUser,
    bindLogout,
  };
})();


