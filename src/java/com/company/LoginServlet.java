/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.company;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;
import javax.servlet.annotation.WebServlet;

/**
 *
 * @author Nuhail
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private final String DB_URL = "jdbc:mysql://localhost:3306/x_website";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = "";
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String sql = "SELECT * FROM admin WHERE username=? AND password=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, username);
                stmt.setString(2, password);
                
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    Statement s = conn.createStatement();
                    ResultSet messages = s.executeQuery("SELECT * FROM contacts ORDER BY created_at DESC");
                    
                    out.println("<h1>Contact Messages</h1>");
                    out.println("<table border='1'>");
                    out.println("<tr><th>ID</th><th>Name</th><th>Email</th><th>Message</th><th>Date</th></tr>");
                    
                    while (messages.next()) {
                        out.println("<tr>"
                                + "<td>" + messages.getInt("id") + "</td>"
                                        + "<td>" + messages.getString("name") + "</td>"
                                                + "<td>" + messages.getString("email") + "</td>"
                                                        + "<td>" + messages.getString("message") + "</td>"
                                                                + "<td>" + messages.getTimestamp("created_at") + "</td>"
                                                                        + "</tr>");
                    }
                    out.println("</table>");
                }
                else {
                    out.println("<h2>Login Failed</h2>");
                    out.println("<a href='admin.jsp'>Try Again</a>");
                }
            }
        }
        catch (ClassNotFoundException | SQLException e) {
            out.println("<h2>Error:</h2>" + e.getMessage());
        }    
    }
}
