// Search Functionality
class SearchManager {
    constructor() {
        this.searchForm = document.getElementById('searchForm');
        this.fromCity = document.getElementById('fromCity');
        this.toCity = document.getElementById('toCity');
        this.travelDate = document.getElementById('travelDate');
        this.swapBtn = document.getElementById('swapBtn');
        this.cities = this.loadCities();
        this.init();
    }

    init() {
        this.setupDateInput();
        this.setupCityAutocomplete();
        this.setupSwapButton();
        this.setupFormSubmit();
    }

    loadCities() {
        // Popular Indian cities
        return [
            'Mumbai', 'Delhi', 'Bangalore', 'Hyderabad', 'Chennai',
            'Kolkata', 'Pune', 'Ahmedabad', 'Jaipur', 'Surat',
            'Lucknow', 'Kanpur', 'Nagpur', 'Indore', 'Thane',
            'Bhopal', 'Visakhapatnam', 'Patna', 'Vadodara', 'Ghaziabad'
        ];
    }

    setupDateInput() {
        if (this.travelDate) {
            const today = new Date().toISOString().split('T')[0];
            this.travelDate.setAttribute('min', today);
            this.travelDate.value = today;
        }
    }

    setupCityAutocomplete() {
        [this.fromCity, this.toCity].forEach((input, index) => {
            if (!input) return;
            
            const suggestionsId = index === 0 ? 'fromSuggestions' : 'toSuggestions';
            const suggestions = document.getElementById(suggestionsId);

            input.addEventListener('input', (e) => {
                const value = e.target.value.toLowerCase();
                if (value.length > 0) {
                    const filtered = this.cities.filter(city => 
                        city.toLowerCase().startsWith(value)
                    );
                    this.showSuggestions(suggestions, filtered, input);
                } else {
                    this.hideSuggestions(suggestions);
                }
            });

            input.addEventListener('blur', () => {
                setTimeout(() => this.hideSuggestions(suggestions), 200);
            });
        });
    }

    showSuggestions(container, cities, input) {
        if (!container) return;
        
        container.innerHTML = '';
        if (cities.length === 0) {
            container.innerHTML = '<div class="suggestions-item">No cities found</div>';
        } else {
            cities.slice(0, 5).forEach(city => {
                const item = document.createElement('div');
                item.className = 'suggestions-item';
                item.textContent = city;
                item.addEventListener('click', () => {
                    input.value = city;
                    this.hideSuggestions(container);
                });
                container.appendChild(item);
            });
        }
        container.classList.add('active');
    }

    hideSuggestions(container) {
        if (container) {
            container.classList.remove('active');
        }
    }

    setupSwapButton() {
        if (this.swapBtn) {
            this.swapBtn.addEventListener('click', () => {
                const fromValue = this.fromCity.value;
                const toValue = this.toCity.value;
                this.fromCity.value = toValue;
                this.toCity.value = fromValue;
            });
        }
    }

    setupFormSubmit() {
        if (this.searchForm) {
            this.searchForm.addEventListener('submit', (e) => {
                e.preventDefault();
                const from = this.fromCity.value.trim();
                const to = this.toCity.value.trim();
                const date = this.travelDate.value;

                if (from && to && date) {
                    if (from.toLowerCase() === to.toLowerCase()) {
                        alert('Please select different cities for departure and destination.');
                        return;
                    }
                    
                    // Redirect to search results page
                    const params = new URLSearchParams({
                        from: from,
                        to: to,
                        date: date
                    });
                    window.location.href = `pages/search-results.html?${params.toString()}`;
                }
            });
        }
    }
}

// Initialize search manager
const searchManager = new SearchManager();

