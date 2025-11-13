// Operator Dashboard Management
class OperatorDashboard {
    constructor() {
        this.currentSection = 'overview';
        this.init();
    }

    init() {
        this.setupNavigation();
        this.loadDashboardData();
        this.setupModals();
    }

    setupNavigation() {
        const navItems = document.querySelectorAll('.nav-item');
        navItems.forEach(item => {
            item.addEventListener('click', (e) => {
                e.preventDefault();
                const section = item.getAttribute('data-section');
                this.showSection(section);
            });
        });
    }

    showSection(section) {
        // Hide all sections
        document.querySelectorAll('.dashboard-section').forEach(s => {
            s.classList.remove('active');
        });

        // Remove active from all nav items
        document.querySelectorAll('.nav-item').forEach(item => {
            item.classList.remove('active');
        });

        // Show selected section
        const targetSection = document.getElementById(section);
        if (targetSection) {
            targetSection.classList.add('active');
        }

        // Activate nav item
        const navItem = document.querySelector(`[data-section="${section}"]`);
        if (navItem) {
            navItem.classList.add('active');
        }

        this.currentSection = section;
        this.loadSectionData(section);
    }

    async loadDashboardData() {
        try {
            const earnings = await apiCall('/operator/earnings?period=monthly');
            document.getElementById('totalEarnings').textContent = `₹${earnings.totalEarnings?.toLocaleString() || 0}`;
            document.getElementById('totalBookings').textContent = earnings.totalBookings || 0;
        } catch (error) {
            console.error('Error loading dashboard data:', error);
        }
    }

    async loadSectionData(section) {
        switch (section) {
            case 'buses':
                await this.loadBuses();
                break;
            case 'routes':
                await this.loadRoutes();
                break;
            case 'trips':
                await this.loadTrips();
                break;
            case 'bookings':
                await this.loadBookings();
                break;
            case 'earnings':
                await this.loadEarnings();
                break;
            case 'payouts':
                await this.loadPayouts();
                break;
        }
    }

    async loadBuses() {
        try {
            const buses = await apiCall('/operator/buses');
            const container = document.getElementById('busesList');
            if (!container) return;

            container.innerHTML = '';
            buses.forEach(bus => {
                const card = this.createBusCard(bus);
                container.appendChild(card);
            });
        } catch (error) {
            console.error('Error loading buses:', error);
        }
    }

    createBusCard(bus) {
        const div = document.createElement('div');
        div.className = 'bus-item';
        div.innerHTML = `
            <div class="bus-item-header">
                <div>
                    <h3>${bus.busName}</h3>
                    <p>${bus.vehicleNumber}</p>
                </div>
                <span class="bus-badge ${bus.isActive ? 'active' : 'inactive'}">
                    ${bus.isActive ? 'Active' : 'Inactive'}
                </span>
            </div>
            <div class="bus-details">
                <p><strong>Seats:</strong> ${bus.seatsCount}</p>
                <p><strong>Type:</strong> ${bus.isAC ? 'AC' : 'Non-AC'}</p>
                <p><strong>Amenities:</strong> ${bus.amenities?.join(', ') || 'None'}</p>
            </div>
        `;
        return div;
    }

    async loadRoutes() {
        try {
            const routes = await apiCall('/operator/routes');
            const container = document.getElementById('routesList');
            if (!container) return;

            container.innerHTML = '';
            routes.forEach(route => {
                const item = document.createElement('div');
                item.className = 'card';
                item.innerHTML = `
                    <h3>${route.from} → ${route.to}</h3>
                    <p>Distance: ${route.distance} km | Duration: ${route.duration} min</p>
                    <p>Base Fare: ₹${route.baseFare}</p>
                `;
                container.appendChild(item);
            });
        } catch (error) {
            console.error('Error loading routes:', error);
        }
    }

    async loadTrips() {
        try {
            const trips = await apiCall('/operator/trips');
            const container = document.getElementById('tripsList');
            if (!container) return;

            container.innerHTML = '';
            trips.forEach(trip => {
                const item = document.createElement('div');
                item.className = 'card';
                item.innerHTML = `
                    <h3>Trip ${trip.id}</h3>
                    <p>Date: ${trip.departureDate} | Time: ${trip.departureTime}</p>
                    <p>Fare: ₹${trip.fare} | Available Seats: ${trip.availableSeats}</p>
                    <p>Status: ${trip.status}</p>
                `;
                container.appendChild(item);
            });
        } catch (error) {
            console.error('Error loading trips:', error);
        }
    }

    async loadBookings() {
        // Implementation for loading bookings
    }

    async loadEarnings() {
        const period = document.getElementById('earningsPeriod')?.value || 'monthly';
        try {
            const earnings = await apiCall(`/operator/earnings?period=${period}`);
            document.getElementById('earningsAmount').textContent = `₹${earnings.totalEarnings?.toLocaleString() || 0}`;
            document.getElementById('earningsBookings').textContent = earnings.totalBookings || 0;
        } catch (error) {
            console.error('Error loading earnings:', error);
        }
    }

    async loadPayouts() {
        try {
            const payouts = await apiCall('/operator/payouts');
            const container = document.getElementById('payoutsList');
            if (!container) return;

            container.innerHTML = '';
            payouts.forEach(payout => {
                const item = document.createElement('div');
                item.className = 'card';
                item.innerHTML = `
                    <h3>Payout ₹${payout.amount}</h3>
                    <p>Status: ${payout.status}</p>
                    <p>Date: ${payout.createdAt}</p>
                `;
                container.appendChild(item);
            });
        } catch (error) {
            console.error('Error loading payouts:', error);
        }
    }

    setupModals() {
        const addBusForm = document.getElementById('addBusForm');
        if (addBusForm) {
            addBusForm.addEventListener('submit', async (e) => {
                e.preventDefault();
                const formData = new FormData(addBusForm);
                const data = {
                    busName: formData.get('busName'),
                    vehicleNumber: formData.get('vehicleNumber'),
                    chassisNumber: formData.get('chassisNumber'),
                    registrationNumber: formData.get('registrationNumber'),
                    seatsCount: parseInt(formData.get('seatsCount')),
                    isAC: formData.get('isAC') === 'true',
                    seatingLayout: formData.get('seatingLayout'),
                    gpsDeviceId: formData.get('gpsDeviceId'),
                    amenities: Array.from(formData.getAll('amenities'))
                };

                try {
                    await apiCall('/operator/buses', 'POST', data);
                    closeModal('addBusModal');
                    addBusForm.reset();
                    this.loadBuses();
                } catch (error) {
                    alert('Error adding bus: ' + error.message);
                }
            });
        }
    }
}

function showAddBusModal() {
    document.getElementById('addBusModal').classList.add('active');
}

function closeModal(modalId) {
    document.getElementById(modalId).classList.remove('active');
}

function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('refreshToken');
    window.location.href = 'login.html';
}

// Initialize dashboard
const operatorDashboard = new OperatorDashboard();

