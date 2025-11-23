import React, { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import './LandingPage.css';

function LandingPage() {
  const navigate = useNavigate();

  useEffect(() => {
    // Auto-redirect if user is already logged in
    const user = JSON.parse(localStorage.getItem('user') || 'null');
    if (user) {
      switch (user.role) {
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
          break;
      }
    }
  }, [navigate]);

  return (
    <div className="landing-page">
      {/* Animated Background */}
      <div className="animated-bg">
        <div className="gradient-orb orb-1"></div>
        <div className="gradient-orb orb-2"></div>
        <div className="gradient-orb orb-3"></div>
      </div>

      {/* Hero Section */}
      <div className="hero-container">
        <div className="hero-content">
          <div className="logo-section">
            <div className="logo-circle">
              <span className="logo-emoji">🍕</span>
            </div>
            <h1 className="main-title">
              Campus<span className="highlight">Craves</span>
            </h1>
          </div>

          <p className="hero-subtitle">
            Your Ultimate Campus Food Delivery Experience
          </p>
          <p className="hero-description">
            Order delicious food from your favorite campus cafes, track deliveries in real-time, 
            and enjoy hassle-free dining right at your doorstep.
          </p>

          <div className="auth-buttons">
            <button className="btn btn-primary-gradient" onClick={() => navigate('/login')}>
              <span>Get Started</span>
              <span className="btn-icon">→</span>
            </button>
            <button className="btn btn-secondary-gradient" onClick={() => navigate('/signup')}>
              <span>Create Account</span>
              <span className="btn-icon">✨</span>
            </button>
          </div>

          {/* Features */}
          <div className="features-grid">
            <div className="feature-card" data-aos="fade-up" data-aos-delay="100">
              <div className="feature-icon">🎓</div>
              <h3>For Students</h3>
              <p>Browse menus, place orders, and track your food in real-time</p>
            </div>

            <div className="feature-card" data-aos="fade-up" data-aos-delay="200">
              <div className="feature-icon">🍽️</div>
              <h3>For Restaurants</h3>
              <p>Manage your menu, track orders, and grow your business</p>
            </div>

            <div className="feature-card" data-aos="fade-up" data-aos-delay="300">
              <div className="feature-icon">🚴</div>
              <h3>For Delivery</h3>
              <p>Accept deliveries, earn money, and serve your campus</p>
            </div>

            <div className="feature-card" data-aos="fade-up" data-aos-delay="400">
              <div className="feature-icon">👨‍💼</div>
              <h3>Admin Control</h3>
              <p>Monitor the platform, manage users, and generate insights</p>
            </div>
          </div>
        </div>
      </div>

      {/* Credits Section */}
      <footer className="credits-footer">
        <div className="credits-content">
          <h3 className="credits-title">Created By</h3>
          <div className="creators-grid">
            <div className="creator-card">
              <div className="creator-avatar">JA</div>
              <h4>Junaid Asrar</h4>
              <p>Full Stack Developer</p>
            </div>
            <div className="creator-card">
              <div className="creator-avatar">NK</div>
              <h4>Neeraj Kumar</h4>
              <p>Backend Developer</p>
            </div>
            <div className="creator-card">
              <div className="creator-avatar">FM</div>
              <h4>Famia Malik</h4>
              <p>Frontend Developer</p>
            </div>
          </div>
          <p className="copyright">&copy; 2025 CampusCraves. Crafted with ❤️ for campus communities.</p>
        </div>
      </footer>
    </div>
  );
}

export default LandingPage;

