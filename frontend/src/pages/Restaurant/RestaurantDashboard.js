import React, { useState, useEffect } from 'react';
import { Routes, Route, Link, useNavigate } from 'react-router-dom';
import { restaurantAPI } from '../../services/api';
import MenuManagement from './MenuManagement';
import './RestaurantDashboard.css';

function OrderManagement({ cafeId }) {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    loadOrders();
  }, []);

  const loadOrders = async () => {
    try {
      setLoading(true);
      const response = await restaurantAPI.getOrders(cafeId);
      // Handle different response formats
      const orderData = response.data?.data || response.data || [];
      setOrders(Array.isArray(orderData) ? orderData : []);
      setError(null);
    } catch (err) {
      console.error('Order loading error:', err);
      setError('Failed to load orders: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  const updateStatus = async (orderId, newStatus) => {
    try {
      await restaurantAPI.updateOrderStatus(cafeId, orderId, newStatus);
      loadOrders();
    } catch (err) {
      alert('Failed to update status: ' + err.message);
    }
  };

  if (loading) return <div className="loading">Loading orders...</div>;
  if (error) return <div className="error">{error}</div>;

  return (
    <div className="order-management">
      <h2>Order Management</h2>
      
      <div className="orders-list">
        {orders.length === 0 ? (
          <div className="card"><p>No orders yet.</p></div>
        ) : (
          orders.map(order => (
            <div key={order.orderID} className="order-card">
              <div className="order-header">
                <h3>Order #{order.orderID}</h3>
                <span className={`status-badge status-${order.status.toLowerCase()}`}>
                  {order.status}
                </span>
              </div>
              <div className="order-details">
                <p><strong>Student:</strong> {order.studentName}</p>
                <p><strong>Total:</strong> ${order.totalAmount}</p>
                <p><strong>Items:</strong> {order.items?.length || 0}</p>
                {order.specialInstructions && (
                  <p><strong>Notes:</strong> {order.specialInstructions}</p>
                )}
              </div>
              <div className="order-actions">
                {order.status === 'Placed' && (
                  <button 
                    className="btn btn-primary"
                    onClick={() => updateStatus(order.orderID, 'Preparing')}
                  >
                    Start Preparing
                  </button>
                )}
                {order.status === 'Preparing' && (
                  <button 
                    className="btn btn-primary"
                    onClick={() => updateStatus(order.orderID, 'Ready')}
                  >
                    Mark as Ready
                  </button>
                )}
              </div>
            </div>
          ))
        )}
      </div>
    </div>
  );
}

function RestaurantDashboard() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const navigate = useNavigate();
  const cafeId = user.userId;

  const handleLogout = () => {
    localStorage.removeItem('user');
    localStorage.removeItem('token');
    navigate('/');
  };

  return (
    <div className="restaurant-dashboard">
      <nav className="navbar">
        <div className="navbar-brand">🍕 CampusCraves - {user.name}</div>
        <ul className="navbar-menu">
          <li><Link to="/restaurant">Orders</Link></li>
          <li><Link to="/restaurant/menu">Menu Management</Link></li>
          <li><button onClick={handleLogout} className="btn-logout">Logout</button></li>
        </ul>
      </nav>

      <div className="container">
        <Routes>
          <Route path="/" element={<OrderManagement cafeId={cafeId} />} />
          <Route path="/menu" element={<MenuManagement cafeId={cafeId} />} />
        </Routes>
      </div>
    </div>
  );
}

export default RestaurantDashboard;

