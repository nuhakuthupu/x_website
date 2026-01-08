<%-- 
    Document   : contact.jsp
    Created on : Jan 8, 2026, 6:10:00 AM
    Author     : Nuhail
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Contact Us</title>
        <link rel="stylesheet" href="styles.css">
    </head>
    <body>
        <h1>Contact Us</h1>
        
        <form action="Contact" method="post">
            Name: <input type="text" name="name" required><br><br>
            Email: <input type="email" name="email" required><br><br>
            Message:<br>
            <textarea name="message" rows="5" cols="30"></textarea><br><br>
            <button type="submit">Send</button>
        </form>
        <a href="index.jsp"Back to Home</a>
    </body>
</html>
