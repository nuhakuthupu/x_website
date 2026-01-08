package com.company;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;

/**
 *
 * @author Nuhail
 */
@WebServlet("/Contact")
public class ContactController extends HttpServlet {
    private final String DB_URL = "jdbc:mysql://localhost:3306/x_website";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = "";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String sql = "INSERT INTO contacts(name, email, message) VALUES (?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, name);
                stmt.setString(2, email);
                stmt.setString(3, message);
                stmt.executeUpdate();
                
                out.println("<h2>Thank You!</h2>");
                out.println("<p>Your message has been saved successfully.</p>");
                
                conn.close();
            }
        }
        catch (ClassNotFoundException | SQLException e) {
            out.println("<h2>Error:</h2>");
            out.println(e.getMessage());
        }
        out.println("<br><a href='index.jsp'>Back to Home</a>");
    }
}
