/**
 * DoConnect Registration Page JavaScript
 * 
 * Handles new user registration with form validation.
 * Validates password requirements, checks for matching passwords,
 * and submits registration data to the backend API.
 */
document.addEventListener('DOMContentLoaded', () => {
  // Import utility functions from common.js
  const { API, showStatus, hideStatus, setButtonLoading } = window.DoConnect;

  // Get DOM elements
  const registerForm = document.getElementById('register-form');
  const regError = document.querySelector('[data-role="register-error"]');
  const regSuccess = document.querySelector('[data-role="register-success"]');
  const regSubmit = document.querySelector('[data-role="register-submit"]');

  // Exit if registration form doesn't exist
  if (!registerForm) return;

  // Store default button label for loading state management
  if (regSubmit && !regSubmit.dataset.defaultLabel) {
    regSubmit.dataset.defaultLabel = regSubmit.textContent.trim();
  }

  // Handle registration form submission
  registerForm.addEventListener('submit', async (event) => {
    event.preventDefault();
    
    // Hide any previous status messages
    hideStatus(regError);
    hideStatus(regSuccess);
    // Show loading state on submit button
    setButtonLoading(regSubmit, true, 'Creating account...');
    
    // Extract form data
    const payload = Object.fromEntries(new FormData(event.target).entries());

    // Client-side validation: Check if passwords match
    if (payload.password !== payload.confirmPassword) {
      showStatus(regError, 'Passwords do not match', 'error');
      setButtonLoading(regSubmit, false);
      return;
    }

    // Client-side validation: Check minimum password length
    if ((payload.password || '').length < 6) {
      showStatus(regError, 'Password must be at least 6 characters', 'error');
      setButtonLoading(regSubmit, false);
      return;
    }

    try {
      // Send registration request to authentication API
      const response = await fetch(API.auth.register, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          username: payload.username,
          email: payload.email,
          password: payload.password,
          fullName: payload.fullName,
          role: payload.role,
        }),
      });

      // Handle successful registration
      if (response.ok) {
        showStatus(
          regSuccess,
          'Registration successful! Redirecting to login...',
          'success'
        );
        // Redirect to login page after short delay
        setTimeout(() => {
          window.location.href = './index.html';
        }, 1800);
      } else {
        // Handle registration errors - try multiple parsing strategies
        // Try to parse error as JSON first
        let errorMessage = 'Registration failed. Try again.';
        try {
          const errorData = await response.json();
          // Backend returns { "error": "message" } or { "timestamp": "...", "error": "message" }
          errorMessage = errorData.error || errorData.message || errorMessage;
        } catch (e) {
          // If not JSON, try as text
          try {
            const text = await response.text();
            if (text) {
              try {
                // Try to parse as JSON if it's a JSON string
                const parsed = JSON.parse(text);
                errorMessage = parsed.error || parsed.message || errorMessage;
              } catch (e2) {
                // Use raw text if not JSON
                errorMessage = text || errorMessage;
              }
            }
          } catch (e3) {
            // Fallback to default message
          }
        }
        showStatus(regError, errorMessage, 'error');
      }
    } catch (error) {
      // Handle network errors or connection failures
      showStatus(
        regError,
        'Unable to connect to server. Please try again.',
        'error'
      );
    } finally {
      // Restore button to normal state
      setButtonLoading(regSubmit, false);
    }
  });
});


