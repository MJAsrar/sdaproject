import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import axios from 'axios';
import './Auth.css';

const API_BASE_URL = 'http://localhost:8080/api';

function Login() {
  const [formData, setFormData] = useState({
    email: '',
    password: '',
    role: 'student'
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      const response = await axios.post(`${API_BASE_URL}/auth/login`, formData);
      
      if (response.data.success) {
        const userData = response.data.data;
        
        // Store user data in localStorage
        localStorage.setItem('user', JSON.stringify(userData));
        localStorage.setItem('token', userData.token);
        
        // Navigate based on role
        switch (userData.role) {
          case 'student':
            navigate('/student');
            break;
          case 'cafe':
            navigate('/restaurant');
            break;
          case 'deliveryagent':
            navigate('/delivery');
            break;
          case 'admin':
            navigate('/admin');
            break;
          default:
            navigate('/');
        }
      } else {
        setError(response.data.message || 'Login failed');
      }
    } catch (err) {
      setError(err.response?.data?.message || 'Login failed. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-page">
      <div className="auth-container">
        <div className="auth-header">
          <h1>🍕 CampusCraves</h1>
          <h2>Welcome Back!</h2>
        </div>

        <form onSubmit={handleSubmit} className="auth-form">
          {error && <div className="error-message">{error}</div>}
          
          <div className="form-group">
            <label>Login As:</label>
            <select name="role" value={formData.role} onChange={handleChange} required>
              <option value="student">🎓 Student</option>
              <option value="cafe">🍽️ Restaurant</option>
              <option value="deliveryagent">🚴 Delivery Agent</option>
              <option value="admin">👨‍💼 Admin</option>
            </select>
          </div>

          <div className="form-group">
            <label>Email:</label>
            <input
              type="email"
              name="email"
              value={formData.email}
              onChange={handleChange}
              placeholder="Enter your email"
              required
            />
          </div>

          <div className="form-group">
            <label>Password:</label>
            <input
              type="password"
              name="password"
              value={formData.password}
              onChange={handleChange}
              placeholder="Enter your password"
              required
            />
          </div>

          <button type="submit" className="btn btn-primary btn-lg" disabled={loading}>
            {loading ? 'Logging in...' : 'Login'}
          </button>

          <div className="auth-footer">
            <p>Don't have an account? <Link to="/signup">Sign up here</Link></p>
            <p><Link to="/">← Back to Home</Link></p>
          </div>
        </form>

        <div className="demo-credentials">
          <h4>Demo Accounts:</h4>
          <p><strong>Student:</strong> john.doe@student.edu / student123</p>
          <p><strong>Restaurant:</strong> cafe1@campus.edu / cafe123</p>
          <p><strong>Delivery:</strong> agent1@campus.edu / agent123</p>
          <p><strong>Admin:</strong> admin@campuscraves.com / admin123</p>
        </div>
      </div>
    </div>
  );
}

export default Login;

