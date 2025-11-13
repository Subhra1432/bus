// Popular Routes Management
class RoutesManager {
    constructor() {
        this.routesGrid = document.getElementById('routesGrid');
        this.routes = this.getPopularRoutes();
        this.init();
    }

    getPopularRoutes() {
        return [
            { from: 'Mumbai', to: 'Pune', price: '₹450', duration: '3h 30m', rating: 4.5 },
            { from: 'Delhi', to: 'Jaipur', price: '₹600', duration: '5h 15m', rating: 4.7 },
            { from: 'Bangalore', to: 'Chennai', price: '₹550', duration: '6h 20m', rating: 4.6 },
            { from: 'Mumbai', to: 'Goa', price: '₹1200', duration: '12h 30m', rating: 4.8 },
            { from: 'Delhi', to: 'Agra', price: '₹400', duration: '4h 00m', rating: 4.4 },
            { from: 'Hyderabad', to: 'Bangalore', price: '₹650', duration: '8h 00m', rating: 4.5 }
        ];
    }

    init() {
        if (this.routesGrid) {
            this.renderRoutes();
        }
    }

    renderRoutes() {
        this.routesGrid.innerHTML = '';
        this.routes.forEach(route => {
            const card = this.createRouteCard(route);
            this.routesGrid.appendChild(card);
        });
    }

    createRouteCard(route) {
        const card = document.createElement('div');
        card.className = 'route-card fade-in';
        card.innerHTML = `
            <div class="route-header">
                <div class="route-cities">${route.from} → ${route.to}</div>
                <div class="route-price">${route.price}</div>
            </div>
            <div class="route-details">
                <span><i class="fas fa-clock"></i> ${route.duration}</span>
                <span><i class="fas fa-star"></i> ${route.rating}</span>
            </div>
            <div class="route-badge">Popular</div>
        `;
        
        card.addEventListener('click', () => {
            const params = new URLSearchParams({
                from: route.from,
                to: route.to,
                date: new Date().toISOString().split('T')[0]
            });
            window.location.href = `pages/search-results.html?${params.toString()}`;
        });

        return card;
    }
}

// Initialize routes manager
const routesManager = new RoutesManager();

