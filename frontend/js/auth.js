// Authentication Management
class AuthManager {
    constructor() {
        this.loginForm = document.getElementById('loginForm');
        this.passwordToggle = document.getElementById('passwordToggle');
        this.init();
    }

    init() {
        this.setupPasswordToggle();
        this.setupLoginForm();
    }

    setupPasswordToggle() {
        if (this.passwordToggle) {
            this.passwordToggle.addEventListener('click', () => {
                const passwordInput = document.getElementById('password');
                const icon = this.passwordToggle.querySelector('i');
                
                if (passwordInput.type === 'password') {
                    passwordInput.type = 'text';
                    icon.className = 'fas fa-eye-slash';
                } else {
                    passwordInput.type = 'password';
                    icon.className = 'fas fa-eye';
                }
            });
        }
    }

    setupLoginForm() {
        if (this.loginForm) {
            this.loginForm.addEventListener('submit', async (e) => {
                e.preventDefault();
                
                const email = document.getElementById('email').value.trim();
                const password = document.getElementById('password').value;
                const rememberMe = document.getElementById('rememberMe').checked;

                try {
                    const response = await apiCall('/auth/login', 'POST', {
                        email,
                        password
                    });

                    if (response.token) {
                        localStorage.setItem('token', response.token);
                        if (response.refreshToken) {
                            localStorage.setItem('refreshToken', response.refreshToken);
                        }
                        if (rememberMe) {
                            localStorage.setItem('rememberMe', 'true');
                        }

                        // Redirect based on user role
                        const userRole = response.user?.role || 'PASSENGER';
                        if (userRole === 'ADMIN') {
                            window.location.href = 'admin-dashboard.html';
                        } else if (userRole === 'OPERATOR') {
                            window.location.href = 'operator-dashboard.html';
                        } else {
                            window.location.href = 'passenger-dashboard.html';
                        }
                    }
                } catch (error) {
                    alert(error.message || 'Login failed. Please check your credentials.');
                }
            });
        }
    }
}

// Initialize auth manager
const authManager = new AuthManager();

