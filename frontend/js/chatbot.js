// Chatbot Functionality
class ChatbotManager {
    constructor() {
        this.toggle = document.getElementById('chatbotToggle');
        this.window = document.getElementById('chatbotWindow');
        this.close = document.getElementById('chatbotClose');
        this.messages = document.getElementById('chatbotMessages');
        this.input = document.getElementById('chatbotInput');
        this.send = document.getElementById('chatbotSend');
        this.init();
    }

    init() {
        this.setupListeners();
        this.loadWelcomeMessage();
    }

    setupListeners() {
        if (this.toggle) {
            this.toggle.addEventListener('click', () => this.toggleWindow());
        }

        if (this.close) {
            this.close.addEventListener('click', () => this.closeWindow());
        }

        if (this.send) {
            this.send.addEventListener('click', () => this.sendMessage());
        }

        if (this.input) {
            this.input.addEventListener('keypress', (e) => {
                if (e.key === 'Enter') {
                    this.sendMessage();
                }
            });
        }
    }

    toggleWindow() {
        if (this.window) {
            this.window.classList.toggle('active');
            if (this.window.classList.contains('active')) {
                this.input.focus();
            }
        }
    }

    closeWindow() {
        if (this.window) {
            this.window.classList.remove('active');
        }
    }

    loadWelcomeMessage() {
        // Welcome message is already in HTML
    }

    sendMessage() {
        const message = this.input.value.trim();
        if (!message) return;

        this.addMessage(message, 'user');
        this.input.value = '';

        // Simulate bot response
        setTimeout(() => {
            const response = this.getBotResponse(message);
            this.addMessage(response, 'bot');
        }, 1000);
    }

    addMessage(text, type) {
        const messageDiv = document.createElement('div');
        messageDiv.className = `chatbot-message ${type}`;
        messageDiv.innerHTML = `<p>${text}</p>`;
        this.messages.appendChild(messageDiv);
        this.messages.scrollTop = this.messages.scrollHeight;
    }

    getBotResponse(message) {
        const lowerMessage = message.toLowerCase();
        
        if (lowerMessage.includes('hello') || lowerMessage.includes('hi')) {
            return 'Hello! How can I help you with your bus booking today?';
        } else if (lowerMessage.includes('book') || lowerMessage.includes('ticket')) {
            return 'You can search for buses using the search form on the homepage. Enter your departure city, destination, and travel date to see available buses.';
        } else if (lowerMessage.includes('cancel') || lowerMessage.includes('refund')) {
            return 'You can cancel your booking up to 12 hours before departure. Refunds are processed within 5-7 business days.';
        } else if (lowerMessage.includes('offer') || lowerMessage.includes('discount')) {
            return 'Check out our special offers section on the homepage! We have various promo codes available.';
        } else if (lowerMessage.includes('track') || lowerMessage.includes('location')) {
            return 'You can track your bus in real-time from your booking dashboard after logging in.';
        } else {
            return 'I\'m here to help! You can ask me about booking tickets, cancellations, offers, or tracking your bus. For more details, please visit our help center.';
        }
    }
}

// Initialize chatbot
const chatbotManager = new ChatbotManager();

