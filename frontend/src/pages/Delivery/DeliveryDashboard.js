import React, { useState, useEffect } from 'react';
import { Routes, Route, Link, useNavigate } from 'react-router-dom';
import { deliveryAPI } from '../../services/api';
import './DeliveryDashboard.css';

function AvailableOrders() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const agentId = user.userId;

  useEffect(() => {
    loadOrders();
    const interval = setInterval(loadOrders, 10000); // Refresh every 10 seconds
    return () => clearInterval(interval);
  }, []);

  const loadOrders = async () => {
    try {
      setLoading(true);
      const response = await deliveryAPI.getAvailableOrders();
      setOrders(response.data.data || response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load orders: ' + err.message);
    } finally {
      setLoading(false);
    }
  };

  const acceptOrder = async (orderId) => {
    try {
      await deliveryAPI.acceptOrder(agentId, orderId);
      alert('Order accepted! Check My Deliveries tab.');
      loadOrders();
    } catch (err) {
      alert('Failed to accept order: ' + (err.response?.data?.message || err.message));
    }
  };

  if (loading) return <div className="loading">Loading available orders...</div>;
  if (error) return <div className="error">{error}</div>;

  return (
    <div className="available-orders">
      <h2>Available Orders</h2>
      {orders.length === 0 ? (
        <div className="card"><p>No orders available for delivery at the moment.</p></div>
      ) : (
        <div className="orders-list">
          {orders.map(order => (
            <div key={order.orderID} className="delivery-order-card">
              <div className="order-header">
                <h3>Order #{order.orderID}</h3>
                <span className="status-badge status-ready">Ready for Pickup</span>
              </div>
              <div className="order-details">
                <p><strong>Cafe:</strong> {order.cafeName}</p>
                <p><strong>Student:</strong> {order.studentName}</p>
                <p><strong>Delivery To:</strong> {order.deliveryAddress || 'Pickup'}</p>
                <p><strong>Total:</strong> ${order.totalAmount}</p>
                <p><strong>Items:</strong> {order.items?.length || 0}</p>
              </div>
              <button 
                className="btn btn-primary"
                onClick={() => acceptOrder(order.orderID)}
              >
                Accept Delivery
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

function MyDeliveries() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const agentId = user.userId;

  useEffect(() => {
    loadOrders();
  }, []);

  const loadOrders = async () => {
    try {
      setLoading(true);
      const response = await deliveryAPI.getAgentOrders(agentId, null);
      setOrders(response.data.data || response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load deliveries: ' + err.message);
    } finally {
      setLoading(false);
    }
  };

  const completeDelivery = async (orderId) => {
    if (window.confirm('Mark this delivery as completed?')) {
      try {
        await deliveryAPI.completeDelivery(agentId, orderId);
        alert('Delivery completed! ✅');
        loadOrders();
      } catch (err) {
        alert('Failed to complete delivery: ' + err.message);
      }
    }
  };

  if (loading) return <div className="loading">Loading your deliveries...</div>;
  if (error) return <div className="error">{error}</div>;

  return (
    <div className="my-deliveries">
      <h2>My Deliveries</h2>
      {orders.length === 0 ? (
        <div className="card"><p>No active deliveries. Check Available Orders tab!</p></div>
      ) : (
        <div className="orders-list">
          {orders.map(order => (
            <div key={order.orderID} className="delivery-order-card">
              <div className="order-header">
                <h3>Order #{order.orderID}</h3>
                <span className={`status-badge status-${order.status.toLowerCase()}`}>
                  {order.status}
                </span>
              </div>
              <div className="order-details">
                <p><strong>Cafe:</strong> {order.cafeName}</p>
                <p><strong>Student:</strong> {order.studentName}</p>
                <p><strong>Delivery To:</strong> {order.deliveryAddress || 'Pickup'}</p>
                <p><strong>Total:</strong> ${order.totalAmount}</p>
                <p><strong>Items:</strong> {order.items?.length || 0}</p>
              </div>
              {order.status === 'Dispatched' && (
                <button 
                  className="btn btn-primary"
                  onClick={() => completeDelivery(order.orderID)}
                >
                  Complete Delivery
                </button>
              )}
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

function DeliveryDashboard() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem('user');
    localStorage.removeItem('token');
    navigate('/');
  };

  return (
    <div className="delivery-dashboard">
      <nav className="navbar">
        <div className="navbar-brand">🍕 CampusCraves - {user.name}</div>
        <ul className="navbar-menu">
          <li><Link to="/delivery">Available Orders</Link></li>
          <li><Link to="/delivery/my-orders">My Deliveries</Link></li>
          <li><button onClick={handleLogout} className="btn-logout">Logout</button></li>
        </ul>
      </nav>

      <div className="container">
        <Routes>
          <Route path="/" element={<AvailableOrders />} />
          <Route path="/my-orders" element={<MyDeliveries />} />
        </Routes>
      </div>
    </div>
  );
}

export default DeliveryDashboard;

