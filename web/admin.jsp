<%-- 
    Document   : admin.jsp
    Created on : Jan 8, 2026, 9:51:16 AM
    Author     : Nuhail
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Admin Login</title>
        <link rel="stylesheet" href="styles.css">
    </head>
    <body>
        <h1>Admin Login</h1>
        <form action="LoginServlet" method="post">
            username: <input type="text" name="username" required><br><br>
            password: <input type="text" name="password" required<br><br>
            <button type="submit">Login</button>
        </form>
        <a href="index.jsp"Back to Home</a>
    </body>
</html>
