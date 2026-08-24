package model;

public class Job {

    private int jobId;
    private int companyId;
    private String designation;
    private String description;
    private String location;
    private double salary;
    private String skills;

    public Job() {
    }

    public Job(int companyId, String designation, String description,
               String location, double salary, String skills) {

        this.companyId = companyId;
        this.designation = designation;
        this.description = description;
        this.location = location;
        this.salary = salary;
        this.skills = skills;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }
}