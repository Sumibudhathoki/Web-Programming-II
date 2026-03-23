<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Register - Book Nest</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #f4f6f9;
    margin: 0;
    padding: 0;
}

header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 15px 40px;
    background: #1e3d59;
    color: white;
    position: fixed;
    width: 100%;
    top: 0;
    z-index: 100;
}

.logo {
    font-size: 20px;
    font-weight: bold;
}

nav ul {
    display: flex;
    list-style: none;
}

nav ul li {
    margin-left: 20px;
}

nav ul li a {
    color: white;
    text-decoration: none;
    padding: 6px 12px;
    border-radius: 5px;
    transition: 0.3s;
}

nav ul li a:hover {
    background: white;
    color: #1e3d59;
}

.container {
    max-width: 500px;
    background: #fff;
    margin: 120px auto 40px auto;
    padding: 30px 40px;
    border-radius: 10px;
    box-shadow: 0 10px 30px rgba(0,0,0,0.1);
}

h2 {
    text-align: center;
    margin-bottom: 25px;
    color: #1e3d59;
}

form input, form select {
    width: 100%;
    padding: 12px 15px;
    margin: 10px 0;
    border-radius: 5px;
    border: 1px solid #ccc;
    font-size: 14px;
}

form button {
    width: 100%;
    background: #8b5e34;
    color: white;
    border: none;
    padding: 12px;
    margin-top: 15px;
    border-radius: 5px;
    font-size: 16px;
    cursor: pointer;
}

form button:hover {
    background: #6d4526;
}

footer {
    background: #1e3d59;
    color: white;
    text-align: center;
    padding: 15px;
    margin-top: 40px;
}

</style>
</head>

<body>

<header>
    <div class="logo">📚 Book Nest</div>
    <nav>
        <ul>
            <li><a href="index.jsp">Home</a></li>
            <li><a href="#gallery">Books</a></li>
            <li><a href="#services">Services</a></li>
            <li><a href="#contact">Contact</a></li>
            <li><a href="register">Register</a></li>
        </ul>
    </nav>
</header>

<div class="container">
    <h2>Create an Account</h2>
    <form action="#" method="post">
        <input type="text" name="fullname" placeholder="Full Name" required>
        <input type="email" name="email" placeholder="Email Address" required>
        <input type="password" name="password" placeholder="Password" required>
        <input type="password" name="confirm_password" placeholder="Confirm Password" required>
        <select name="membership" required>
            <option value="">Select Membership Type</option>
            <option value="standard">Standard</option>
            <option value="premium">Premium</option>
        </select>
        <input type="text" name="address" placeholder="Address" required>
        <input type="tel" name="phone" placeholder="Phone Number" required>
        <button type="submit">Register</button>
    </form>
</div>

<footer>
    <p>© 2026 Book Nest | Designed by Sumi</p>
</footer>

</body>
</html>