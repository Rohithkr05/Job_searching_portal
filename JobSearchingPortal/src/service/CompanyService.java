package service;

import java.util.List;
import java.util.Scanner;

import dao.ApplicationDAO;
import dao.JobDAO;
import model.Job;
import model.User;

public class CompanyService {

    private JobDAO jobDAO = new JobDAO();

    private ApplicationDAO applicationDAO =
            new ApplicationDAO();


    // ==========================================
    // COMPANY MENU
    // ==========================================

    public void showCompanyMenu(
            User user,
            Scanner sc) {

        while (true) {

            System.out.println(
                    "\n================================"
            );

            System.out.println(
                    "        COMPANY MENU"
            );

            System.out.println(
                    "================================"
            );

            System.out.println(
                    "Welcome, " +
                    user.getName()
            );

            System.out.println(
                    "1. Post Job"
            );

            System.out.println(
                    "2. View My Jobs"
            );

            System.out.println(
                    "3. View Applicants"
            );

            System.out.println(
                    "4. Update Application Status"
            );

            System.out.println(
                    "5. Logout"
            );

            System.out.print(
                    "Enter your choice: "
            );

            int choice =
                    sc.nextInt();

            sc.nextLine();


            switch (choice) {


                // ==================================
                // POST JOB
                // ==================================

                case 1:

                    postJob(
                            user,
                            sc
                    );

                    break;


                // ==================================
                // VIEW MY JOBS
                // ==================================

                case 2:

                    viewMyJobs(
                            user
                    );

                    break;


                // ==================================
                // VIEW APPLICANTS
                // ==================================

                case 3:

                    System.out.println(
                            "\n===== VIEW APPLICANTS ====="
                    );

                    applicationDAO.viewApplicants(
                            user.getUserId()
                    );

                    break;


                // ==================================
                // UPDATE APPLICATION STATUS
                // ==================================

                case 4:

                    updateApplicationStatus(
                            user,
                            sc
                    );

                    break;


                // ==================================
                // LOGOUT
                // ==================================

                case 5:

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
    // POST JOB
    // ==========================================

    private void postJob(
            User user,
            Scanner sc) {

        System.out.println(
                "\n===== POST A NEW JOB ====="
        );


        System.out.print(
                "Enter Designation: "
        );

        String designation =
                sc.nextLine();


        System.out.print(
                "Enter Job Description: "
        );

        String description =
                sc.nextLine();


        System.out.print(
                "Enter Location: "
        );

        String location =
                sc.nextLine();


        System.out.print(
                "Enter Salary: "
        );

        double salary =
                sc.nextDouble();

        sc.nextLine();


        System.out.print(
                "Enter Required Skills: "
        );

        String skills =
                sc.nextLine();


        // ==========================================
        // CREATE JOB OBJECT
        // ==========================================

        Job job =
                new Job(
                        user.getUserId(),
                        designation,
                        description,
                        location,
                        salary,
                        skills
                );


        // ==========================================
        // SAVE JOB
        // ==========================================

        boolean result =
                jobDAO.postJob(job);


        if (result) {

            System.out.println(
                    "\nJob Posted Successfully!"
            );

        } else {

            System.out.println(
                    "\nFailed to Post Job!"
            );
        }
    }


    // ==========================================
    // VIEW MY JOBS
    // ==========================================

    private void viewMyJobs(
            User user) {

        System.out.println(
                "\n===== MY JOBS ====="
        );


        List<Job> jobs =
                jobDAO.getJobsByCompany(
                        user.getUserId()
                );


        if (jobs.isEmpty()) {

            System.out.println(
                    "\nYou have not posted any jobs yet."
            );

            return;
        }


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


    // ==========================================
    // UPDATE APPLICATION STATUS
    // ==========================================

    private void updateApplicationStatus(
            User user,
            Scanner sc) {

        System.out.println(
                "\n===== UPDATE APPLICATION STATUS ====="
        );


        System.out.print(
                "Enter Application ID: "
        );

        int applicationId =
                sc.nextInt();

        sc.nextLine();


        // ==========================================
        // SELECT STATUS
        // ==========================================

        System.out.println(
                "\nSelect New Status:"
        );

        System.out.println(
                "1. Shortlisted"
        );

        System.out.println(
                "2. Interview"
        );

        System.out.println(
                "3. Selected"
        );

        System.out.println(
                "4. Rejected"
        );


        System.out.print(
                "Enter choice: "
        );


        int statusChoice =
                sc.nextInt();

        sc.nextLine();


        String status;


        switch (statusChoice) {

            case 1:

                status =
                        "Shortlisted";

                break;


            case 2:

                status =
                        "Interview";

                break;


            case 3:

                status =
                        "Selected";

                break;


            case 4:

                status =
                        "Rejected";

                break;


            default:

                System.out.println(
                        "\nInvalid status choice!"
                );

                return;
        }


        // ==========================================
        // UPDATE DATABASE
        // ==========================================

        boolean result =
                applicationDAO.updateApplicationStatus(
                        applicationId,
                        user.getUserId(),
                        status
                );


        if (result) {

            System.out.println(
                    "\nApplication Status Updated Successfully!"
            );

            System.out.println(
                    "Application ID: " +
                    applicationId
            );

            System.out.println(
                    "New Status: " +
                    status
            );

        } else {

            System.out.println(
                    "\nFailed to Update Application Status!"
            );

            System.out.println(
                    "Make sure the Application ID belongs to your job."
            );
        }
    }
}