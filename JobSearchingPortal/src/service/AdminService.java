package service;

import java.util.Scanner;

import dao.AdminDAO;
import model.User;

public class AdminService {

    private AdminDAO adminDAO = new AdminDAO();

    // ==========================================
    // ADMIN MENU
    // ==========================================

    public void showAdminMenu(User user, Scanner sc) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("          ADMIN MENU");
            System.out.println("================================");

            System.out.println("Welcome, " + user.getName());

            System.out.println("1. View All Users");
            System.out.println("2. View All Jobs");
            System.out.println("3. View All Applications");
            System.out.println("4. View Companies");
            System.out.println("5. View Applicants");
            System.out.println("6. Logout");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n===== ALL USERS =====");

                    adminDAO.viewAllUsers();

                    break;

                case 2:

                    System.out.println("\n===== ALL JOBS =====");

                    adminDAO.viewAllJobs();

                    break;

                case 3:

                    System.out.println("\n===== ALL APPLICATIONS =====");

                    adminDAO.viewAllApplications();

                    break;

                case 4:

                    System.out.println("\n===== ALL COMPANIES =====");

                    adminDAO.viewCompanies();

                    break;

                case 5:

                    System.out.println("\n===== ALL APPLICANTS =====");

                    adminDAO.viewApplicants();

                    break;

                case 6:

                    System.out.println("\nLogging out...");

                    return;

                default:

                    System.out.println("\nInvalid choice!");
            }
        }
    }
}