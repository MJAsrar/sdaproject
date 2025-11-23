import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Menu APIs
export const menuAPI = {
  getMenuItems: () => api.get('/menu/items'),
  getCategories: () => api.get('/menu/categories'),
};

// Restaurant APIs
export const restaurantAPI = {
  getOrders: (cafeId) => api.get(`/restaurant/${cafeId}/orders`),
  updateOrderStatus: (cafeId, orderId, status) => api.put(`/restaurant/${cafeId}/orders/${orderId}/status`, { status }),
  getOrderDetails: (cafeId, orderId) => api.get(`/restaurant/${cafeId}/orders/${orderId}`),
  getCafeMenu: (cafeId) => api.get(`/restaurant/${cafeId}/menu`),
  addMenuItem: (cafeId, item) => api.post(`/restaurant/${cafeId}/menu`, item),
  updateMenuItem: (cafeId, itemId, item) => api.put(`/restaurant/${cafeId}/menu/${itemId}`, item),
  deleteMenuItem: (cafeId, itemId) => api.delete(`/restaurant/${cafeId}/menu/${itemId}`),
  toggleItemAvailability: (cafeId, itemId) => api.patch(`/restaurant/${cafeId}/menu/${itemId}/toggle`),
};

// Delivery APIs
export const deliveryAPI = {
  getAvailableOrders: () => api.get('/delivery/available-orders'),
  getAgentOrders: (agentId, status) => api.get(`/delivery/agent/${agentId}/orders`, { params: { status } }),
  acceptOrder: (agentId, orderId) => api.post(`/delivery/agent/${agentId}/accept/${orderId}`),
  updateDeliveryStatus: (agentId, orderId, status) => api.put(`/delivery/agent/${agentId}/orders/${orderId}/status`, { status }),
  completeDelivery: (agentId, orderId) => api.post(`/delivery/agent/${agentId}/orders/${orderId}/complete`),
  toggleAvailability: (agentId) => api.patch(`/delivery/agent/${agentId}/toggle-availability`),
  getAgentProfile: (agentId) => api.get(`/delivery/agent/${agentId}/profile`),
};

// Chat APIs
export const chatAPI = {
  getOrCreateSession: (orderID, studentID, cafeID, agentID) => 
    api.post('/chat/session', null, { params: { orderID, studentID, cafeID, agentID } }),
  sendMessage: (sessionId, message) => api.post(`/chat/session/${sessionId}/message`, message),
  getSessionMessages: (sessionId) => api.get(`/chat/session/${sessionId}/messages`),
  getUserSessions: (userId, userType) => api.get(`/chat/user/${userId}/sessions`, { params: { userType } }),
};

// Admin APIs
export const adminAPI = {
  getSystemStats: () => api.get('/admin/stats'),
  getAllUsers: (userType) => api.get('/admin/users', { params: { userType } }),
  toggleUserStatus: (userType, userId) => api.patch(`/admin/users/${userType}/${userId}/toggle-status`),
  getSalesReport: (startDate, endDate, cafeId) => 
    api.get('/admin/reports/sales', { params: { startDate, endDate, cafeId } }),
  getAllOrders: (status) => api.get('/admin/orders', { params: { status } }),
};

// Cart APIs
export const cartAPI = {
  getCart: (studentId) => api.get(`/cart/${studentId}`),
  addToCart: (studentId, itemId, quantity) => api.post(`/cart/${studentId}/add`, { itemID: itemId, quantity }),
  updateCartItem: (studentId, cartItemId, quantity) => api.put(`/cart/${studentId}/items/${cartItemId}`, { quantity }),
  removeFromCart: (studentId, cartItemId) => api.delete(`/cart/${studentId}/items/${cartItemId}`),
  clearCart: (studentId) => api.delete(`/cart/${studentId}`),
};

// Order APIs
export const orderAPI = {
  placeOrder: (studentId, orderData) => api.post(`/orders/student/${studentId}/place`, orderData),
  getStudentOrders: (studentId) => api.get(`/orders/student/${studentId}`),
};

// Test API
export const testAPI = {
  healthCheck: () => api.get('/test/health'),
};

export default api;

