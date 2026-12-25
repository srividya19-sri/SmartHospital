
package siri;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AdminDashboard extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("admin") == null) {
            response.sendRedirect("admin-login.html");
            return;
        }

        response.setContentType("text/html");

        response.getWriter().println(
            "<html><head><title>Admin Dashboard</title>" +
            "<link rel='stylesheet' href='style.css'></head><body>" +

            "<h1>Smart Hospital</h1>" +
            "<h2>Admin Dashboard</h2>" +
            "<p>Welcome Admin!</p>" +

            "<h3>Management Panel</h3>" +
            "<p>Admin login successful.</p>" +

            "<a href='index.html'>Home</a>" +

            "</body></html>"
        );
    }
}
