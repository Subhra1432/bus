// Main Application Initialization
document.addEventListener('DOMContentLoaded', () => {
    console.log('BusBerry Platform Loaded');
    
    // Add any global initialization code here
    initializeApp();
});

function initializeApp() {
    // Check for saved offer code
    const savedOffer = localStorage.getItem('selectedOffer');
    if (savedOffer) {
        console.log('Saved offer code:', savedOffer);
    }

    // Add loading animations
    const animatedElements = document.querySelectorAll('.fade-in, .slide-up');
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.style.opacity = '1';
                entry.target.style.transform = 'translateY(0)';
            }
        });
    }, { threshold: 0.1 });

    animatedElements.forEach(el => {
        observer.observe(el);
    });
}

// API Base URL (will be configured based on environment)
const API_BASE_URL = 'http://localhost:8080/api';

// Utility function for API calls
async function apiCall(endpoint, method = 'GET', data = null) {
    const options = {
        method,
        headers: {
            'Content-Type': 'application/json',
        }
    };

    const token = localStorage.getItem('token');
    if (token) {
        options.headers['Authorization'] = `Bearer ${token}`;
    }

    if (data) {
        options.body = JSON.stringify(data);
    }

    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, options);
        const result = await response.json();
        
        if (!response.ok) {
            throw new Error(result.message || 'API request failed');
        }
        
        return result;
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
}

// Export for use in other modules
window.apiCall = apiCall;
window.API_BASE_URL = API_BASE_URL;

