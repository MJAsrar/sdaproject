import React, { useState, useEffect } from 'react';
import { Routes, Route, Link, useNavigate } from 'react-router-dom';
import { menuAPI, cartAPI, orderAPI } from '../../services/api';
import './StudentDashboard.css';

function MenuBrowser() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const [menuItems, setMenuItems] = useState([]);
  const [categories, setCategories] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState('All');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [cartCount, setCartCount] = useState(0);
  const studentId = user.userId || 1; // Use logged in user ID

  useEffect(() => {
    loadData();
    loadCartCount();
  }, []);

  const loadData = async () => {
    try {
      setLoading(true);
      const [itemsRes, categoriesRes] = await Promise.all([
        menuAPI.getMenuItems(),
        menuAPI.getCategories()
      ]);
      const items = itemsRes.data.data || itemsRes.data;
      const cats = categoriesRes.data.data || categoriesRes.data;
      setMenuItems(items);
      setCategories(['All', ...cats]);
      setError(null);
    } catch (err) {
      setError('Failed to load menu data: ' + err.message);
    } finally {
      setLoading(false);
    }
  };

  const loadCartCount = async () => {
    try {
      const response = await cartAPI.getCart(studentId);
      const cart = response.data.data || response.data;
      setCartCount(cart.items?.length || 0);
    } catch (err) {
      console.error('Failed to load cart:', err);
    }
  };

  const addToCart = async (itemId) => {
    try {
      await cartAPI.addToCart(studentId, itemId, 1);
      loadCartCount();
      alert('Item added to cart!');
    } catch (err) {
      alert('Failed to add item: ' + (err.response?.data?.message || err.message));
    }
  };

  const filteredItems = selectedCategory === 'All' 
    ? menuItems 
    : menuItems.filter(item => item.category === selectedCategory);

  if (loading) return <div className="loading">Loading menu...</div>;
  if (error) return <div className="error">{error}</div>;

  return (
    <div className="menu-browser">
      <div className="menu-header">
        <h2>Browse Menu</h2>
        <Link to="/student/cart" className="cart-badge">
          🛒 Cart ({cartCount})
        </Link>
      </div>
      
      <div className="category-filter">
        {categories.map(cat => (
          <button
            key={cat}
            className={`category-btn ${selectedCategory === cat ? 'active' : ''}`}
            onClick={() => setSelectedCategory(cat)}
          >
            {cat}
          </button>
        ))}
      </div>

      <div className="menu-grid">
        {filteredItems.map(item => (
          <div key={item.itemID} className="menu-item-card">
            <div className="item-image">
              {item.imageURL ? (
                <img src={item.imageURL} alt={item.name} />
              ) : (
                <div className="placeholder-image">🍔</div>
              )}
            </div>
            <div className="item-info">
              <h3>{item.name}</h3>
              <p className="item-description">{item.description}</p>
              <div className="item-footer">
                <span className="item-price">${item.price}</span>
                <button 
                  className="btn btn-primary btn-sm"
                  disabled={!item.isAvailable}
                  onClick={() => addToCart(item.itemID)}
                >
                  {item.isAvailable ? 'Add to Cart' : 'Unavailable'}
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}

function Cart() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const [cart, setCart] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showCheckout, setShowCheckout] = useState(false);
  const studentId = user.userId;
  const navigate = useNavigate();

  useEffect(() => {
    loadCart();
  }, []);

  const loadCart = async () => {
    try {
      setLoading(true);
      const response = await cartAPI.getCart(studentId);
      setCart(response.data.data || response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load cart: ' + err.message);
    } finally {
      setLoading(false);
    }
  };

  const updateQuantity = async (cartItemId, newQuantity) => {
    try {
      await cartAPI.updateCartItem(studentId, cartItemId, newQuantity);
      loadCart();
    } catch (err) {
      alert('Failed to update quantity: ' + err.message);
    }
  };

  const removeItem = async (cartItemId) => {
    try {
      await cartAPI.removeFromCart(studentId, cartItemId);
      loadCart();
    } catch (err) {
      alert('Failed to remove item: ' + err.message);
    }
  };

  const clearAll = async () => {
    if (window.confirm('Clear all items from cart?')) {
      try {
        await cartAPI.clearCart(studentId);
        loadCart();
      } catch (err) {
        alert('Failed to clear cart: ' + err.message);
      }
    }
  };

  const checkout = async (orderType, pickupPoint) => {
    try {
      const orderData = {
        cafeID: cart.items[0]?.itemID ? 1 : 1, // Mock cafe ID
        orderType: orderType,
        pickupPoint: pickupPoint,
        specialInstructions: ''
      };
      await orderAPI.placeOrder(studentId, orderData);
      alert('Order placed successfully! 🎉');
      navigate('/student/orders');
    } catch (err) {
      alert('Failed to place order: ' + (err.response?.data?.message || err.message));
    }
  };

  if (loading) return <div className="loading">Loading cart...</div>;
  if (error) return <div className="error">{error}</div>;

  if (showCheckout && cart?.items?.length > 0) {
    return (
      <div className="checkout-page">
        <h2>Checkout</h2>
        <div className="card">
          <h3>Order Summary</h3>
          <div className="order-summary-items">
            {cart.items.map(item => (
              <div key={item.cartItemID} className="summary-item">
                <span>{item.itemName} x {item.quantity}</span>
                <span>${item.subTotal}</span>
              </div>
            ))}
          </div>
          <div className="summary-total">
            <strong>Total:</strong> <strong>${cart.totalAmount}</strong>
          </div>

          <h3>Order Type</h3>
          <div className="checkout-buttons">
            <button 
              className="btn btn-primary btn-lg"
              onClick={() => checkout('Pickup', 'Main Campus Cafeteria')}
            >
              Pickup Order
            </button>
            <button 
              className="btn btn-secondary btn-lg"
              onClick={() => checkout('Delivery', 'Dorm Building A')}
            >
              Delivery Order
            </button>
          </div>
          <button className="btn btn-secondary" onClick={() => setShowCheckout(false)}>
            Back to Cart
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="cart-page">
      <div className="cart-header">
        <h2>Shopping Cart</h2>
        {cart?.items?.length > 0 && (
          <button className="btn btn-secondary" onClick={clearAll}>Clear Cart</button>
        )}
      </div>

      {!cart?.items || cart.items.length === 0 ? (
        <div className="card">
          <p>Your cart is empty. <Link to="/student">Browse menu</Link></p>
        </div>
      ) : (
        <>
          <div className="cart-items">
            {cart.items.map(item => (
              <div key={item.cartItemID} className="cart-item">
                <div className="cart-item-image">
                  {item.imageURL ? (
                    <img src={item.imageURL} alt={item.itemName} />
                  ) : (
                    <div className="placeholder-image">🍔</div>
                  )}
                </div>
                <div className="cart-item-info">
                  <h3>{item.itemName}</h3>
                  <p className="cart-item-price">${item.itemPrice}</p>
                </div>
                <div className="cart-item-actions">
                  <div className="quantity-controls">
                    <button onClick={() => updateQuantity(item.cartItemID, item.quantity - 1)}>-</button>
                    <span>{item.quantity}</span>
                    <button onClick={() => updateQuantity(item.cartItemID, item.quantity + 1)}>+</button>
                  </div>
                  <p className="cart-item-subtotal">${item.subTotal}</p>
                  <button 
                    className="btn-remove" 
                    onClick={() => removeItem(item.cartItemID)}
                  >
                    🗑️
                  </button>
                </div>
              </div>
            ))}
          </div>

          <div className="cart-summary">
            <h3>Total: ${cart.totalAmount}</h3>
            <button 
              className="btn btn-primary btn-lg"
              onClick={() => setShowCheckout(true)}
            >
              Proceed to Checkout
            </button>
          </div>
        </>
      )}
    </div>
  );
}

function MyOrders() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const studentId = user.userId;

  useEffect(() => {
    loadOrders();
  }, []);

  const loadOrders = async () => {
    try {
      setLoading(true);
      const response = await orderAPI.getStudentOrders(studentId);
      setOrders(response.data.data || response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load orders: ' + err.message);
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div className="loading">Loading orders...</div>;
  if (error) return <div className="error">{error}</div>;

  return (
    <div className="my-orders">
      <h2>My Orders</h2>
      {orders.length === 0 ? (
        <div className="card"><p>No orders yet. <Link to="/student">Start ordering!</Link></p></div>
      ) : (
        <div className="orders-list">
          {orders.map(order => (
            <div key={order.orderID} className="order-card">
              <div className="order-header">
                <h3>Order #{order.orderID}</h3>
                <span className={`status-badge status-${order.status.toLowerCase()}`}>
                  {order.status}
                </span>
              </div>
              <div className="order-details">
                <p><strong>Cafe:</strong> {order.cafeName}</p>
                <p><strong>Total:</strong> ${order.totalAmount}</p>
                <p><strong>Items:</strong> {order.items?.length || 0}</p>
                <p><strong>Date:</strong> {new Date(order.createdAt).toLocaleString()}</p>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

function StudentDashboard() {
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem('user');
    localStorage.removeItem('token');
    navigate('/');
  };

  return (
    <div className="student-dashboard">
      <nav className="navbar">
        <div className="navbar-brand">🍕 CampusCraves - {user.name}</div>
        <ul className="navbar-menu">
          <li><Link to="/student">Menu</Link></li>
          <li><Link to="/student/orders">My Orders</Link></li>
          <li><Link to="/student/cart">Cart</Link></li>
          <li><button onClick={handleLogout} className="btn-logout">Logout</button></li>
        </ul>
      </nav>

      <div className="container">
        <Routes>
          <Route path="/" element={<MenuBrowser />} />
          <Route path="/orders" element={<MyOrders />} />
          <Route path="/cart" element={<Cart />} />
        </Routes>
      </div>
    </div>
  );
}

export default StudentDashboard;

