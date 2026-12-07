import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LostFoundSystem system = new LostFoundSystem();

        while (true) {
            if (!system.isLoggedIn()) {
                System.out.println("\n=== Campus Lost & Found Management System ===");
                System.out.println("1. Login (Student / Admin)");
                System.out.println("2. Student Registration");
                System.out.println("3. Forgot Password");
                System.out.println("0. Exit");
                System.out.print("Choose option: ");
                String choice = sc.nextLine();

                if (choice.equals("1")) {
                    system.login(sc);
                } else if (choice.equals("2")) {
                    system.registerStudent(sc);
                } else if (choice.equals("3")) {
                    system.forgotPassword(sc);
                } else if (choice.equals("0")) {
                    System.out.println("Exiting system. Goodbye!");
                    break;
                } else {
                    System.out.println("Invalid option! Please try again.");
                }
            } else {
                System.out.println("\n=== Main Dashboard ===");
                System.out.println("1. Report Lost Item");
                System.out.println("2. Report Found Item");
                System.out.println("3. View All Items (Privacy Protected)");
                System.out.println("4. Smart Match Lost & Found");
                System.out.println("5. Secure Claim Item");
                System.out.println("6. Admin Claim Verification & Return");
                System.out.println("7. Activity & Summary Dashboard");
                System.out.println("8. Logout");
                System.out.print("Choose option: ");
                String choice = sc.nextLine();

                if (choice.equals("1")) {
                    system.reportItem(sc, true);
                } else if (choice.equals("2")) {
                    system.reportItem(sc, false);
                } else if (choice.equals("3")) {
                    system.viewAllItems();
                } else if (choice.equals("4")) {
                    system.smartMatch();
                } else if (choice.equals("5")) {
                    system.claimItem(sc);
                } else if (choice.equals("6")) {
                    system.verifyClaims(sc);
                } else if (choice.equals("7")) {
                    system.showSummaryDashboard();
                } else if (choice.equals("8")) {
                    system.logout();
                } else {
                    System.out.println("Invalid option! Please try again.");
                }
            }
        }
        sc.close();
    }
}