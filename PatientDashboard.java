
package siri;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class PatientDashboard extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("patientEmail") == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");

        String email = (String) session.getAttribute("patientEmail");

        response.getWriter().println(
            "<html><head><title>Patient Dashboard</title>" +
            "<link rel='stylesheet' href='style.css'></head><body>" +

            "<h1>Welcome to Smart Hospital</h1>" +
            "<h2>Patient Dashboard</h2>" +

            "<p>Logged in as: " + email + "</p>" +

            "<a href='doctors'>View Doctors</a><br><br>" +

            "<a href='bookAppointment'>Book Appointment</a><br><br>" +

            "<a href='appointments'>My Appointments</a><br><br>" +

            "<a href='logout'>Logout</a>" +

            "</body></html>"
        );
    }
}
