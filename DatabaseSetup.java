package siri;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseSetup {

    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/smart_hospital";
        String username = "root";
        String password = "987654321";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password);

            Statement stmt = con.createStatement();

            stmt.executeUpdate(
                "CREATE DATABASE IF NOT EXISTS smart_hospital");
            stmt.executeUpdate(
            	    "CREATE TABLE IF NOT EXISTS patients (" +
            	    "patient_id INT AUTO_INCREMENT PRIMARY KEY, " +
            	    "name VARCHAR(100) NOT NULL, " +
            	    "email VARCHAR(100) UNIQUE, " +
            	    "phone VARCHAR(15), " +
            	    "password VARCHAR(255)" +
            	    ")"
            	);

            	System.out.println("Patients table created successfully!");

            System.out.println(
                "Smart Hospital Database Created Successfully!");
            stmt.executeUpdate(
            	    "CREATE TABLE IF NOT EXISTS doctors (" +
            	    "doctor_id INT AUTO_INCREMENT PRIMARY KEY, " +
            	    "name VARCHAR(100) NOT NULL, " +
            	    "specialization VARCHAR(100), " +
            	    "email VARCHAR(100) UNIQUE, " +
            	    "phone VARCHAR(15)" +
            	    ")"
            	);

            	System.out.println("Doctors table created successfully!");
            	stmt.executeUpdate(
            		    "CREATE TABLE IF NOT EXISTS appointments (" +
            		    "appointment_id INT AUTO_INCREMENT PRIMARY KEY, " +
            		    "patient_id INT, " +
            		    "doctor_id INT, " +
            		    "appointment_date DATE, " +
            		    "appointment_time TIME, " +
            		    "status VARCHAR(30) DEFAULT 'BOOKED', " +
            		    "FOREIGN KEY (patient_id) REFERENCES patients(patient_id), " +
            		    "FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)" +
            		    ")"
            		);

            		System.out.println("Appointments table created successfully!");

            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

