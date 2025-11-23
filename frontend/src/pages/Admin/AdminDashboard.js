import React, { useState, useEffect } from 'react';
import { Routes, Route, Link, useNavigate } from 'react-router-dom';
import { adminAPI } from '../../services/api';
import './AdminDashboard.css';

function AdminStats() {
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    loadStats();
  }, []);

  const loadStats = async () => {
    try {
      setLoading(true);
      const response = await adminAPI.getSystemStats();
      // Handle wrapped response
      const statsData = response.data?.data || response.data;
      setStats(statsData);
      setError(null);
    } catch (err) {
      console.error('Stats loading error:', err);
      setError('Failed to load statistics: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div className="loading">Loading statistics...</div>;
  if (error) return <div className="error">{error}</div>;

  return (
    <div className="admin-stats">
      <h2>System Statistics</h2>
      
      <div className="stats-grid">
        <div className="stat-card">
          <div className="stat-icon">🎓</div>
          <div className="stat-info">
            <h3>{stats.totalStudents}</h3>
            <p>Total Students</p>
            <small>{stats.activeStudents} active</small>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon">🍽️</div>
          <div className="stat-info">
            <h3>{stats.totalCafes}</h3>
            <p>Total Cafes</p>
            <small>{stats.activeCafes} active</small>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon">🚴</div>
          <div className="stat-info">
            <h3>{stats.totalAgents}</h3>
            <p>Delivery Agents</p>
            <small>{stats.activeAgents} available</small>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon">📦</div>
          <div className="stat-info">
            <h3>{stats.totalOrders}</h3>
            <p>Total Orders</p>
            <small>{stats.completedOrders} completed</small>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon">💰</div>
          <div className="stat-info">
            <h3>${stats.totalRevenue}</h3>
            <p>Total Revenue</p>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon">📋</div>
          <div className="stat-info">
            <h3>{stats.totalMenuItems}</h3>
            <p>Menu Items</p>
          </div>
        </div>
      </div>
    </div>
  );
}

function UserManagement() {
  const [users, setUsers] = useState([]);
  const [userType, setUserType] = useState('all');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    loadUsers();
  }, [userType]);

  const loadUsers = async () => {
    try {
      setLoading(true);
      const response = await adminAPI.getAllUsers(userType === 'all' ? null : userType);
      const usersData = response.data?.data || response.data;
      setUsers(Array.isArray(usersData) ? usersData : []);
      setError(null);
    } catch (err) {
      console.error('Users loading error:', err);
      setError('Failed to load users: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  const toggleStatus = async (user) => {
    try {
      await adminAPI.toggleUserStatus(user.userType, user.userId);
      loadUsers();
    } catch (err) {
      alert('Failed to toggle status: ' + (err.response?.data?.message || err.message));
    }
  };

  if (loading) return <div className="loading">Loading users...</div>;
  if (error) return <div className="error">{error}</div>;

  return (
    <div className="user-management">
      <div className="section-header">
        <h2>User Management</h2>
        <div className="filter-tabs">
          <button 
            className={userType === 'all' ? 'active' : ''} 
            onClick={() => setUserType('all')}
          >
            All Users
          </button>
          <button 
            className={userType === 'student' ? 'active' : ''} 
            onClick={() => setUserType('student')}
          >
            Students
          </button>
          <button 
            className={userType === 'cafe' ? 'active' : ''} 
            onClick={() => setUserType('cafe')}
          >
            Cafes
          </button>
          <button 
            className={userType === 'delivery' ? 'active' : ''} 
            onClick={() => setUserType('delivery')}
          >
            Delivery Agents
          </button>
        </div>
      </div>

      <div className="users-table">
        {users.length === 0 ? (
          <div className="card"><p>No users found.</p></div>
        ) : (
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Type</th>
                <th>Phone</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {users.map(user => (
                <tr key={`${user.userType}-${user.userId}`}>
                  <td>{user.userId}</td>
                  <td>{user.name}</td>
                  <td>{user.email}</td>
                  <td>
                    <span className={`type-badge type-${user.userType}`}>
                      {user.userType}
                    </span>
                  </td>
                  <td>{user.phoneNumber || 'N/A'}</td>
                  <td>
                    <span className={`status-badge ${user.isActive ? 'status-active' : 'status-inactive'}`}>
                      {user.isActive ? 'Active' : 'Inactive'}
                    </span>
                  </td>
                  <td>
                    <button 
                      className="btn-action"
                      onClick={() => toggleStatus(user)}
                    >
                      {user.isActive ? 'Deactivate' : 'Activate'}
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
}

function Reports() {
  const [reportType, setReportType] = useState('sales');
  const [salesReport, setSalesReport] = useState(null);
  const [orders, setOrders] = useState([]);
  const [startDate, setStartDate] = useState('');
  const [endDate, setEndDate] = useState('');
  const [cafeId, setCafeId] = useState('');
  const [orderStatus, setOrderStatus] = useState('all');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const generateSalesReport = async () => {
    if (!startDate || !endDate) {
      alert('Please select both start and end dates');
      return;
    }

    try {
      setLoading(true);
      const response = await adminAPI.getSalesReport(
        new Date(startDate).toISOString(),
        new Date(endDate).toISOString(),
        cafeId || null
      );
      const reportData = response.data?.data || response.data;
      setSalesReport(reportData);
      setError(null);
    } catch (err) {
      console.error('Report generation error:', err);
      setError('Failed to generate report: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  const loadOrders = async () => {
    try {
      setLoading(true);
      const response = await adminAPI.getAllOrders(orderStatus === 'all' ? null : orderStatus);
      const ordersData = response.data?.data || response.data;
      setOrders(Array.isArray(ordersData) ? ordersData : []);
      setError(null);
    } catch (err) {
      console.error('Orders loading error:', err);
      setError('Failed to load orders: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (reportType === 'orders') {
      loadOrders();
    }
  }, [reportType, orderStatus]);

  return (
    <div className="reports-section">
      <div className="section-header">
        <h2>Reports & Analytics</h2>
        <div className="filter-tabs">
          <button 
            className={reportType === 'sales' ? 'active' : ''} 
            onClick={() => setReportType('sales')}
          >
            Sales Report
          </button>
          <button 
            className={reportType === 'orders' ? 'active' : ''} 
            onClick={() => setReportType('orders')}
          >
            Orders Report
          </button>
        </div>
      </div>

      {reportType === 'sales' && (
        <div className="sales-report">
          <div className="report-filters card">
            <h3>Generate Sales Report</h3>
            <div className="filter-group">
              <div className="form-group">
                <label>Start Date</label>
                <input 
                  type="date" 
                  value={startDate} 
                  onChange={(e) => setStartDate(e.target.value)}
                />
              </div>
              <div className="form-group">
                <label>End Date</label>
                <input 
                  type="date" 
                  value={endDate} 
                  onChange={(e) => setEndDate(e.target.value)}
                />
              </div>
              <div className="form-group">
                <label>Cafe ID (Optional)</label>
                <input 
                  type="number" 
                  value={cafeId} 
                  onChange={(e) => setCafeId(e.target.value)}
                  placeholder="Leave empty for all"
                />
              </div>
              <button 
                className="btn-primary" 
                onClick={generateSalesReport}
                disabled={loading}
              >
                {loading ? 'Generating...' : 'Generate Report'}
              </button>
            </div>
          </div>

          {error && <div className="error">{error}</div>}

          {salesReport && (
            <div className="report-results">
              <div className="stats-grid">
                <div className="stat-card">
                  <div className="stat-icon">💰</div>
                  <div className="stat-info">
                    <h3>${salesReport.totalRevenue || 0}</h3>
                    <p>Total Revenue</p>
                  </div>
                </div>
                <div className="stat-card">
                  <div className="stat-icon">📦</div>
                  <div className="stat-info">
                    <h3>{salesReport.totalOrders || 0}</h3>
                    <p>Total Orders</p>
                  </div>
                </div>
                <div className="stat-card">
                  <div className="stat-icon">✅</div>
                  <div className="stat-info">
                    <h3>{salesReport.completedOrders || 0}</h3>
                    <p>Completed Orders</p>
                  </div>
                </div>
                <div className="stat-card">
                  <div className="stat-icon">📊</div>
                  <div className="stat-info">
                    <h3>${salesReport.avgOrderValue || 0}</h3>
                    <p>Avg Order Value</p>
                  </div>
                </div>
              </div>
            </div>
          )}
        </div>
      )}

      {reportType === 'orders' && (
        <div className="orders-report">
          <div className="report-filters card">
            <h3>Filter Orders</h3>
            <div className="filter-tabs">
              <button 
                className={orderStatus === 'all' ? 'active' : ''} 
                onClick={() => setOrderStatus('all')}
              >
                All
              </button>
              <button 
                className={orderStatus === 'Placed' ? 'active' : ''} 
                onClick={() => setOrderStatus('Placed')}
              >
                Placed
              </button>
              <button 
                className={orderStatus === 'Preparing' ? 'active' : ''} 
                onClick={() => setOrderStatus('Preparing')}
              >
                Preparing
              </button>
              <button 
                className={orderStatus === 'Ready' ? 'active' : ''} 
                onClick={() => setOrderStatus('Ready')}
              >
                Ready
              </button>
              <button 
                className={orderStatus === 'Delivered' ? 'active' : ''} 
                onClick={() => setOrderStatus('Delivered')}
              >
                Delivered
              </button>
            </div>
          </div>

          {loading ? (
            <div className="loading">Loading orders...</div>
          ) : error ? (
            <div className="error">{error}</div>
          ) : orders.length === 0 ? (
            <div className="card"><p>No orders found.</p></div>
          ) : (
            <div className="orders-table">
              <table>
                <thead>
                  <tr>
                    <th>Order ID</th>
                    <th>Student</th>
                    <th>Cafe</th>
                    <th>Total</th>
                    <th>Status</th>
                    <th>Type</th>
                    <th>Date</th>
                  </tr>
                </thead>
                <tbody>
                  {orders.map(order => (
                    <tr key={order.orderID}>
                      <td>#{order.orderID}</td>
                      <td>{order.studentName}</td>
                      <td>{order.cafeName}</td>
                      <td>${order.totalAmount}</td>
                      <td>
                        <span className={`status-badge status-${order.status.toLowerCase()}`}>
                          {order.status}
                        </span>
                      </td>
                      <td>{order.orderType}</td>
                      <td>{new Date(order.createdAt).toLocaleDateString()}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>
      )}
    </div>
  );
}

function AdminDashboard() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem('user');
    localStorage.removeItem('token');
    navigate('/');
  };

  return (
    <div className="admin-dashboard">
      <nav className="navbar">
        <div className="navbar-brand">🍕 CampusCraves - Admin ({user.name})</div>
        <ul className="navbar-menu">
          <li><Link to="/admin">Dashboard</Link></li>
          <li><Link to="/admin/users">User Management</Link></li>
          <li><Link to="/admin/reports">Reports</Link></li>
          <li><button onClick={handleLogout} className="btn-logout">Logout</button></li>
        </ul>
      </nav>

      <div className="container">
        <Routes>
          <Route path="/" element={<AdminStats />} />
          <Route path="/users" element={<UserManagement />} />
          <Route path="/reports" element={<Reports />} />
        </Routes>
      </div>
    </div>
  );
}

export default AdminDashboard;

