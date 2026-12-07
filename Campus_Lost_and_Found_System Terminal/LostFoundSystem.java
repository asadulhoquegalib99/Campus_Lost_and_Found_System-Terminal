import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class LostFoundSystem {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Item> items = new ArrayList<>();
    private ArrayList<Claim> claims = new ArrayList<>();
    private User currentUser = null;

    public LostFoundSystem() {
        users.add(new Admin("admin", "Admin123#", "System Admin", "admin@campus.edu", "01700000000"));
        loadFromFile();
    }

    public boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public boolean isStrongPassword(String pass) {
        if (pass.length() < 6) return false;
        boolean hasUpper = false, hasLower = false, hasNumber = false, hasSpecial = false;
        for (char c : pass.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else hasSpecial = true;
        }
        return hasUpper && hasLower && hasNumber && hasSpecial;
    }

    public void saveToFile() {
        try {
            PrintWriter userWriter = new PrintWriter(new FileWriter("users.txt"));
            for (User u : users) {
                if (u instanceof Student) {
                    Student s = (Student) u;
                    userWriter.println(s.getUsername() + "," + s.getPassword() + "," + s.getFullName() + "," + s.getEmail() + "," + s.getPhone() + "," + s.getStudentId());
                }
            }
            userWriter.close();

            PrintWriter itemWriter = new PrintWriter(new FileWriter("items.txt"));
            for (Item i : items) {
                String type = (i instanceof LostItem) ? "LOST" : "FOUND";
                String custody = (i instanceof FoundItem) ? ((FoundItem) i).getCustody() : "N/A";
                itemWriter.println(type + "," + i.getId() + "," + i.getName() + "," + i.getCategory() + "," + i.getLocation() + "," + i.getDate() + "," + i.getDescription() + "," + i.getReportedBy() + "," + i.getStatus() + "," + custody);
            }
            itemWriter.close();

            PrintWriter claimWriter = new PrintWriter(new FileWriter("claims.txt"));
            for (Claim c : claims) {
                claimWriter.println(c.getClaimId() + "," + c.getItemId() + "," + c.getClaimantUsername() + "," + c.getProofDetails() + "," + c.getStatus());
            }
            claimWriter.close();
        } catch (Exception e) {
            System.out.println("Save Error: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        try {
            File uFile = new File("users.txt");
            if (uFile.exists()) {
                Scanner sc = new Scanner(uFile);
                while (sc.hasNextLine()) {
                    String[] p = sc.nextLine().split(",");
                    if (p.length >= 6) {
                        users.add(new Student(p[0], p[1], p[2], p[3], p[4], p[5]));
                    }
                }
                sc.close();
            }

            File iFile = new File("items.txt");
            if (iFile.exists()) {
                Scanner sc = new Scanner(iFile);
                while (sc.hasNextLine()) {
                    String[] p = sc.nextLine().split(",");
                    if (p.length >= 9) {
                        if (p[0].equals("LOST")) {
                            Item item = new LostItem(Integer.parseInt(p[1]), p[2], p[3], p[4], p[5], p[6], p[7]);
                            item.setStatus(p[8]);
                            items.add(item);
                        } else {
                            String custody = (p.length >= 10) ? p[9] : "With Finder";
                            Item item = new FoundItem(Integer.parseInt(p[1]), p[2], p[3], p[4], p[5], p[6], p[7], custody);
                            item.setStatus(p[8]);
                            items.add(item);
                        }
                    }
                }
                sc.close();
            }

            File cFile = new File("claims.txt");
            if (cFile.exists()) {
                Scanner sc = new Scanner(cFile);
                while (sc.hasNextLine()) {
                    String[] p = sc.nextLine().split(",");
                    if (p.length >= 5) {
                        Claim c = new Claim(Integer.parseInt(p[0]), Integer.parseInt(p[1]), p[2], p[3]);
                        c.setStatus(p[4]);
                        claims.add(c);
                    }
                }
                sc.close();
            }
        } catch (Exception e) {
            System.out.println("Load Error.");
        }
    }
    public void  registerStudent(Scanner sc) {
        System.out.println("\n--- Student Registration ---");
        System.out.print("Username: ");
        String u = sc.nextLine();

        System.out.print("Email (must contain @ and .): ");
        String email = sc.nextLine();
        if (!isValidEmail(email)) {
            System.out.println("Invalid Email Format! Must contain '@' and '.'");
            return;
        }

        System.out.print("Password (Upper, Lower, Number, Symbol): ");
        String p = sc.nextLine();
        if (!isStrongPassword(p)) {
            System.out.println("Weak Password! Must contain uppercase, lowercase, number, and special character.");
            return;
        }

        System.out.print("Full Name: ");
        String name = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Student ID: ");
        String sId = sc.nextLine();

        users.add(new Student(u, p, name, email, phone, sId));
        saveToFile();
        System.out.println("Registration Successful!");
    }

    public boolean login(Scanner sc) {
        System.out.println("\n--- Login ---");
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        for (User user : users) {
            if (user.getUsername().equals(u) && user.getPassword().equals(p)) {
                currentUser = user;
                System.out.println("Welcome, " + user.getFullName() + "!");
                return true;
            }
        }
        System.out.println("Invalid credentials!");
        return false;
    }

    public void forgotPassword(Scanner sc) {
        System.out.println("\n--- Password Recovery (2-Step OTP Verification) ---");
        System.out.print("Enter Username: ");
        String uname = sc.nextLine();
        System.out.print("Enter Registered Email: ");
        String email = sc.nextLine();

        for (User u : users) {
            if (u.getUsername().equals(uname) && u.getEmail().equals(email)) {
                
                int generatedOtp = (int)(Math.random() * 9000) + 1000;
                System.out.println("\n[OTP SENT TO " + email + "] Your 4-Digit Verification Code is: " + generatedOtp);

                
                System.out.print("Enter the 4-Digit OTP: ");
                int enteredOtp = Integer.parseInt(sc.nextLine());

                if (enteredOtp == generatedOtp) {
                    System.out.print("OTP Verified! Enter New Password: ");
                    String newPass = sc.nextLine();
                    u.setPassword(newPass);
                    saveToFile();
                    System.out.println("Password reset successfully!");
                } else {
                    System.out.println("Invalid OTP! Password reset cancelled.");
                }
                return;
            }
        }
        System.out.println("User not found or Email did not match!");
    }
    public void logout() {
        currentUser = null;
        System.out.println("Logged out successfully.");
    }

    public User getCurrentUser() {
        return currentUser;
    }

   public void reportItem(Scanner sc, boolean isLost) {
        System.out.println(isLost ? "\n--- Report Lost Item ---" : "\n--- Report Found Item ---");
        System.out.print("Item Name: ");
        String name = sc.nextLine();
        System.out.print("Category (Electronics/ID/Wallet/Keys/Other): ");
        String cat = sc.nextLine();
        System.out.print("Location: ");
        String loc = sc.nextLine();
        System.out.print("Date (DD-MM-YYYY): ");
        String date = sc.nextLine();
        System.out.print("Description (Secret details for verification): ");
        String desc = sc.nextLine();

        int id = items.size() + 1;
        if (isLost) {
            items.add(new LostItem(id, name, cat, loc, date, desc, currentUser.getUsername()));
        } else {
            System.out.print("Will you submit to Admin Office? (1. Yes / 2. No - Keep With Finder): ");
            String cChoice = sc.nextLine();
            String custody = cChoice.equals("1") ? "Pending Office Handover" : "With Finder";
            items.add(new FoundItem(id, name, cat, loc, date, desc, currentUser.getUsername(), custody));
        }
        saveToFile();
        System.out.println("Item reported and saved successfully! Item ID: " + id);
    }
   public void viewAllItems() {
        System.out.println("\n--- All Lost & Found Items ---");
        if (items.isEmpty()) {
            System.out.println("No items reported yet.");
            return;
        }

        for (Item i : items) {
            
            String custodyInfo = "";
            if (i instanceof FoundItem) {
                FoundItem f = (FoundItem) i;
                custodyInfo = " | Custody: " + f.getCustody();
            }

            
            String secretDesc = "";
            if (currentUser instanceof Admin) {
                secretDesc = i.getDescription();
            } else {
                secretDesc = "[HIDDEN - Admin Only]";
            }

            System.out.println("ID: " + i.getId() 
                + " | Name: " + i.getName() 
                + " | Category: " + i.getCategory() 
                + " | Location: " + i.getLocation() 
                + " | Status: " + i.getStatus() 
                + custodyInfo 
                + " | Details: " + secretDesc);
        }
    }

    public void smartMatch() {
        System.out.println("\n--- Smart Match Results ---");
        boolean matchFound = false;
        for (Item lost : items) {
            if (lost instanceof LostItem && lost.getStatus().equals("LOST")) {
                for (Item found : items) {
                    if (found instanceof FoundItem && found.getStatus().equals("FOUND")) {
                        if (lost.getCategory().equalsIgnoreCase(found.getCategory()) && 
                            lost.getName().equalsIgnoreCase(found.getName())) {
                            System.out.println("Match Found! Lost Item ID: " + lost.getId() + " matches Found Item ID: " + found.getId());
                            matchFound = true;
                        }
                    }
                }
            }
        }
        if (!matchFound) {
            System.out.println("No matching items found.");
        }
    }

    public void claimItem(Scanner sc) {
        System.out.println("\n--- Claim Found Item ---");
        System.out.print("Enter Found Item ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Ownership Proof: ");
        String proof = sc.nextLine();

        claims.add(new Claim(claims.size() + 1, id, currentUser.getUsername(), proof));
        saveToFile();
        System.out.println("Claim submitted for verification.");
    }

  
    public void verifyClaims(Scanner sc) {
        System.out.println("\n--- Admin Claim Verification & Return ---");
        if (claims.isEmpty()) {
            System.out.println("No pending claims.");
            return;
        }

        boolean foundPending = false;
        for (Claim c : claims) {
            if (c.getStatus().equals("PENDING")) {
                foundPending = true;
                System.out.println("Claim ID: " + c.getClaimId() + " | Item ID: " + c.getItemId() + " | User: " + c.getClaimantUsername() + " | Proof: " + c.getProofDetails());
                System.out.print("Action? (1. Approve & Mark Returned / 2. Reject / 0. Back): ");
                int ans = Integer.parseInt(sc.nextLine());

                if (ans == 1) {
                    c.approve();
                    for (Item i : items) {
                        if (i.getId() == c.getItemId()) {
                            i.setStatus("RETURNED");
                            if (i instanceof FoundItem) {
                                FoundItem f = (FoundItem) i;
                                f.setCustody("Returned to Owner");
                            }
                        }
                    }
                    saveToFile();

                    
                    Notification note = new Notification(c.getClaimantUsername(), "Your claim for Item ID " + c.getItemId() + " is APPROVED and marked RETURNED!");
                    note.sendNotification();

                } else if (ans == 2) {
                    c.setStatus("REJECTED");
                    saveToFile();
                    System.out.println("Claim Rejected!");
                }
            }
        }

        if (!foundPending) {
            System.out.println("No pending claims to verify.");
        }
    }
    
    public void showSummaryDashboard() {
        int lostCount = 0;
        int foundCount = 0;
        int returnedCount = 0;

        for (Item i : items) {
            if (i.getStatus().equals("LOST")) {
                lostCount++;
            } else if (i.getStatus().equals("FOUND")) {
                foundCount++;
            } else if (i.getStatus().equals("RETURNED")) {
                returnedCount++;
            }
        }

        System.out.println("\n--- Campus Lost & Found Summary Dashboard ---");
        System.out.println("Total Registered Users : " + users.size());
        System.out.println("Total Items Reported   : " + items.size());
        System.out.println("Currently Lost Items   : " + lostCount);
        System.out.println("Currently Found Items  : " + foundCount);
        System.out.println("Successfully Returned  : " + returnedCount);
    }
    public boolean isLoggedIn() {
        return currentUser != null;
    }
}