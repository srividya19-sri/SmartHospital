
package siri;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class MyAppointments extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("patientEmail") == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");

        String email = (String) session.getAttribute("patientEmail");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/smart_hospital",
                "root",
                "987654321"
            );

            String sql = "SELECT a.appointment_id, d.name, " +
                "d.specialization, a.appointment_date, " +
                "a.appointment_time, a.status " +
                "FROM appointments a " +
                "JOIN patients p ON a.patient_id = p.patient_id " +
                "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                "WHERE p.email = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            var out = response.getWriter();

            out.println("<html><head><title>My Appointments</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head><body>");
            out.println("<h1>My Appointments</h1>");

            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>ID</th><th>Doctor</th>" +
                "<th>Specialization</th><th>Date</th>" +
                "<th>Time</th><th>Status</th></tr>");

            boolean found = false;

            while (rs.next()) {
                found = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("appointment_id") + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("specialization") + "</td>");
                out.println("<td>" + rs.getDate("appointment_date") + "</td>");
                out.println("<td>" + rs.getTime("appointment_time") + "</td>");
                out.println("<td>" + rs.getString("status") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            if (!found) {
                out.println("<p>No appointments found.</p>");
            }

            out.println("<br><a href='dashboard'>Back to Dashboard</a>");
            out.println("</body></html>");

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Unable to load appointments.");
        }
    }
}
