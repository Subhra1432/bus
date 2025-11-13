// Search Results Management
class SearchResultsManager {
    constructor() {
        this.busesList = document.getElementById('busesList');
        this.sortSelect = document.getElementById('sortSelect');
        this.init();
    }

    init() {
        this.loadBuses();
        this.setupFilters();
        this.setupSorting();
        this.loadSearchParams();
    }

    loadSearchParams() {
        const params = new URLSearchParams(window.location.search);
        const from = params.get('from');
        const to = params.get('to');
        const date = params.get('date');

        if (from && to) {
            document.getElementById('routeSummary').textContent = `${from} → ${to}`;
        }
        if (date) {
            const dateObj = new Date(date);
            document.getElementById('dateSummary').textContent = 
                `Travel Date: ${dateObj.toLocaleDateString('en-IN', { day: 'numeric', month: 'short', year: 'numeric' })}`;
        }
    }

    loadBuses() {
        // Mock data - replace with API call
        const mockBuses = [
            {
                id: '1',
                name: 'Luxury Express',
                operator: 'Premium Travels',
                departure: '08:00',
                arrival: '11:30',
                duration: '3h 30m',
                price: 450,
                rating: 4.5,
                availableSeats: 25,
                amenities: ['AC', 'WiFi', 'Charging'],
                isAC: true,
                hasPromo: true
            },
            {
                id: '2',
                name: 'Comfort Plus',
                operator: 'City Bus Services',
                departure: '10:00',
                arrival: '13:45',
                duration: '3h 45m',
                price: 380,
                rating: 4.2,
                availableSeats: 15,
                amenities: ['AC', 'Entertainment'],
                isAC: true,
                hasPromo: false
            },
            {
                id: '3',
                name: 'Economy Bus',
                operator: 'Budget Travel',
                departure: '14:00',
                arrival: '18:00',
                duration: '4h 00m',
                price: 300,
                rating: 3.8,
                availableSeats: 40,
                amenities: ['Non-AC'],
                isAC: false,
                hasPromo: false
            }
        ];

        this.renderBuses(mockBuses);
    }

    renderBuses(buses) {
        if (!this.busesList) return;

        this.busesList.innerHTML = '';
        document.getElementById('resultsCount').textContent = `${buses.length} buses found`;

        buses.forEach(bus => {
            const card = this.createBusCard(bus);
            this.busesList.appendChild(card);
        });
    }

    createBusCard(bus) {
        const card = document.createElement('div');
        card.className = 'bus-card';
        card.innerHTML = `
            <div class="bus-header">
                <div class="bus-info">
                    <h3>${bus.name} ${bus.hasPromo ? '<span class="promo-badge">PROMO</span>' : ''}</h3>
                    <p>${bus.operator}</p>
                </div>
                <div class="bus-rating">
                    <i class="fas fa-star"></i>
                    <span>${bus.rating}</span>
                </div>
            </div>
            <div class="bus-details">
                <div class="detail-item">
                    <i class="fas fa-clock"></i>
                    <span>${bus.departure} - ${bus.arrival}</span>
                </div>
                <div class="detail-item">
                    <i class="fas fa-hourglass-half"></i>
                    <span>${bus.duration}</span>
                </div>
                <div class="detail-item">
                    <i class="fas fa-chair"></i>
                    <span>${bus.availableSeats} seats available</span>
                </div>
            </div>
            <div class="bus-footer">
                <div>
                    <div class="bus-price">₹${bus.price}</div>
                    <div class="bus-amenities">
                        ${bus.amenities.map(a => `<span class="amenity-badge">${a}</span>`).join('')}
                    </div>
                </div>
                <div class="bus-actions">
                    <button class="btn-view-seats" onclick="window.location.href='booking.html?busId=${bus.id}'">
                        View Seats
                    </button>
                </div>
            </div>
        `;
        return card;
    }

    setupFilters() {
        // Filter logic will be implemented here
        const filterInputs = document.querySelectorAll('.filters-sidebar input[type="checkbox"]');
        filterInputs.forEach(input => {
            input.addEventListener('change', () => this.applyFilters());
        });

        const priceRange = document.getElementById('priceRange');
        if (priceRange) {
            priceRange.addEventListener('input', (e) => {
                document.getElementById('maxPrice').textContent = `₹${e.target.value}`;
                this.applyFilters();
            });
        }

        const clearBtn = document.querySelector('.btn-clear-filters');
        if (clearBtn) {
            clearBtn.addEventListener('click', () => {
                filterInputs.forEach(input => input.checked = false);
                if (priceRange) priceRange.value = 2000;
                this.applyFilters();
            });
        }
    }

    applyFilters() {
        // Filter implementation
        this.loadBuses();
    }

    setupSorting() {
        if (this.sortSelect) {
            this.sortSelect.addEventListener('change', (e) => {
                this.sortBuses(e.target.value);
            });
        }
    }

    sortBuses(sortBy) {
        // Sorting implementation
        console.log('Sorting by:', sortBy);
    }
}

// Initialize search results manager
const searchResultsManager = new SearchResultsManager();

