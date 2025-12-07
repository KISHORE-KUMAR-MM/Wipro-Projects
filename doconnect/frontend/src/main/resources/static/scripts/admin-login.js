/**
 * DoConnect Admin Login Page JavaScript
 * 
 * Handles admin authentication with role verification.
 * Validates that user has ADMIN role before allowing access to admin dashboard.
 */
document.addEventListener('DOMContentLoaded', () => {
  // Import utility functions from common.js
  const { API, showStatus, hideStatus, setButtonLoading } = window.DoConnect;

  // Get DOM elements
  const adminLoginForm = document.getElementById('admin-login-form');
  const adminLoginError = document.querySelector('[data-role="admin-login-error"]');
  const adminLoginSubmit = document.querySelector('[data-role="admin-login-submit"]');

  // Exit if admin login form doesn't exist
  if (!adminLoginForm) return;

  // Check if admin is already logged in - redirect to dashboard if so
  if (localStorage.getItem('adminUsername')) {
    window.location.href = './admin-dashboard.html';
    return;
  }

  if (adminLoginSubmit && !adminLoginSubmit.dataset.defaultLabel) {
    adminLoginSubmit.dataset.defaultLabel = adminLoginSubmit.textContent.trim();
  }

  adminLoginForm.addEventListener('submit', async (event) => {
    event.preventDefault();
    hideStatus(adminLoginError);
    setButtonLoading(adminLoginSubmit, true, 'Signing in...');
    const payload = Object.fromEntries(new FormData(event.target).entries());

    try {
      const response = await fetch(API.adminAuth, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
      });

      const responseText = await response.text();
      console.log('Admin login response status:', response.status);
      console.log('Admin login response body:', responseText);

      if (!response.ok) {
        // Try to parse error message from response
        let errorMessage = 'Invalid admin credentials';
        try {
          const errorData = JSON.parse(responseText);
          errorMessage = errorData.error || errorData.message || errorMessage;
        } catch (e) {
          // If not JSON, use the text as is
          if (responseText) {
            errorMessage = responseText;
          }
        }
        throw new Error(errorMessage);
      }

      const data = JSON.parse(responseText);
      
      console.log('Admin login - Response data:', {
        username: data.username,
        role: data.role,
        hasToken: !!data.token,
        tokenPreview: data.token ? data.token.substring(0, 20) + '...' : 'No token'
      });
      
      // Verify that the user has ADMIN role (security check)
      if (data.role !== 'ROLE_ADMIN') {
        throw new Error('Access denied. Admin privileges required.');
      }
      
      // Ensure token is present in response
      if (!data.token) {
        console.warn('⚠️ Admin login response does not include a token!');
        throw new Error('Login failed: No authentication token received.');
      }
      
      // Store admin authentication data in localStorage
      localStorage.setItem('admin', JSON.stringify(data));
      localStorage.setItem('adminUsername', data.username || payload.username);
      localStorage.setItem('adminToken', data.token);
      
      console.log('Admin login - Token stored successfully');
      console.log('Admin login - Stored adminToken:', localStorage.getItem('adminToken') ? 'Present' : 'Missing');
      
      window.location.href = './admin-dashboard.html';
    } catch (error) {
      console.error('Admin login error:', error);
      showStatus(adminLoginError, error.message || 'Unable to sign in', 'error');
    } finally {
      setButtonLoading(adminLoginSubmit, false);
    }
  });
});


