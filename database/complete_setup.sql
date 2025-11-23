-- ====================================
-- CampusCraves Complete Database Setup
-- Run this entire script in SSMS (SQL Server Management Studio)
-- ====================================

-- Step 1: Create Database
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'CampusCravesDB')
BEGIN
    CREATE DATABASE CampusCravesDB;
END
GO

USE CampusCravesDB;
GO

-- Step 2: Create Tables

-- Students Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Students')
CREATE TABLE Students (
    studentID INT PRIMARY KEY IDENTITY(1,1),
    name NVARCHAR(100) NOT NULL,
    email NVARCHAR(100) UNIQUE NOT NULL,
    password NVARCHAR(255) NOT NULL,
    phoneNumber NVARCHAR(15),
    tableNumber NVARCHAR(10),
    createdAt DATETIME DEFAULT GETDATE(),
    isActive BIT DEFAULT 1
);

-- Cafes Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Cafes')
CREATE TABLE Cafes (
    cafeID INT PRIMARY KEY IDENTITY(1,1),
    name NVARCHAR(100) NOT NULL,
    email NVARCHAR(100) UNIQUE NOT NULL,
    password NVARCHAR(255) NOT NULL,
    phoneNumber NVARCHAR(15),
    description NVARCHAR(500),
    location NVARCHAR(200),
    createdAt DATETIME DEFAULT GETDATE(),
    isActive BIT DEFAULT 1
);

-- Admins Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Admins')
CREATE TABLE Admins (
    adminID INT PRIMARY KEY IDENTITY(1,1),
    name NVARCHAR(100) NOT NULL,
    email NVARCHAR(100) UNIQUE NOT NULL,
    password NVARCHAR(255) NOT NULL,
    createdAt DATETIME DEFAULT GETDATE()
);

-- DeliveryAgents Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'DeliveryAgents')
CREATE TABLE DeliveryAgents (
    agentID INT PRIMARY KEY IDENTITY(1,1),
    name NVARCHAR(100) NOT NULL,
    email NVARCHAR(100) UNIQUE NOT NULL,
    password NVARCHAR(255) NOT NULL,
    phoneNumber NVARCHAR(15),
    isAvailable BIT DEFAULT 1,
    createdAt DATETIME DEFAULT GETDATE(),
    isActive BIT DEFAULT 1
);

-- MenuItems Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'MenuItems')
CREATE TABLE MenuItems (
    itemID INT PRIMARY KEY IDENTITY(1,1),
    cafeID INT NOT NULL,
    name NVARCHAR(100) NOT NULL,
    description NVARCHAR(500),
    price DECIMAL(10,2) NOT NULL,
    category NVARCHAR(50) NOT NULL,
    imageURL NVARCHAR(500),
    isAvailable BIT DEFAULT 1,
    createdAt DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (cafeID) REFERENCES Cafes(cafeID) ON DELETE CASCADE
);

-- Carts Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Carts')
CREATE TABLE Carts (
    cartID INT PRIMARY KEY IDENTITY(1,1),
    studentID INT NOT NULL UNIQUE,
    totalAmount DECIMAL(10,2) DEFAULT 0,
    lastUpdated DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (studentID) REFERENCES Students(studentID) ON DELETE CASCADE
);

-- CartItems Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'CartItems')
CREATE TABLE CartItems (
    cartItemID INT PRIMARY KEY IDENTITY(1,1),
    cartID INT NOT NULL,
    itemID INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    itemPrice DECIMAL(10,2) NOT NULL,
    subTotal DECIMAL(10,2) NOT NULL,
    addedAt DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (cartID) REFERENCES Carts(cartID) ON DELETE CASCADE,
    FOREIGN KEY (itemID) REFERENCES MenuItems(itemID)
);

-- Orders Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Orders')
CREATE TABLE Orders (
    orderID INT PRIMARY KEY IDENTITY(1,1),
    studentID INT NOT NULL,
    cafeID INT NOT NULL,
    agentID INT NULL,
    orderDate DATETIME DEFAULT GETDATE(),
    orderType NVARCHAR(20) NOT NULL CHECK (orderType IN ('Pickup', 'Delivery')),
    status NVARCHAR(30) NOT NULL DEFAULT 'Placed',
    tableNumber NVARCHAR(10),
    pickupPoint NVARCHAR(100),
    deliveryDeadline DATETIME,
    totalAmount DECIMAL(10,2) NOT NULL,
    specialInstructions NVARCHAR(500),
    FOREIGN KEY (studentID) REFERENCES Students(studentID),
    FOREIGN KEY (cafeID) REFERENCES Cafes(cafeID),
    FOREIGN KEY (agentID) REFERENCES DeliveryAgents(agentID)
);

-- OrderItems Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'OrderItems')
CREATE TABLE OrderItems (
    lineItemID INT PRIMARY KEY IDENTITY(1,1),
    orderID INT NOT NULL,
    itemID INT NOT NULL,
    quantity INT NOT NULL,
    itemPrice DECIMAL(10,2) NOT NULL,
    subTotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (orderID) REFERENCES Orders(orderID) ON DELETE CASCADE,
    FOREIGN KEY (itemID) REFERENCES MenuItems(itemID)
);

-- Payments Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Payments')
CREATE TABLE Payments (
    paymentID INT PRIMARY KEY IDENTITY(1,1),
    orderID INT NOT NULL UNIQUE,
    amount DECIMAL(10,2) NOT NULL,
    paymentDate DATETIME DEFAULT GETDATE(),
    paymentMethod NVARCHAR(50) NOT NULL,
    paymentStatus NVARCHAR(20) NOT NULL DEFAULT 'Pending',
    transactionID NVARCHAR(100),
    FOREIGN KEY (orderID) REFERENCES Orders(orderID) ON DELETE CASCADE
);

-- Refunds Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Refunds')
CREATE TABLE Refunds (
    refundID INT PRIMARY KEY IDENTITY(1,1),
    paymentID INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    requestDate DATETIME DEFAULT GETDATE(),
    processDate DATETIME NULL,
    status NVARCHAR(20) NOT NULL DEFAULT 'Pending',
    reason NVARCHAR(500),
    FOREIGN KEY (paymentID) REFERENCES Payments(paymentID)
);

-- Notifications Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Notifications')
CREATE TABLE Notifications (
    notificationID INT PRIMARY KEY IDENTITY(1,1),
    studentID INT NOT NULL,
    message NVARCHAR(500) NOT NULL,
    timestamp DATETIME DEFAULT GETDATE(),
    notificationType NVARCHAR(50) NOT NULL,
    isRead BIT DEFAULT 0,
    relatedOrderID INT NULL,
    FOREIGN KEY (studentID) REFERENCES Students(studentID) ON DELETE CASCADE,
    FOREIGN KEY (relatedOrderID) REFERENCES Orders(orderID)
);

-- ChatSessions Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ChatSessions')
CREATE TABLE ChatSessions (
    sessionID INT PRIMARY KEY IDENTITY(1,1),
    studentID INT NOT NULL,
    cafeID INT NULL,
    agentID INT NULL,
    orderID INT NULL,
    startTime DATETIME DEFAULT GETDATE(),
    endTime DATETIME NULL,
    status NVARCHAR(20) DEFAULT 'Active',
    FOREIGN KEY (studentID) REFERENCES Students(studentID),
    FOREIGN KEY (cafeID) REFERENCES Cafes(cafeID),
    FOREIGN KEY (agentID) REFERENCES DeliveryAgents(agentID),
    FOREIGN KEY (orderID) REFERENCES Orders(orderID)
);

-- ChatMessages Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ChatMessages')
CREATE TABLE ChatMessages (
    msgID INT PRIMARY KEY IDENTITY(1,1),
    sessionID INT NOT NULL,
    messageText NVARCHAR(1000) NOT NULL,
    timestamp DATETIME DEFAULT GETDATE(),
    sentBy INT NOT NULL,
    sentByRole NVARCHAR(20) NOT NULL,
    isRead BIT DEFAULT 0,
    isDelivered BIT DEFAULT 1,
    FOREIGN KEY (sessionID) REFERENCES ChatSessions(sessionID) ON DELETE CASCADE
);

-- SalesHistory Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'SalesHistory')
CREATE TABLE SalesHistory (
    recordID INT PRIMARY KEY IDENTITY(1,1),
    orderID INT NOT NULL,
    cafeID INT NOT NULL,
    saleDate DATETIME NOT NULL,
    saleRevenue DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (orderID) REFERENCES Orders(orderID),
    FOREIGN KEY (cafeID) REFERENCES Cafes(cafeID)
);

-- DeliveryHistory Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'DeliveryHistory')
CREATE TABLE DeliveryHistory (
    recordID INT PRIMARY KEY IDENTITY(1,1),
    agentID INT NOT NULL,
    orderID INT NOT NULL,
    deliveryDate DATE NOT NULL,
    deliveryTime TIME NOT NULL,
    status NVARCHAR(20) NOT NULL,
    FOREIGN KEY (agentID) REFERENCES DeliveryAgents(agentID),
    FOREIGN KEY (orderID) REFERENCES Orders(orderID)
);

-- OrderHistory Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'OrderHistory')
CREATE TABLE OrderHistory (
    recordID INT PRIMARY KEY IDENTITY(1,1),
    orderID INT NOT NULL,
    studentID INT NOT NULL,
    viewedDate DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (orderID) REFERENCES Orders(orderID),
    FOREIGN KEY (studentID) REFERENCES Students(studentID)
);

-- Reports Table
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Reports')
CREATE TABLE Reports (
    reportID INT PRIMARY KEY IDENTITY(1,1),
    adminID INT NOT NULL,
    cafeID INT NULL,
    generatedDate DATETIME DEFAULT GETDATE(),
    startDate DATE NULL,
    endDate DATE NULL,
    reportType NVARCHAR(50) NOT NULL,
    filterCriteria NVARCHAR(500),
    reportData NVARCHAR(MAX),
    FOREIGN KEY (adminID) REFERENCES Admins(adminID),
    FOREIGN KEY (cafeID) REFERENCES Cafes(cafeID)
);

PRINT '✓ All tables created successfully!';
GO

-- Step 3: Insert Sample Data

-- Insert Admin
IF NOT EXISTS (SELECT * FROM Admins WHERE email = 'admin@campuscraves.com')
INSERT INTO Admins (name, email, password) VALUES 
('System Admin', 'admin@campuscraves.com', 'admin123');

-- Insert Cafes
IF NOT EXISTS (SELECT * FROM Cafes WHERE email = 'cafe1@campus.edu')
INSERT INTO Cafes (name, email, password, phoneNumber, description, location) VALUES 
('Café Delights', 'cafe1@campus.edu', 'cafe123', '555-0101', 'Fresh sandwiches, salads and gourmet coffee', 'Building A - Ground Floor'),
('Pizza Corner', 'cafe2@campus.edu', 'cafe123', '555-0102', 'Authentic Italian pizza and pasta', 'Building B - Food Court'),
('Burger Hub', 'cafe3@campus.edu', 'cafe123', '555-0103', 'Gourmet burgers and crispy fries', 'Building C - Level 1');

-- Insert Students
IF NOT EXISTS (SELECT * FROM Students WHERE email = 'john.doe@student.edu')
INSERT INTO Students (name, email, password, phoneNumber, tableNumber) VALUES 
('John Doe', 'john.doe@student.edu', 'student123', '555-1001', 'A-12'),
('Jane Smith', 'jane.smith@student.edu', 'student123', '555-1002', 'B-05'),
('Mike Johnson', 'mike.j@student.edu', 'student123', '555-1003', 'C-08');

-- Insert Delivery Agents
IF NOT EXISTS (SELECT * FROM DeliveryAgents WHERE email = 'agent1@campus.edu')
INSERT INTO DeliveryAgents (name, email, password, phoneNumber, isAvailable) VALUES 
('Agent Alpha', 'agent1@campus.edu', 'agent123', '555-2001', 1),
('Agent Beta', 'agent2@campus.edu', 'agent123', '555-2002', 1);

-- Insert Menu Items
DECLARE @cafe1ID INT = (SELECT cafeID FROM Cafes WHERE email = 'cafe1@campus.edu');
DECLARE @cafe2ID INT = (SELECT cafeID FROM Cafes WHERE email = 'cafe2@campus.edu');
DECLARE @cafe3ID INT = (SELECT cafeID FROM Cafes WHERE email = 'cafe3@campus.edu');

IF @cafe1ID IS NOT NULL AND NOT EXISTS (SELECT * FROM MenuItems WHERE cafeID = @cafe1ID)
INSERT INTO MenuItems (cafeID, name, description, price, category, isAvailable) VALUES 
(@cafe1ID, 'Club Sandwich', 'Triple decker with grilled chicken, bacon, lettuce, tomato', 8.99, 'Sandwiches', 1),
(@cafe1ID, 'Caesar Salad', 'Fresh romaine lettuce, parmesan, croutons, caesar dressing', 6.99, 'Salads', 1),
(@cafe1ID, 'Cappuccino', 'Italian espresso with steamed milk foam', 3.99, 'Beverages', 1),
(@cafe1ID, 'Chocolate Muffin', 'Fresh baked chocolate chip muffin', 2.99, 'Desserts', 1);

IF @cafe2ID IS NOT NULL AND NOT EXISTS (SELECT * FROM MenuItems WHERE cafeID = @cafe2ID)
INSERT INTO MenuItems (cafeID, name, description, price, category, isAvailable) VALUES 
(@cafe2ID, 'Margherita Pizza', 'Classic tomato sauce, fresh mozzarella, basil', 12.99, 'Pizza', 1),
(@cafe2ID, 'Pepperoni Pizza', 'Loaded with pepperoni and extra cheese', 14.99, 'Pizza', 1),
(@cafe2ID, 'Garlic Bread', 'Toasted bread with garlic butter and herbs', 4.99, 'Sides', 1);

IF @cafe3ID IS NOT NULL AND NOT EXISTS (SELECT * FROM MenuItems WHERE cafeID = @cafe3ID)
INSERT INTO MenuItems (cafeID, name, description, price, category, isAvailable) VALUES 
(@cafe3ID, 'Classic Burger', 'Beef patty, lettuce, tomato, onion, pickles, special sauce', 9.99, 'Burgers', 1),
(@cafe3ID, 'Cheese Burger', 'Classic burger with melted cheddar cheese', 10.99, 'Burgers', 1),
(@cafe3ID, 'French Fries', 'Crispy golden fries with sea salt', 3.99, 'Sides', 1);

-- Create Carts for Students
DECLARE @student1ID INT = (SELECT studentID FROM Students WHERE email = 'john.doe@student.edu');
DECLARE @student2ID INT = (SELECT studentID FROM Students WHERE email = 'jane.smith@student.edu');
DECLARE @student3ID INT = (SELECT studentID FROM Students WHERE email = 'mike.j@student.edu');

IF NOT EXISTS (SELECT * FROM Carts WHERE studentID = @student1ID)
INSERT INTO Carts (studentID, totalAmount) VALUES (@student1ID, 0), (@student2ID, 0), (@student3ID, 0);

PRINT '✓ Sample data inserted successfully!';
PRINT '';
PRINT '==========================================';
PRINT 'Setup Complete!';
PRINT '==========================================';
PRINT 'Database: CampusCravesDB';
PRINT 'Tables: 18';
PRINT 'Sample Users Created';
PRINT '';
PRINT 'Test Login Credentials:';
PRINT 'Admin: admin@campuscraves.com / admin123';
PRINT 'Cafe: cafe1@campus.edu / cafe123';
PRINT 'Student: john.doe@student.edu / student123';
PRINT 'Agent: agent1@campus.edu / agent123';
PRINT '==========================================';
GO

