// Offers Management
class OffersManager {
    constructor() {
        this.offersGrid = document.getElementById('offersGrid');
        this.offers = this.getOffers();
        this.init();
    }

    getOffers() {
        return [
            {
                title: 'First Trip Free',
                description: 'Get 100% cashback on your first booking',
                code: 'FIRST100',
                discount: '100%'
            },
            {
                title: 'Weekend Special',
                description: 'Save 25% on all weekend travels',
                code: 'WEEKEND25',
                discount: '25%'
            },
            {
                title: 'Group Discount',
                description: 'Book for 5+ and get 30% off',
                code: 'GROUP30',
                discount: '30%'
            }
        ];
    }

    init() {
        if (this.offersGrid) {
            this.renderOffers();
        }
    }

    renderOffers() {
        this.offersGrid.innerHTML = '';
        this.offers.forEach((offer, index) => {
            const card = this.createOfferCard(offer, index);
            this.offersGrid.appendChild(card);
        });
    }

    createOfferCard(offer, index) {
        const card = document.createElement('div');
        card.className = 'offer-card fade-in';
        card.style.animationDelay = `${index * 0.1}s`;
        card.innerHTML = `
            <div class="offer-title">${offer.title}</div>
            <div class="offer-description">${offer.description}</div>
            <div class="offer-code">Code: ${offer.code}</div>
        `;
        
        card.addEventListener('click', () => {
            // Store offer code for auto-apply
            localStorage.setItem('selectedOffer', offer.code);
            alert(`Offer code ${offer.code} will be auto-applied on your next booking!`);
        });

        return card;
    }
}

// Initialize offers manager
const offersManager = new OffersManager();

