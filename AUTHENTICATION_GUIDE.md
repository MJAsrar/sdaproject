# 🔐 Authentication System - Complete Guide

## ✅ What's Implemented

### Backend (Spring Boot)
- ✅ Login API for all roles (Student, Cafe, Delivery Agent, Admin)
- ✅ Signup API for Student, Cafe, and Delivery Agent
- ✅ Token-based authentication
- ✅ Protected endpoints with role-based access

### Frontend (React)
- ✅ Beautiful Login page with role selection
- ✅ Signup page with conditional fields (cafe needs location/description)
- ✅ Protected routes (must login to access dashboards)
- ✅ Auto-redirect if already logged in
- ✅ Logout functionality on all dashboards
- ✅ User name displayed in navbar
- ✅ Each user only sees their own data

## 📋 Complete Testing Flow

### Step 1: Start the Application

1. **Backend**: Already running on http://localhost:8080
2. **Frontend**: Run `npm start` in frontend directory → http://localhost:3000

### Step 2: Signup (Create New Accounts)

#### A. Signup as Student
1. Go to http://localhost:3000
2. Click **"Sign Up"**
3. Select **"🎓 Student"**
4. Fill in:
   - Name: Test Student
   - Email: test@student.com
   - Password: password123
   - Phone: 123-456-7890
5. Click **"Sign Up"**
6. You'll be automatically logged in and redirected to Student Dashboard!

#### B. Signup as Restaurant
1. Click **Logout**
2. Click **"Sign Up"**
3. Select **"🍽️ Restaurant"**
4. Fill in:
   - Name: Test Cafe
   - Email: test@cafe.com
   - Password: password123
   - Phone: 987-654-3210
   - Location: Main Campus
   - Description: Delicious food!
5. Click **"Sign Up"**
6. Redirected to Restaurant Dashboard!

#### C. Signup as Delivery Agent
1. Click **Logout**
2. Click **"Sign Up"**
3. Select **"🚴 Delivery Agent"**
4. Fill in:
   - Name: Test Agent
   - Email: test@agent.com
   - Password: password123
   - Phone: 555-123-4567
5. Click **"Sign Up"**
6. Redirected to Delivery Dashboard!

### Step 3: Login (Existing Accounts)

#### Demo Accounts (From seed data)
```
Student:
- Email: john@example.com
- Password: password

Restaurant:
- Email: pizza@example.com
- Password: password

Delivery Agent:
- Email: agent1@example.com
- Password: password

Admin:
- Email: admin@campuscraves.com
- Password: admin123
```

1. Go to http://localhost:3000
2. Click **"Login"**
3. Select role from dropdown
4. Enter credentials
5. Click **"Login"**

### Step 4: Test Complete Order Flow (Authenticated)

#### As Student (test@student.com)
1. Login as student
2. Browse menu items
3. Add items to cart
4. Go to Cart
5. Proceed to Checkout
6. Choose Pickup or Delivery
7. Order placed! ✅
8. View in **"My Orders"** tab

#### As Restaurant (test@cafe.com)
1. Login as restaurant
2. See orders from your cafe only
3. Click **"Start Preparing"**
4. Click **"Mark as Ready"**
5. Order now available for delivery agents!

#### As Delivery Agent (test@agent.com)
1. Login as delivery agent
2. See **"Available Orders"** (only "Ready" orders)
3. Click **"Accept Delivery"**
4. Go to **"My Deliveries"**
5. Click **"Complete Delivery"**
6. Status → "Delivered" ✅

#### As Admin (admin@campuscraves.com)
1. Login as admin
2. View system statistics
3. Manage users (activate/deactivate)
4. Generate reports

### Step 5: Test Protected Routes

1. **Without Login**: Try accessing http://localhost:3000/student
   - Should redirect to `/login`
   
2. **Wrong Role**: Login as Student, try accessing http://localhost:3000/restaurant
   - Should redirect to home page
   
3. **Already Logged In**: Login, then go to home page
   - Should auto-redirect to your dashboard

### Step 6: Test Logout

1. Click **"Logout"** button in navbar
2. Should redirect to home page
3. Try accessing dashboard → redirected to login ✅

## 🎯 Key Features

### Security
- ✅ Passwords stored (in production, use BCrypt hashing)
- ✅ Token-based authentication
- ✅ Protected routes with role-based access control
- ✅ Users can only access their own data

### User Experience
- ✅ Clean, modern UI with gradient backgrounds
- ✅ Auto-redirect if already logged in
- ✅ User name displayed in navbar
- ✅ Easy logout from any page
- ✅ Demo credentials shown on login page

### Data Isolation
- ✅ **Students**: See their own orders and cart
- ✅ **Restaurants**: See only their own menu items and orders
- ✅ **Delivery Agents**: See only orders assigned to them
- ✅ **Admin**: See all system data

## 🔄 Complete Flow (Like UberEats/FoodPanda)

```
1. Student Signs Up/Logs In
        ⬇
2. Student Browses All Restaurants
        ⬇
3. Student Adds Items to Cart
        ⬇
4. Student Checks Out (Pickup/Delivery)
        ⬇
5. Order Placed → Status: "Placed"
        ⬇
6. Restaurant (Logged In) Sees Order
        ⬇
7. Restaurant Prepares → Status: "Preparing"
        ⬇
8. Restaurant Marks Ready → Status: "Ready"
        ⬇
9. Delivery Agent (Logged In) Sees Available Orders
        ⬇
10. Agent Accepts → Status: "Dispatched"
        ⬇
11. Agent Delivers → Status: "Delivered"
        ⬇
12. Student Sees Order History with "Delivered" status
```

## 📊 Database Verification

Check users in SQL Server:

```sql
-- View all students
SELECT * FROM Students ORDER BY createdAt DESC;

-- View all cafes
SELECT * FROM Cafes ORDER BY createdAt DESC;

-- View all delivery agents
SELECT * FROM DeliveryAgents ORDER BY createdAt DESC;

-- View recent orders with student and cafe info
SELECT 
    o.orderID,
    s.name AS StudentName,
    c.name AS CafeName,
    o.status,
    o.totalAmount,
    o.orderDate
FROM Orders o
JOIN Students s ON o.studentID = s.studentID
JOIN Cafes c ON o.cafeID = c.cafeID
ORDER BY o.orderDate DESC;
```

## 🐛 Troubleshooting

### Can't Login?
- Check email is correct
- Check password is correct
- Check role matches account type
- Check backend is running (http://localhost:8080/api/test/health)

### Redirected to Login?
- You need to login first
- Or your session expired

### Can't See Orders?
- **Student**: Make sure you placed an order
- **Restaurant**: Make sure orders exist for your cafe
- **Delivery Agent**: Make sure orders are marked "Ready"

### Logout Not Working?
- Clear browser localStorage manually:
  - Open DevTools (F12)
  - Go to Application tab
  - Clear Local Storage
  - Refresh page

## 🎉 Success Indicators

- ✅ Can signup with new accounts
- ✅ Can login with existing accounts
- ✅ Auto-redirected to correct dashboard
- ✅ User name shows in navbar
- ✅ Logout works correctly
- ✅ Protected routes work
- ✅ Each user sees only their own data
- ✅ Complete order flow works end-to-end

---

**Backend**: http://localhost:8080  
**Frontend**: http://localhost:3000  
**Ready to test the full authenticated experience!** 🚀

