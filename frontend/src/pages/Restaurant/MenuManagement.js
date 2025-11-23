import React, { useState, useEffect } from 'react';
import { restaurantAPI } from '../../services/api';
import './MenuManagement.css';

function MenuManagement({ cafeId }) {
  const [menuItems, setMenuItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showAddForm, setShowAddForm] = useState(false);
  const [editingItem, setEditingItem] = useState(null);
  
  const [formData, setFormData] = useState({
    name: '',
    description: '',
    price: '',
    category: '',
    imageURL: ''
  });

  useEffect(() => {
    loadMenuItems();
  }, [cafeId]);

  const loadMenuItems = async () => {
    try {
      setLoading(true);
      const response = await restaurantAPI.getCafeMenu(cafeId);
      const items = response.data?.data || response.data || [];
      setMenuItems(items);
      setError(null);
    } catch (err) {
      setError('Failed to load menu: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  const handleInputChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleAddItem = async (e) => {
    e.preventDefault();
    try {
      await restaurantAPI.addMenuItem(cafeId, {
        ...formData,
        price: parseFloat(formData.price),
        isAvailable: true // Explicitly set to available when adding
      });
      alert('Menu item added successfully! ✅');
      resetForm();
      loadMenuItems();
    } catch (err) {
      alert('Failed to add item: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleUpdateItem = async (e) => {
    e.preventDefault();
    try {
      await restaurantAPI.updateMenuItem(cafeId, editingItem.itemID, {
        ...formData,
        price: parseFloat(formData.price),
        isAvailable: editingItem.isAvailable // Preserve current availability status
      });
      alert('Menu item updated successfully! ✅');
      resetForm();
      loadMenuItems();
    } catch (err) {
      alert('Failed to update item: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleEdit = (item) => {
    setEditingItem(item);
    setFormData({
      name: item.name,
      description: item.description || '',
      price: item.price.toString(),
      category: item.category,
      imageURL: item.imageURL || ''
    });
    setShowAddForm(true);
  };

  const handleDelete = async (itemId) => {
    if (window.confirm('Are you sure you want to delete this menu item?')) {
      try {
        await restaurantAPI.deleteMenuItem(cafeId, itemId);
        alert('Menu item deleted! 🗑️');
        loadMenuItems();
      } catch (err) {
        alert('Failed to delete item: ' + (err.response?.data?.message || err.message));
      }
    }
  };

  const handleToggleAvailability = async (itemId) => {
    try {
      await restaurantAPI.toggleItemAvailability(cafeId, itemId);
      loadMenuItems();
    } catch (err) {
      alert('Failed to toggle availability: ' + (err.response?.data?.message || err.message));
    }
  };

  const resetForm = () => {
    setFormData({
      name: '',
      description: '',
      price: '',
      category: '',
      imageURL: ''
    });
    setEditingItem(null);
    setShowAddForm(false);
  };

  if (loading) return <div className="loading">Loading menu...</div>;
  if (error) return <div className="error">{error}</div>;

  return (
    <div className="menu-management">
      <div className="menu-header">
        <h2>Menu Management</h2>
        <button 
          className="btn btn-primary"
          onClick={() => setShowAddForm(!showAddForm)}
        >
          {showAddForm ? 'Cancel' : '+ Add New Item'}
        </button>
      </div>

      {showAddForm && (
        <div className="menu-form-card">
          <h3>{editingItem ? 'Edit Menu Item' : 'Add New Menu Item'}</h3>
          <form onSubmit={editingItem ? handleUpdateItem : handleAddItem}>
            <div className="form-row">
              <div className="form-group">
                <label>Item Name *</label>
                <input
                  type="text"
                  name="name"
                  value={formData.name}
                  onChange={handleInputChange}
                  placeholder="e.g., Margherita Pizza"
                  required
                />
              </div>
              <div className="form-group">
                <label>Category *</label>
                <select
                  name="category"
                  value={formData.category}
                  onChange={handleInputChange}
                  required
                >
                  <option value="">Select category</option>
                  <option value="Pizza">Pizza</option>
                  <option value="Burger">Burger</option>
                  <option value="Sandwiches">Sandwiches</option>
                  <option value="Salads">Salads</option>
                  <option value="Beverages">Beverages</option>
                  <option value="Desserts">Desserts</option>
                  <option value="Sides">Sides</option>
                  <option value="Pasta">Pasta</option>
                </select>
              </div>
            </div>

            <div className="form-group">
              <label>Description</label>
              <textarea
                name="description"
                value={formData.description}
                onChange={handleInputChange}
                placeholder="Describe your dish..."
                rows="3"
              />
            </div>

            <div className="form-row">
              <div className="form-group">
                <label>Price ($) *</label>
                <input
                  type="number"
                  name="price"
                  value={formData.price}
                  onChange={handleInputChange}
                  placeholder="9.99"
                  step="0.01"
                  min="0"
                  required
                />
              </div>
              <div className="form-group">
                <label>Image URL</label>
                <input
                  type="url"
                  name="imageURL"
                  value={formData.imageURL}
                  onChange={handleInputChange}
                  placeholder="https://example.com/image.jpg"
                />
              </div>
            </div>

            <div className="form-actions">
              <button type="button" className="btn btn-secondary" onClick={resetForm}>
                Cancel
              </button>
              <button type="submit" className="btn btn-primary">
                {editingItem ? 'Update Item' : 'Add Item'}
              </button>
            </div>
          </form>
        </div>
      )}

      <div className="menu-items-grid">
        {menuItems.length === 0 ? (
          <div className="card">
            <p>No menu items yet. Add your first item!</p>
          </div>
        ) : (
          menuItems.map(item => (
            <div key={item.itemID} className="menu-item-card">
              <div className="item-image">
                {item.imageURL ? (
                  <img src={item.imageURL} alt={item.name} />
                ) : (
                  <div className="placeholder-image">🍽️</div>
                )}
              </div>
              <div className="item-content">
                <div className="item-header">
                  <h3>{item.name}</h3>
                  <span className={`availability-badge ${item.isAvailable ? 'available' : 'unavailable'}`}>
                    {item.isAvailable ? 'Available' : 'Unavailable'}
                  </span>
                </div>
                <p className="item-category">{item.category}</p>
                <p className="item-description">{item.description}</p>
                <p className="item-price">${item.price}</p>
                
                <div className="item-actions">
                  <button 
                    className="btn-icon" 
                    onClick={() => handleEdit(item)}
                    title="Edit"
                  >
                    ✏️
                  </button>
                  <button 
                    className="btn-icon" 
                    onClick={() => handleToggleAvailability(item.itemID)}
                    title={item.isAvailable ? 'Mark Unavailable' : 'Mark Available'}
                  >
                    {item.isAvailable ? '👁️' : '🚫'}
                  </button>
                  <button 
                    className="btn-icon btn-delete" 
                    onClick={() => handleDelete(item.itemID)}
                    title="Delete"
                  >
                    🗑️
                  </button>
                </div>
              </div>
            </div>
          ))
        )}
      </div>
    </div>
  );
}

export default MenuManagement;

