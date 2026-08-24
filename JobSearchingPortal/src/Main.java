import java.util.Scanner;

import dao.UserDAO;
import model.User;
import service.ApplicantService;
import service.CompanyService;
import service.AdminService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();

        ApplicantService applicantService =
                new ApplicantService();

        CompanyService companyService =
                new CompanyService();

        AdminService adminService =
                new AdminService();


        // ==========================================
        // MAIN MENU
        // ==========================================

        while (true) {

            System.out.println("\n================================");
            System.out.println("      JOB SEARCHING PORTAL");
            System.out.println("================================");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();


            switch (choice) {


                // ==================================
                // REGISTER
                // ==================================

                case 1:

                    System.out.println(
                            "\n===== USER REGISTRATION ====="
                    );

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();


                    System.out.println("\nSelect Role:");

                    System.out.println("1. Applicant");
                    System.out.println("2. Company");

                    System.out.print("Enter choice: ");

                    int roleChoice = sc.nextInt();
                    sc.nextLine();


                    String role;


                    if (roleChoice == 1) {

                        role = "APPLICANT";

                    } else if (roleChoice == 2) {

                        role = "COMPANY";

                    } else {

                        System.out.println(
                                "Invalid role!"
                        );

                        break;
                    }


                    User user = new User(
                            name,
                            email,
                            password,
                            role
                    );


                    userDAO.registerUser(user);

                    break;


                // ==================================
                // LOGIN
                // ==================================

                case 2:

                    System.out.println(
                            "\n===== USER LOGIN ====="
                    );

                    System.out.print("Enter Email: ");

                    String loginEmail =
                            sc.nextLine();


                    System.out.print("Enter Password: ");

                    String loginPassword =
                            sc.nextLine();


                    User loggedInUser =
                            userDAO.loginUser(
                                    loginEmail,
                                    loginPassword
                            );


                    // ==================================
                    // LOGIN SUCCESS
                    // ==================================

                    if (loggedInUser != null) {

                        System.out.println(
                                "\nLogin Successful!"
                        );

                        System.out.println(
                                "Welcome, " +
                                loggedInUser.getName()
                        );


                        // ==================================
                        // APPLICANT
                        // ==================================

                        if (loggedInUser.getRole()
                                .equalsIgnoreCase("APPLICANT")) {

                            applicantService.showApplicantMenu(
                                    loggedInUser,
                                    sc
                            );
                        }


                        // ==================================
                        // COMPANY
                        // ==================================

                        else if (loggedInUser.getRole()
                                .equalsIgnoreCase("COMPANY")) {

                            companyService.showCompanyMenu(
                                    loggedInUser,
                                    sc
                            );
                        }


                        // ==================================
                        // ADMIN
                        // ==================================

                        else if (loggedInUser.getRole()
                                .equalsIgnoreCase("ADMIN")) {

                            adminService.showAdminMenu(
                                    loggedInUser,
                                    sc
                            );
                        }


                        // ==================================
                        // UNKNOWN ROLE
                        // ==================================

                        else {

                            System.out.println(
                                    "\nUnknown user role: " +
                                    loggedInUser.getRole()
                            );
                        }

                    } else {

                        System.out.println(
                                "\nInvalid Email or Password!"
                        );
                    }

                    break;


                // ==================================
                // EXIT
                // ==================================

                case 3:

                    System.out.println(
                            "\nThank you for using " +
                            "Job Searching Portal!"
                    );

                    sc.close();

                    System.exit(0);

                    break;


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
}