package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import db.DBConnection;

public class ResumeDAO {

    // ==========================================
    // UPLOAD RESUME
    // ==========================================

    public boolean uploadResume(
            int applicantId,
            String resumeText) {

        String sql =
                "INSERT INTO resume " +
                "(applicant_id, resume_text) " +
                "VALUES (?, ?)";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    applicantId
            );

            ps.setString(
                    2,
                    resumeText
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