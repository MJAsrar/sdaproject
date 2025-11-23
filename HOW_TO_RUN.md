# CampusCraves - How to Run

## Prerequisites
- ✅ Java 17
- ✅ Maven 3.9+
- ✅ Node.js 16+
- ✅ SQL Server Express
- ✅ SQL Server Management Studio (SSMS)

## Setup Steps

### 1. Database Setup
1. Open SQL Server Management Studio (SSMS)
2. Connect to your SQL Server instance: `MJA\SQLEXPRESS`
3. Open and execute: `database/complete_setup.sql`
4. Verify database `CampusCravesDB` was created with all tables and sample data

### 2. Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The backend will start on **http://localhost:8080**

**Test backend health:**
```bash
curl http://localhost:8080/api/test/health
```

### 3. Frontend Setup
Open a **new terminal**:
```bash
cd frontend
npm start
```

The frontend will start on **http://localhost:3000**

## Access the Application

Visit **http://localhost:3000** in your browser.

You'll see 4 role options:

### 1. 🎓 Student Dashboard
- Browse menu items by category
- View prices and availability
- Add items to cart (UI ready, backend integration pending)
- Track orders

### 2. 🍽️ Restaurant Dashboard
- View incoming orders
- Update order status (Placed → Preparing → Ready)
- Manage menu items (coming soon)

### 3. 🚴 Delivery Agent Dashboard
- View available orders
- Accept delivery requests
- Update delivery status
- Complete deliveries

### 4. 👨‍💼 Admin Dashboard
- View system statistics
- Monitor total students, cafes, agents
- Track order counts and revenue
- Manage users (coming soon)
- Generate reports (coming soon)

## API Endpoints

### Menu APIs
- `GET /api/menu/items` - Get all menu items
- `GET /api/menu/categories` - Get all categories

### Restaurant APIs
- `GET /api/restaurant/cafe/{cafeId}/orders` - Get cafe orders
- `PUT /api/restaurant/orders/{orderId}/status` - Update order status
- `POST /api/restaurant/menu/items` - Add menu item
- `PUT /api/restaurant/menu/items/{itemId}` - Update menu item
- `DELETE /api/restaurant/menu/items/{itemId}` - Delete menu item

### Delivery APIs
- `GET /api/delivery/available-orders` - Get available orders
- `GET /api/delivery/agent/{agentId}/orders` - Get agent's orders
- `POST /api/delivery/agent/{agentId}/accept/{orderId}` - Accept order
- `PUT /api/delivery/agent/{agentId}/orders/{orderId}/status` - Update status
- `POST /api/delivery/agent/{agentId}/orders/{orderId}/complete` - Complete delivery

### Chat APIs
- `POST /api/chat/session` - Create/get chat session
- `POST /api/chat/session/{sessionId}/message` - Send message
- `GET /api/chat/session/{sessionId}/messages` - Get messages

### Admin APIs
- `GET /api/admin/stats` - Get system statistics
- `GET /api/admin/users` - Get all users
- `PATCH /api/admin/users/{userType}/{userId}/toggle-status` - Toggle user status
- `GET /api/admin/reports/sales` - Get sales report
- `GET /api/admin/orders` - Get all orders

## Testing

### Test Backend APIs with curl:

**Health Check:**
```bash
curl http://localhost:8080/api/test/health
```

**Get Menu Items:**
```bash
curl http://localhost:8080/api/menu/items
```

**Get Categories:**
```bash
curl http://localhost:8080/api/menu/categories
```

**Get System Stats:**
```bash
curl http://localhost:8080/api/admin/stats
```

### Test with Postman:
Import the API endpoints and test all CRUD operations.

## Troubleshooting

### Backend won't start
- Check if SQL Server is running
- Verify `application.properties` has correct database credentials
- Ensure port 8080 is not in use

### Frontend won't start
- Delete `node_modules` and run `npm install` again
- Ensure port 3000 is not in use
- Check if backend is running first

### Database connection issues
- Verify SQL Server Authentication is enabled (Mixed Mode)
- Check TCP/IP is enabled in SQL Server Configuration Manager
- Restart SQL Server service after configuration changes

## Current Implementation Status

### ✅ Fully Implemented (Backend + Frontend)
- Menu browsing with categories
- Restaurant order management
- Admin statistics dashboard
- Database with sample data
- All REST API endpoints

### 🔄 Partially Implemented (Backend Ready, Frontend Basic)
- Delivery agent workflows
- Chat system (backend ready)
- User management

### 📝 Planned Features
- Cart management (full implementation)
- Order placement workflow
- Authentication & authorization (JWT)
- Real-time notifications
- Advanced reporting

## Sample Data

The database includes:
- 2 Cafes (Campus Café, Quick Bites)
- 10+ Menu items across categories
- 5 Students
- 3 Delivery agents
- 1 Admin user

## Development Notes

- Backend: Spring Boot 3.2.0, Java 17
- Frontend: React 18, React Router 6
- Database: MS SQL Server Express
- No authentication currently (all endpoints public for testing)

