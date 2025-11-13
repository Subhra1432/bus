// Admin Dashboard Management
class AdminDashboard {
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
        document.querySelectorAll('.dashboard-section').forEach(s => {
            s.classList.remove('active');
        });
        document.querySelectorAll('.nav-item').forEach(item => {
            item.classList.remove('active');
        });

        const targetSection = document.getElementById(section);
        if (targetSection) {
            targetSection.classList.add('active');
        }

        const navItem = document.querySelector(`[data-section="${section}"]`);
        if (navItem) {
            navItem.classList.add('active');
        }

        this.currentSection = section;
        this.loadSectionData(section);
    }

    async loadDashboardData() {
        try {
            const dashboard = await apiCall('/admin/dashboard');
            document.getElementById('totalRevenue').textContent = `₹${dashboard.totalRevenue?.toLocaleString() || 0}`;
            document.getElementById('totalBookings').textContent = dashboard.totalBookings || 0;
            document.getElementById('activeBuses').textContent = dashboard.activeBuses || 0;
            document.getElementById('activeOperators').textContent = dashboard.activeOperators || 0;
            document.getElementById('todayBookings').textContent = dashboard.todayBookings || 0;
            document.getElementById('todayRevenue').textContent = `₹${dashboard.todayRevenue?.toLocaleString() || 0}`;
        } catch (error) {
            console.error('Error loading dashboard data:', error);
        }
    }

    async loadSectionData(section) {
        switch (section) {
            case 'operators':
                await this.loadOperators();
                break;
            case 'bookings':
                await this.loadBookings();
                break;
            case 'coupons':
                await this.loadCoupons();
                break;
            case 'analytics':
                await this.loadAnalytics();
                break;
            case 'live-buses':
                await this.loadLiveBuses();
                break;
            case 'fraud':
                await this.loadFraudBookings();
                break;
        }
    }

    async loadOperators() {
        try {
            const operators = await apiCall('/admin/operators');
            const container = document.getElementById('operatorsList');
            if (!container) return;

            container.innerHTML = '';
            operators.forEach(operator => {
                const card = this.createOperatorCard(operator);
                container.appendChild(card);
            });
        } catch (error) {
            console.error('Error loading operators:', error);
        }
    }

    createOperatorCard(operator) {
        const div = document.createElement('div');
        div.className = 'card';
        div.innerHTML = `
            <div style="display: flex; justify-content: space-between; align-items: start;">
                <div>
                    <h3>${operator.companyName}</h3>
                    <p>Owner: ${operator.ownerName}</p>
                    <p>Email: ${operator.email} | Phone: ${operator.phone}</p>
                    <p>Status: ${operator.isVerified ? '<span style="color: green;">Verified</span>' : '<span style="color: orange;">Pending</span>'}</p>
                </div>
                <div>
                    ${!operator.isVerified ? `
                        <button class="btn-primary" onclick="approveOperator('${operator.id}')" style="margin-bottom: 0.5rem;">
                            Approve
                        </button>
                        <button class="btn-secondary" onclick="rejectOperator('${operator.id}')">
                            Reject
                        </button>
                    ` : ''}
                </div>
            </div>
        `;
        return div;
    }

    async loadBookings() {
        try {
            const bookings = await apiCall('/admin/bookings');
            const container = document.getElementById('bookingsList');
            if (!container) return;

            container.innerHTML = '';
            bookings.forEach(booking => {
                const item = document.createElement('div');
                item.className = 'card';
                item.innerHTML = `
                    <h3>Booking: ${booking.bookingId}</h3>
                    <p>Status: ${booking.status} | Payment: ${booking.paymentStatus}</p>
                    <p>Amount: ₹${booking.finalAmount}</p>
                `;
                container.appendChild(item);
            });
        } catch (error) {
            console.error('Error loading bookings:', error);
        }
    }

    async loadCoupons() {
        try {
            const coupons = await apiCall('/admin/coupons');
            const container = document.getElementById('couponsList');
            if (!container) return;

            container.innerHTML = '';
            coupons.forEach(coupon => {
                const card = document.createElement('div');
                card.className = 'card';
                card.innerHTML = `
                    <h3>${coupon.code} - ${coupon.title}</h3>
                    <p>Discount: ${coupon.discountType === 'PERCENTAGE' ? coupon.discountValue + '%' : '₹' + coupon.discountValue}</p>
                    <p>Valid: ${coupon.validFrom} to ${coupon.validTo}</p>
                    <p>Status: ${coupon.isActive ? 'Active' : 'Inactive'}</p>
                `;
                container.appendChild(card);
            });
        } catch (error) {
            console.error('Error loading coupons:', error);
        }
    }

    async loadAnalytics() {
        // Analytics implementation
    }

    async loadLiveBuses() {
        try {
            const buses = await apiCall('/admin/buses/live');
            const container = document.getElementById('liveBusesList');
            if (!container) return;

            container.innerHTML = '';
            buses.forEach(bus => {
                const item = document.createElement('div');
                item.className = 'card';
                item.innerHTML = `
                    <h3>${bus.busName}</h3>
                    <p>Route: ${bus.route}</p>
                    <p>Status: ${bus.status}</p>
                    <p>Occupancy: ${bus.occupancy}%</p>
                `;
                container.appendChild(item);
            });
        } catch (error) {
            console.error('Error loading live buses:', error);
        }
    }

    async loadFraudBookings() {
        try {
            const bookings = await apiCall('/admin/fraud/bookings');
            const container = document.getElementById('fraudBookingsList');
            if (!container) return;

            container.innerHTML = '';
            if (bookings.length === 0) {
                container.innerHTML = '<div class="card"><p>No fraud bookings detected</p></div>';
            } else {
                bookings.forEach(booking => {
                    const item = document.createElement('div');
                    item.className = 'card';
                    item.innerHTML = `
                        <h3>⚠️ Fraud Alert: ${booking.bookingId}</h3>
                        <p>Status: ${booking.status}</p>
                    `;
                    container.appendChild(item);
                });
            }
        } catch (error) {
            console.error('Error loading fraud bookings:', error);
        }
    }

    setupModals() {
        const addCouponForm = document.getElementById('addCouponForm');
        if (addCouponForm) {
            addCouponForm.addEventListener('submit', async (e) => {
                e.preventDefault();
                const formData = new FormData(addCouponForm);
                const data = {
                    code: formData.get('code').toUpperCase(),
                    title: formData.get('title'),
                    description: formData.get('description'),
                    discountType: formData.get('discountType'),
                    discountValue: parseFloat(formData.get('discountValue')),
                    validFrom: formData.get('validFrom'),
                    validTo: formData.get('validTo'),
                    usageLimit: formData.get('usageLimit') ? parseInt(formData.get('usageLimit')) : null
                };

                try {
                    await apiCall('/admin/coupons', 'POST', data);
                    closeModal('addCouponModal');
                    addCouponForm.reset();
                    this.loadCoupons();
                } catch (error) {
                    alert('Error creating coupon: ' + error.message);
                }
            });
        }
    }
}

function showAddCouponModal() {
    document.getElementById('addCouponModal').classList.add('active');
}

function closeModal(modalId) {
    document.getElementById(modalId).classList.remove('active');
}

async function approveOperator(operatorId) {
    try {
        await apiCall(`/admin/operators/${operatorId}/approve`, 'POST');
        alert('Operator approved successfully');
        adminDashboard.loadOperators();
    } catch (error) {
        alert('Error approving operator: ' + error.message);
    }
}

async function rejectOperator(operatorId) {
    const reason = prompt('Enter rejection reason (optional):');
    try {
        await apiCall(`/admin/operators/${operatorId}/reject?reason=${reason || ''}`, 'POST');
        alert('Operator rejected');
        adminDashboard.loadOperators();
    } catch (error) {
        alert('Error rejecting operator: ' + error.message);
    }
}

function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('refreshToken');
    window.location.href = 'login.html';
}

const adminDashboard = new AdminDashboard();

