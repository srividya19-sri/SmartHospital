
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

public class BookAppointment extends HttpServlet {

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
        response.setCharacterEncoding("UTF-8");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/smart_hospital",
                "root",
                "987654321"
            );

            String sql = "SELECT doctor_id, name, specialization FROM doctors";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            var out = response.getWriter();

            out.println("<html><head><title>Book Appointment</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head><body>");

            out.println("<h1>Book Appointment</h1>");
            out.println("<form action='bookAppointment' method='post'>");

            out.println("<label>Select Doctor:</label><br>");
            out.println("<select name='doctor_id' required>");

            while (rs.next()) {
                out.println("<option value='" + rs.getInt("doctor_id") + "'>");
                out.println(rs.getString("name") + " - " +
                            rs.getString("specialization"));
                out.println("</option>");
            }

            out.println("</select><br><br>");

            out.println("<label>Appointment Date:</label><br>");
            out.println("<input type='date' name='appointment_date' required>");
            out.println("<br><br>");

            out.println("<label>Appointment Time:</label><br>");
            out.println("<input type='time' name='appointment_time' required>");
            out.println("<br><br>");

            out.println("<button type='submit'>Book Appointment</button>");
            out.println("</form>");

            out.println("<br><a href='dashboard'>Back to Dashboard</a>");
            out.println("</body></html>");

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Unable to load booking page.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("patientEmail") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String email = (String) session.getAttribute("patientEmail");
        int doctorId = Integer.parseInt(request.getParameter("doctor_id"));
        String date = request.getParameter("appointment_date");
        String time = request.getParameter("appointment_time");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/smart_hospital",
                "root",
                "987654321"
            );

            String patientSql =
                "SELECT patient_id FROM patients WHERE email = ?";

            PreparedStatement patientPs = con.prepareStatement(patientSql);
            patientPs.setString(1, email);

            ResultSet patientRs = patientPs.executeQuery();

            if (!patientRs.next()) {
                response.getWriter().println("Patient not found!");
                con.close();
                return;
            }

            int patientId = patientRs.getInt("patient_id");

            String sql = "INSERT INTO appointments " +
                "(patient_id, doctor_id, appointment_date, appointment_time, status) " +
                "VALUES (?, ?, ?, ?, 'BOOKED')";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setString(3, date);
            ps.setString(4, time);

            ps.executeUpdate();

            response.setContentType("text/html");
            response.getWriter().println(
                "<h1>Appointment Booked Successfully!</h1>" +
                "<a href='dashboard'>Back to Dashboard</a>"
            );

            ps.close();
            patientRs.close();
            patientPs.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Appointment Booking Failed!");
        }
    }
}
