package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;
import model.Job;

public class JobDAO {

    // ==========================================
    // SEARCH JOBS
    // ==========================================

    public List<Job> searchJobs(
            String designation,
            String location,
            double salary) {

        List<Job> jobs =
                new ArrayList<>();

        String sql =
                "SELECT * FROM jobs " +
                "WHERE designation LIKE ? " +
                "AND location LIKE ? " +
                "AND salary >= ? " +
                "ORDER BY job_id DESC";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    "%" + designation + "%"
            );

            ps.setString(
                    2,
                    "%" + location + "%"
            );

            ps.setDouble(
                    3,
                    salary
            );

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Job job =
                        createJobFromResultSet(rs);

                jobs.add(job);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return jobs;
    }


    // ==========================================
    // POST JOB
    // ==========================================

    public boolean postJob(Job job) {

        String sql =
                "INSERT INTO jobs " +
                "(company_id, designation, description, " +
                "location, salary, skills) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    job.getCompanyId()
            );

            ps.setString(
                    2,
                    job.getDesignation()
            );

            ps.setString(
                    3,
                    job.getDescription()
            );

            ps.setString(
                    4,
                    job.getLocation()
            );

            ps.setDouble(
                    5,
                    job.getSalary()
            );

            ps.setString(
                    6,
                    job.getSkills()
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
    // VIEW MY JOBS
    // ==========================================

    public List<Job> getJobsByCompany(
            int companyId) {

        List<Job> jobs =
                new ArrayList<>();

        String sql =
                "SELECT * FROM jobs " +
                "WHERE company_id = ? " +
                "ORDER BY job_id DESC";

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

            while (rs.next()) {

                Job job =
                        createJobFromResultSet(rs);

                jobs.add(job);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return jobs;
    }


    // ==========================================
    // CHECK IF JOB EXISTS
    // ==========================================

    public boolean jobExists(int jobId) {

        String sql =
                "SELECT job_id " +
                "FROM jobs " +
                "WHERE job_id = ?";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    jobId
            );

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return true;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // ==========================================
    // CREATE JOB OBJECT
    // ==========================================

    private Job createJobFromResultSet(
            ResultSet rs) throws Exception {

        Job job =
                new Job();

        job.setJobId(
                rs.getInt(
                        "job_id"
                )
        );

        job.setCompanyId(
                rs.getInt(
                        "company_id"
                )
        );

        job.setDesignation(
                rs.getString(
                        "designation"
                )
        );

        job.setDescription(
                rs.getString(
                        "description"
                )
        );

        job.setLocation(
                rs.getString(
                        "location"
                )
        );

        job.setSalary(
                rs.getDouble(
                        "salary"
                )
        );

        job.setSkills(
                rs.getString(
                        "skills"
                )
        );

        return job;
    }
}