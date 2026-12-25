
package siri;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DoctorDashboard extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("doctorEmail") == null) {
            response.sendRedirect("doctor-login.html");
            return;
        }

        String email = (String) session.getAttribute("doctorEmail");

        response.setContentType("text/html");

        response.getWriter().println(
            "<html><head><title>Doctor Dashboard</title>" +
            "<link rel='stylesheet' href='style.css'></head><body>" +

            "<h1>Smart Hospital</h1>" +
            "<h2>Doctor Dashboard</h2>" +
            "<p>Welcome, " + email + "</p>" +

            "<h3>Doctor Portal</h3>" +
            "<p>You are successfully logged in.</p>" +

            "<a href='dashboard'>Patient Dashboard</a>" +

            "</body></html>"
        );
    }
}

