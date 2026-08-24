package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;

public class AdminDAO {

    // ==========================================
    // VIEW ALL USERS
    // ==========================================

    public void viewAllUsers() {

        String sql =
                "SELECT user_id, name, email, role " +
                "FROM users " +
                "ORDER BY user_id";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "\nUser ID : " +
                        rs.getInt("user_id")
                );

                System.out.println(
                        "Name : " +
                        rs.getString("name")
                );

                System.out.println(
                        "Email : " +
                        rs.getString("email")
                );

                System.out.println(
                        "Role : " +
                        rs.getString("role")
                );

                System.out.println(
                        "--------------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No users found."
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // ==========================================
    // VIEW ALL JOBS
    // ==========================================

    public void viewAllJobs() {

        String sql =
                "SELECT j.job_id, " +
                "j.company_id, " +
                "u.name AS company_name, " +
                "j.designation, " +
                "j.location, " +
                "j.salary, " +
                "j.skills " +
                "FROM jobs j " +
                "JOIN users u " +
                "ON j.company_id = u.user_id " +
                "ORDER BY j.job_id";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "\nJob ID : " +
                        rs.getInt("job_id")
                );

                System.out.println(
                        "Company : " +
                        rs.getString("company_name")
                );

                System.out.println(
                        "Designation : " +
                        rs.getString("designation")
                );

                System.out.println(
                        "Location : " +
                        rs.getString("location")
                );

                System.out.println(
                        "Salary : " +
                        rs.getDouble("salary")
                );

                System.out.println(
                        "Skills : " +
                        rs.getString("skills")
                );

                System.out.println(
                        "--------------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No jobs found."
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // ==========================================
    // VIEW ALL APPLICATIONS
    // ==========================================

    public void viewAllApplications() {

        String sql =
                "SELECT a.application_id, " +
                "j.designation, " +
                "c.name AS company_name, " +
                "u.name AS applicant_name, " +
                "u.email AS applicant_email, " +
                "a.status " +
                "FROM applications a " +
                "JOIN jobs j " +
                "ON a.job_id = j.job_id " +
                "JOIN users u " +
                "ON a.applicant_id = u.user_id " +
                "JOIN users c " +
                "ON j.company_id = c.user_id " +
                "ORDER BY a.application_id";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "\nApplication ID : " +
                        rs.getInt("application_id")
                );

                System.out.println(
                        "Job : " +
                        rs.getString("designation")
                );

                System.out.println(
                        "Company : " +
                        rs.getString("company_name")
                );

                System.out.println(
                        "Applicant : " +
                        rs.getString("applicant_name")
                );

                System.out.println(
                        "Applicant Email : " +
                        rs.getString("applicant_email")
                );

                System.out.println(
                        "Status : " +
                        rs.getString("status")
                );

                System.out.println(
                        "--------------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No applications found."
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // ==========================================
    // VIEW COMPANIES
    // ==========================================

    public void viewCompanies() {

        String sql =
                "SELECT user_id, name, email " +
                "FROM users " +
                "WHERE role = 'COMPANY' " +
                "ORDER BY user_id";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "\nCompany ID : " +
                        rs.getInt("user_id")
                );

                System.out.println(
                        "Company Name : " +
                        rs.getString("name")
                );

                System.out.println(
                        "Email : " +
                        rs.getString("email")
                );

                System.out.println(
                        "--------------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No companies found."
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // ==========================================
    // VIEW APPLICANTS
    // ==========================================

    public void viewApplicants() {

        String sql =
                "SELECT user_id, name, email " +
                "FROM users " +
                "WHERE role = 'APPLICANT' " +
                "ORDER BY user_id";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "\nApplicant ID : " +
                        rs.getInt("user_id")
                );

                System.out.println(
                        "Applicant Name : " +
                        rs.getString("name")
                );

                System.out.println(
                        "Email : " +
                        rs.getString("email")
                );

                System.out.println(
                        "--------------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No applicants found."
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}