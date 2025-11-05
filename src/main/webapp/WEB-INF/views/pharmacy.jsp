<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Pharmacy Inventory System</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            height: 100vh;
            background-image: url('images/pharmacy-bg.jpg'); /* 🖼️ Change path if needed */
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
            background-attachment: fixed;
            display: flex;
            flex-direction: column;
            color: white;
            text-shadow: 2px 2px 6px rgba(0,0,0,0.5);
        }

        /* 🔹 Top Navigation Menu */
        .button-container {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background: rgba(0, 0, 0, 0.4);
            padding: 15px 20px;
            position: fixed;
            top: 0;
            width: 100%;
            box-shadow: 0 2px 6px rgba(0,0,0,0.2);
        }

        .nav-left, .nav-right {
            display: flex;
            align-items: center;
        }

        button {
            padding: 10px 20px;
            margin: 0 8px;
            border: none;
            border-radius: 6px;
            background-color: rgba(52, 152, 219, 0.9);
            color: white;
            cursor: pointer;
            font-size: 15px;
            transition: background 0.3s ease, transform 0.2s ease;
            box-shadow: 0 2px 6px rgba(0,0,0,0.2);
        }

        button:hover {
            background-color: rgba(41, 128, 185, 0.95);
            transform: scale(1.05);
        }

        /* 🔹 Centered Title */
        .center-content {
            flex: 1; /* take remaining space */
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .title {
            font-size: 48px;
            font-weight: bold;
            text-align: center;
        }

        /* 🔹 Logout button (red) */
        .logout-btn {
            background-color: rgba(231, 76, 60, 0.9);
        }

        .logout-btn:hover {
            background-color: rgba(192, 57, 43, 0.95);
        }

    </style>
</head>
<body>

    <!-- 🔹 Top Menu -->
    <div class="button-container">
        <div class="nav-left">
            <button onclick="loadPage('/branches')">Branches</button>
            <button onclick="loadPage('/medicines')">Medicines</button>
            <button onclick="loadPage('/inventory')">Inventory</button>
            <button onclick="loadPage('/suppliers')">Suppliers</button>
            <button onclick="loadPage('/purchaseOrders')">Purchase Orders</button>
        </div>
        <div class="nav-right">
            <button class="logout-btn" onclick="logout()">Logout</button>
        </div>
    </div>

    <!-- 🔹 Centered Main Title -->
    <div class="center-content">
        <div class="title">Pharmacy Inventory System</div>
    </div>

    <script>
        function loadPage(endpoint) {
            window.location.href = endpoint;
        }

        function logout() {
            // Optionally clear any stored data (if using sessionStorage/localStorage)
            sessionStorage.clear();
            localStorage.clear();

            // Redirect to login page
            window.location.href = "/login.html";
        }
    </script>

</body>
</html>
