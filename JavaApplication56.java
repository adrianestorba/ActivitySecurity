package javaapplication56;
import java.util.Scanner;

public class JavaApplication56 {

    static class User {
        private final String username;
        private final String role;

        public User(String username, String role) {
            this.username = username;
            this.role = role.toLowerCase();
        }

        public String getUsername() { return username; }
        public String getRole() { return role; }
    }

    static class PermissionManager {
        private User user;

        public PermissionManager(User user) { this.user = user; }

        public void showPermissions() {
            switch (user.getRole()) {
                case "student":
                    System.out.println("Permissions: VIEW ONLY");
                    break;
                case "teacher":
                    System.out.println("Permissions: VIEW + EDIT");
                    break;
                case "admin":
                    System.out.println("Permissions: FULL ACCESS");
                    break;
                default:
                    System.out.println("Unknown role! No permissions assigned.");
            }
        }
    }

    static class SecurityManager {
        private User user;
        private int failedAttempts = 0;

        public SecurityManager(User user) {
            this.user = user;
        }

        // Return password based on role
        private String getPassword() {
            switch (user.getRole()) {
                case "student": return "student123";
                case "teacher": return "teacher124";
                case "admin":   return "admin125";
                default: return "";
            }
        }

        // Return 2FA code based on role
        private String get2FACode() {
            switch (user.getRole()) {
                case "student": return "1111";
                case "teacher": return "2222";
                case "admin":   return "3333";
                default: return "";
            }
        }

        public boolean passwordCheck(Scanner sc) {
            System.out.print("Enter password: ");
            String input = sc.nextLine();
            if (input.equals(getPassword())) return true;
            failedAttempts++;
            System.out.println("Incorrect password!");
            return false;
        }

        public boolean twoFactorCheck(Scanner sc) {
            System.out.print("Enter 2FA code: ");
            String input = sc.nextLine();
            if (input.equals(get2FACode())) return true;
            failedAttempts++;
            System.out.println("Incorrect 2FA code!");
            return false;
        }

        public boolean intrusionDetected() {
            if (failedAttempts >= 3) {
                System.out.println("Intrusion detected! Access blocked.");
                return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] roles = {"student", "teacher", "admin"};

        for (String role : roles) {
            System.out.println("\n=== Logging in as " + role + " ===");
            User user = new User(role + "_user", role);
            SecurityManager security = new SecurityManager(user);

            boolean loggedIn = false;

            while (!loggedIn) {
                if (security.intrusionDetected()) break;

                if (security.passwordCheck(sc) && security.twoFactorCheck(sc)) {
                    loggedIn = true;
                    System.out.println("Login successful!");
                    PermissionManager pm = new PermissionManager(user);
                    pm.showPermissions();
                } else {
                    System.out.println("Login failed. Try again.\n");
                }
            }
        }

        sc.close();
        System.out.println("\n=== End of simulation ===");
    }
}
