package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;
import model.Application;

public class ApplicationDAO {

    // ==========================================
    // APPLY FOR JOB
    // PREVENT DUPLICATE APPLICATION
    // ==========================================

    public boolean applyForJob(Application application) {

        try {

            Connection con =
                    DBConnection.getConnection();


            // ==========================================
            // CHECK IF JOB EXISTS
            // ==========================================

            String jobCheckSql =
                    "SELECT job_id FROM jobs " +
                    "WHERE job_id = ?";

            PreparedStatement jobCheckPs =
                    con.prepareStatement(jobCheckSql);

            jobCheckPs.setInt(
                    1,
                    application.getJobId()
            );

            ResultSet jobRs =
                    jobCheckPs.executeQuery();

            if (!jobRs.next()) {

                System.out.println(
                        "\nJob ID does not exist!"
                );

                return false;
            }


            // ==========================================
            // CHECK DUPLICATE APPLICATION
            // ==========================================

            String checkSql =
                    "SELECT application_id " +
                    "FROM applications " +
                    "WHERE job_id = ? " +
                    "AND applicant_id = ?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkSql);

            checkPs.setInt(
                    1,
                    application.getJobId()
            );

            checkPs.setInt(
                    2,
                    application.getApplicantId()
            );

            ResultSet rs =
                    checkPs.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "\nYou have already applied for this job!"
                );

                return false;
            }


            // ==========================================
            // INSERT APPLICATION
            // ==========================================

            String insertSql =
                    "INSERT INTO applications " +
                    "(job_id, applicant_id, status) " +
                    "VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(insertSql);

            ps.setInt(
                    1,
                    application.getJobId()
            );

            ps.setInt(
                    2,
                    application.getApplicantId()
            );

            ps.setString(
                    3,
                    application.getStatus()
            );

            int result =
                    ps.executeUpdate();

            if (result > 0) {

                return true;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // ==========================================
    // VIEW MY APPLICATIONS
    // ==========================================

    public List<Application> getMyApplications(
            int applicantId) {

        List<Application> applications =
                new ArrayList<>();


        String sql =
                "SELECT a.application_id, " +
                "a.job_id, " +
                "a.applicant_id, " +
                "a.status " +
                "FROM applications a " +
                "WHERE a.applicant_id = ? " +
                "ORDER BY a.application_id DESC";


        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    applicantId
            );

            ResultSet rs =
                    ps.executeQuery();


            while (rs.next()) {

                Application application =
                        new Application();


                application.setApplicationId(
                        rs.getInt(
                                "application_id"
                        )
                );


                application.setJobId(
                        rs.getInt(
                                "job_id"
                        )
                );


                application.setApplicantId(
                        rs.getInt(
                                "applicant_id"
                        )
                );


                application.setStatus(
                        rs.getString(
                                "status"
                        )
                );


                applications.add(
                        application
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return applications;
    }


    // ==========================================
    // VIEW APPLICANTS WITH RESUME
    // COMPANY SIDE
    // ==========================================

    public void viewApplicants(
            int companyId) {


        String sql =
                "SELECT a.application_id, " +
                "j.designation, " +
                "u.name AS applicant_name, " +
                "u.email AS applicant_email, " +
                "a.status, " +
                "r.resume_text " +

                "FROM applications a " +

                "JOIN jobs j " +
                "ON a.job_id = j.job_id " +

                "JOIN users u " +
                "ON a.applicant_id = u.user_id " +

                "LEFT JOIN resume r " +
                "ON a.applicant_id = r.applicant_id " +

                "WHERE j.company_id = ? " +

                "ORDER BY a.application_id DESC";


        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    companyId
            );


            ResultSet rs =
                    ps.executeQuery();


            boolean found = false;


            System.out.println(
                    "\n===== APPLICANTS ====="
            );


            while (rs.next()) {

                found = true;


                System.out.println(
                        "\nApplication ID : " +
                        rs.getInt(
                                "application_id"
                        )
                );


                System.out.println(
                        "Job : " +
                        rs.getString(
                                "designation"
                        )
                );


                System.out.println(
                        "Applicant Name : " +
                        rs.getString(
                                "applicant_name"
                        )
                );


                System.out.println(
                        "Applicant Email : " +
                        rs.getString(
                                "applicant_email"
                        )
                );


                System.out.println(
                        "Status : " +
                        rs.getString(
                                "status"
                        )
                );


                System.out.println(
                        "\n----- RESUME -----"
                );


                String resume =
                        rs.getString(
                                "resume_text"
                        );


                if (resume != null &&
                    !resume.trim().isEmpty()) {

                    System.out.println(
                            resume
                    );

                } else {

                    System.out.println(
                            "Resume not uploaded."
                    );
                }


                System.out.println(
                        "--------------------------------"
                );
            }


            if (!found) {

                System.out.println(
                        "No applicants have applied yet."
                );
            }


        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // ==========================================
    // UPDATE APPLICATION STATUS
    // COMPANY SIDE
    // ==========================================

    public boolean updateApplicationStatus(
            int applicationId,
            int companyId,
            String status) {


        String sql =
                "UPDATE applications a " +

                "JOIN jobs j " +
                "ON a.job_id = j.job_id " +

                "SET a.status = ? " +

                "WHERE a.application_id = ? " +

                "AND j.company_id = ?";


        try {

            Connection con =
                    DBConnection.getConnection();


            PreparedStatement ps =
                    con.prepareStatement(sql);


            ps.setString(
                    1,
                    status
            );


            ps.setInt(
                    2,
                    applicationId
            );


            ps.setInt(
                    3,
                    companyId
            );


            int result =
                    ps.executeUpdate();


            if (result > 0) {

                return true;
            }


        } catch (Exception e) {

            e.printStackTrace();
        }


        return false;
    }
}