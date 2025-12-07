/**
 * DoConnect Login Page JavaScript
 * 
 * Handles user authentication and login form submission.
 * Validates credentials, stores JWT token, and redirects to dashboard on success.
 */
document.addEventListener('DOMContentLoaded', () => {
  // Import utility functions from common.js
  const { API, showStatus, hideStatus, setButtonLoading } = window.DoConnect;

  // Get DOM elements
  const loginForm = document.getElementById('login-form');
  const loginError = document.querySelector('[data-role="login-error"]');
  const loginSubmit = document.querySelector('[data-role="login-submit"]');

  // Exit if login form doesn't exist
  if (!loginForm) return;

  // Check if user is already logged in - redirect to dashboard if valid token exists
  // Only redirect if user has both username and valid token
  const username = localStorage.getItem('username');
  const token = window.DoConnect?.getToken();
  if (username && token && window.DoConnect?.isTokenValid(token)) {
    window.location.href = './dashboard.html';
    return;
  }

  // Store default button label for loading state management
  if (loginSubmit && !loginSubmit.dataset.defaultLabel) {
    loginSubmit.dataset.defaultLabel = loginSubmit.textContent.trim();
  }

  // Handle login form submission
  loginForm.addEventListener('submit', async (event) => {
    event.preventDefault();
    
    // Hide any previous error messages
    hideStatus(loginError);
    // Show loading state on submit button
    setButtonLoading(loginSubmit, true, 'Signing in...');
    
    // Extract form data
    const formData = new FormData(event.target);
    const payload = Object.fromEntries(formData.entries());

    try {
      // Send login request to authentication API
      const response = await fetch(API.auth.login, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
      });

      // Check if login was successful
      if (!response.ok) {
        throw new Error('Invalid username or password');
      }

      // Parse response data
      const data = await response.json();
      
      // Store user data in localStorage for session persistence
      localStorage.setItem('user', JSON.stringify(data));
      localStorage.setItem('username', data.username || payload.username);
      if (data.role) {
        localStorage.setItem('role', data.role);
      }
      
      // Store JWT token using the common.js function
      if (data.token) {
        window.DoConnect.setToken(data.token);
      }
      
      // Clear form and redirect to dashboard
      event.target.reset();
      window.location.href = './dashboard.html';
    } catch (error) {
      // Display error message to user
      showStatus(loginError, error.message || 'Unable to sign in', 'error');
    } finally {
      // Restore button to normal state
      setButtonLoading(loginSubmit, false);
    }
  });
});


