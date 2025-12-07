/**
 * DoConnect Ask Question Page JavaScript
 * 
 * Handles question submission form with validation, character counting,
 * and submission to the backend API. Includes error handling and success feedback.
 */
document.addEventListener('DOMContentLoaded', () => {
  // Import utility functions from common.js
  const {
    API,
    showStatus,
    hideStatus,
    setButtonLoading,
    updateNavbarUser,
    bindLogout,
    requireUser,
  } = window.DoConnect;

  // Require authenticated user - redirects to login if not authenticated
  const auth = requireUser();
  if (!auth) return;

  const askForm = document.getElementById('ask-form');
  const askError = document.querySelector('[data-role="ask-error"]');
  const askSuccess = document.querySelector('[data-role="ask-success"]');
  const askSubmit = document.querySelector('[data-role="ask-submit"]');
  const askCharCount = document.querySelector('[data-role="ask-char-count"]');
  const askDescription = document.getElementById('ask-description');

  updateNavbarUser();
  bindLogout();

  if (!askForm) return;

  if (askSubmit && !askSubmit.dataset.defaultLabel) {
    askSubmit.dataset.defaultLabel = askSubmit.textContent.trim();
  }

  // Character counter for question description (max 2000 characters)
  if (askDescription && askCharCount) {
    /**
     * Updates the character count display and truncates if over limit
     */
    const updateAskCharCount = () => {
      const value = askDescription.value || '';
      // Truncate to 2000 characters if exceeded
      const truncated = value.slice(0, 2000);
      if (truncated !== value) {
        askDescription.value = truncated;
      }
      // Update character count display
      askCharCount.textContent = `${truncated.length} / 2000`;
    };
    // Update on every input change
    askDescription.addEventListener('input', updateAskCharCount);
    // Initialize count on page load
    updateAskCharCount();
  }

  askForm.addEventListener('submit', async (event) => {
    event.preventDefault();
    hideStatus(askError);
    hideStatus(askSuccess);
    setButtonLoading(askSubmit, true, 'Submitting...');
    const payload = Object.fromEntries(new FormData(event.target).entries());

    if (!payload.title || !payload.topic || !payload.description) {
      showStatus(askError, 'Please fill in all required fields.', 'error');
      setButtonLoading(askSubmit, false);
      return;
    }

    try {
      const username = auth.username || localStorage.getItem('username');
      const token = auth.token || window.DoConnect.getToken();
      const body = {
        ...payload,
        postedBy: username,
      };

      const headers = {
        'Content-Type': 'application/json',
      };
      
      if (token) {
        headers['Authorization'] = `Bearer ${token}`;
      }

      console.log('Submitting question to:', API.questions.ask);
      console.log('Request body:', body);
      console.log('Headers:', headers);
      console.log('Token present:', !!token);
      if (token) {
        console.log('Token preview:', token.substring(0, 20) + '...');
      } else {
        console.warn('⚠️ No authentication token found!');
      }

      const response = await fetch(API.questions.ask, {
        method: 'POST',
        headers: headers,
        body: JSON.stringify(body),
      });

      console.log('Response status:', response.status);
      console.log('Response ok:', response.ok);
      console.log('Response status text:', response.statusText);

      if (response.ok) {
        const responseData = await response.json();
        showStatus(
          askSuccess,
          'Question submitted! It will appear after admin approval.',
          'success'
        );
        event.target.reset();
        if (askDescription) {
          askDescription.value = '';
        }
        if (askCharCount) {
          askCharCount.textContent = '0 / 2000';
        }
        setTimeout(() => {
          window.location.href = './dashboard.html';
        }, 1800);
      } else {
        // Try to parse error message
        let errorMessage = 'Failed to submit question. Try again.';
        try {
          const errorData = await response.json();
          errorMessage = errorData.error || errorData.message || errorMessage;
        } catch (e) {
          try {
            const text = await response.text();
            if (text) {
              try {
                const parsed = JSON.parse(text);
                errorMessage = parsed.error || parsed.message || errorMessage;
              } catch (e2) {
                errorMessage = text || errorMessage;
              }
            }
          } catch (e3) {
            // If we can't read the response, use default message
            errorMessage = `Failed to submit question (Status: ${response.status}). Please try again.`;
          }
        }
        showStatus(askError, errorMessage, 'error');
      }
    } catch (error) {
      console.error('Error submitting question:', error);
      console.error('Error details:', {
        name: error.name,
        message: error.message,
        stack: error.stack
      });
      
      // Check for different types of errors
      if (error.name === 'TypeError' && (error.message.includes('fetch') || error.message.includes('Failed to fetch'))) {
        // Network/CORS error
        showStatus(
          askError,
          'Unable to connect to server. Please ensure the QA service is running on port 8083 and check browser console for CORS errors.',
          'error'
        );
      } else if (error.message && error.message.includes('Authentication')) {
        // Authentication error
        showStatus(
          askError,
          'Authentication failed. Please log in again.',
          'error'
        );
        setTimeout(() => {
          window.location.href = './index.html';
        }, 2000);
      } else {
        // Other errors
        showStatus(
          askError,
          error.message || 'Failed to submit question. Please try again.',
          'error'
        );
      }
    } finally {
      setButtonLoading(askSubmit, false);
    }
  });
});


