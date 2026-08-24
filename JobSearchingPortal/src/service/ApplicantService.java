package service;

import java.util.List;
import java.util.Scanner;

import dao.ApplicationDAO;
import dao.JobDAO;
import dao.ResumeDAO;
import dao.UserDAO;

import model.Application;
import model.Job;
import model.User;

public class ApplicantService {

    private JobDAO jobDAO =
            new JobDAO();

    private ApplicationDAO applicationDAO =
            new ApplicationDAO();

    private ResumeDAO resumeDAO =
            new ResumeDAO();

    private UserDAO userDAO =
            new UserDAO();


    // ==========================================
    // APPLICANT MENU
    // ==========================================

    public void showApplicantMenu(
            User user,
            Scanner sc) {

        while (true) {

            System.out.println(
                    "\n================================"
            );

            System.out.println(
                    "       APPLICANT MENU"
            );

            System.out.println(
                    "================================"
            );

            System.out.println(
                    "Welcome, " +
                    user.getName()
            );

            System.out.println(
                    "1. Search Jobs"
            );

            System.out.println(
                    "2. Apply for Job"
            );

            System.out.println(
                    "3. Upload Resume"
            );

            System.out.println(
                    "4. View My Applications"
            );

            System.out.println(
                    "5. Update Profile"
            );

            System.out.println(
                    "6. Logout"
            );

            System.out.print(
                    "Enter your choice: "
            );

            int choice =
                    sc.nextInt();

            sc.nextLine();


            switch (choice) {


                // ==================================
                // SEARCH JOBS
                // ==================================

                case 1:

                    searchJobs(sc);

                    break;


                // ==================================
                // APPLY FOR JOB
                // ==================================

                case 2:

                    applyForJob(
                            user,
                            sc
                    );

                    break;


                // ==================================
                // UPLOAD RESUME
                // ==================================

                case 3:

                    uploadResume(
                            user,
                            sc
                    );

                    break;


                // ==================================
                // VIEW MY APPLICATIONS
                // ==================================

                case 4:

                    viewMyApplications(
                            user
                    );

                    break;


                // ==================================
                // UPDATE PROFILE
                // ==================================

                case 5:

                    updateProfile(
                            user,
                            sc
                    );

                    break;


                // ==================================
                // LOGOUT
                // ==================================

                case 6:

                    System.out.println(
                            "\nLogging out..."
                    );

                    return;


                // ==================================
                // INVALID CHOICE
                // ==================================

                default:

                    System.out.println(
                            "\nInvalid choice!"
                    );
            }
        }
    }


    // ==========================================
    // SEARCH JOBS
    // ==========================================

    private void searchJobs(
            Scanner sc) {

        System.out.println(
                "\n===== SEARCH JOBS ====="
        );


        System.out.print(
                "Enter Designation: "
        );

        String designation =
                sc.nextLine();


        System.out.print(
                "Enter Location: "
        );

        String location =
                sc.nextLine();


        System.out.print(
                "Enter Minimum Salary: "
        );

        double salary =
                sc.nextDouble();

        sc.nextLine();


        List<Job> jobs =
                jobDAO.searchJobs(
                        designation,
                        location,
                        salary
                );


        if (jobs.isEmpty()) {

            System.out.println(
                    "\nNo jobs found!"
            );

        } else {

            System.out.println(
                    "\n===== JOBS FOUND ====="
            );


            for (Job job : jobs) {

                System.out.println(
                        "\nJob ID: " +
                        job.getJobId()
                );

                System.out.println(
                        "Designation: " +
                        job.getDesignation()
                );

                System.out.println(
                        "Description: " +
                        job.getDescription()
                );

                System.out.println(
                        "Location: " +
                        job.getLocation()
                );

                System.out.println(
                        "Salary: " +
                        job.getSalary()
                );

                System.out.println(
                        "Skills: " +
                        job.getSkills()
                );

                System.out.println(
                        "----------------------------"
                );
            }
        }
    }


    // ==========================================
    // APPLY FOR JOB
    // ==========================================

    private void applyForJob(
            User user,
            Scanner sc) {

        System.out.println(
                "\n===== APPLY FOR JOB ====="
        );


        System.out.print(
                "Enter Job ID: "
        );

        int jobId =
                sc.nextInt();

        sc.nextLine();


        Application application =
                new Application(
                        jobId,
                        user.getUserId()
                );


        boolean result =
                applicationDAO.applyForJob(
                        application
                );


        if (result) {

            System.out.println(
                    "\nApplication Submitted Successfully!"
            );

            System.out.println(
                    "Application Status: Applied"
            );

        } else {

            System.out.println(
                    "\nFailed to Submit Application!"
            );
        }
    }


    // ==========================================
    // UPLOAD RESUME
    // ==========================================

    private void uploadResume(
            User user,
            Scanner sc) {

        System.out.println(
                "\n===== UPLOAD RESUME ====="
        );


        System.out.println(
                "Enter your resume details:"
        );


        // ==========================================
        // EDUCATION
        // ==========================================

        System.out.print(
                "Education: "
        );

        String education =
                sc.nextLine();


        // ==========================================
        // SKILLS
        // ==========================================

        System.out.print(
                "Skills: "
        );

        String skills =
                sc.nextLine();


        // ==========================================
        // EXPERIENCE
        // ==========================================

        System.out.print(
                "Experience: "
        );

        String experience =
                sc.nextLine();


        // ==========================================
        // PROJECTS
        // ==========================================

        System.out.print(
                "Projects: "
        );

        String projects =
                sc.nextLine();


        // ==========================================
        // CREATE RESUME TEXT
        // ==========================================

        String resumeText =
                "Education: " +
                education +
                "\nSkills: " +
                skills +
                "\nExperience: " +
                experience +
                "\nProjects: " +
                projects;


        // ==========================================
        // SAVE RESUME
        // ==========================================

        boolean result =
                resumeDAO.uploadResume(
                        user.getUserId(),
                        resumeText
                );


        if (result) {

            System.out.println(
                    "\nResume uploaded successfully!"
            );

        } else {

            System.out.println(
                    "\nFailed to upload resume!"
            );
        }
    }


    // ==========================================
    // VIEW MY APPLICATIONS
    // ==========================================

    private void viewMyApplications(
            User user) {

        System.out.println(
                "\n===== MY APPLICATIONS ====="
        );


        List<Application> applications =
                applicationDAO.getMyApplications(
                        user.getUserId()
                );


        if (applications.isEmpty()) {

            System.out.println(
                    "\nYou have not applied for any jobs yet."
            );

        } else {

            for (
                    Application application :
                    applications
            ) {

                System.out.println(
                        "\nApplication ID: " +
                        application.getApplicationId()
                );

                System.out.println(
                        "Job ID: " +
                        application.getJobId()
                );

                System.out.println(
                        "Applicant ID: " +
                        application.getApplicantId()
                );

                System.out.println(
                        "Status: " +
                        application.getStatus()
                );

                System.out.println(
                        "----------------------------"
                );
            }
        }
    }


    // ==========================================
    // UPDATE PROFILE
    // ==========================================

    private void updateProfile(
            User user,
            Scanner sc) {

        System.out.println(
                "\n===== UPDATE PROFILE ====="
        );


        // ==========================================
        // DISPLAY CURRENT DETAILS
        // ==========================================

        System.out.println(
                "Current Name: " +
                user.getName()
        );

        System.out.println(
                "Current Email: " +
                user.getEmail()
        );


        // ==========================================
        // ENTER NEW NAME
        // ==========================================

        System.out.print(
                "\nEnter New Name: "
        );

        String newName =
                sc.nextLine();


        // ==========================================
        // ENTER NEW EMAIL
        // ==========================================

        System.out.print(
                "Enter New Email: "
        );

        String newEmail =
                sc.nextLine();


        // ==========================================
        // ENTER NEW PASSWORD
        // ==========================================

        System.out.print(
                "Enter New Password: "
        );

        String newPassword =
                sc.nextLine();


        // ==========================================
        // UPDATE DATABASE
        // ==========================================

        boolean result =
                userDAO.updateProfile(
                        user.getUserId(),
                        newName,
                        newEmail,
                        newPassword
                );


        // ==========================================
        // UPDATE CURRENT USER OBJECT
        // ==========================================

        if (result) {

            user.setName(
                    newName
            );

            user.setEmail(
                    newEmail
            );

            user.setPassword(
                    newPassword
            );


            System.out.println(
                    "\nProfile Updated Successfully!"
            );


            System.out.println(
                    "Updated Name: " +
                    user.getName()
            );


            System.out.println(
                    "Updated Email: " +
                    user.getEmail()
            );

        } else {

            System.out.println(
                    "\nFailed to Update Profile!"
            );
        }
    }
}