package model;

public class Application {

    private int applicationId;
    private int jobId;
    private int applicantId;
    private String status;

    public Application() {
    }

    public Application(int jobId, int applicantId) {
        this.jobId = jobId;
        this.applicantId = applicantId;
        this.status = "Applied";
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public int getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(int applicantId) {
        this.applicantId = applicantId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}