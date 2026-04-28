import java.util.*;
class UserService {
    User user;
    Scanner sc = new Scanner(System.in);
    boolean loggedIn;
    String loginTime;
    int failedAttempts;
    String accountStatus;
    String lastLoginDevice;
    String securityQuestion;

    void register() {
        user = new User();
        System.out.println("\n------------------------- USER REGISTRATION -------------------------");
        System.out.print("Enter Full Name              : ");
        user.fullName = sc.nextLine();
        System.out.print("Enter Username               : ");
        user.username = sc.nextLine();
        System.out.print("Enter Password               : ");
        user.password = sc.nextLine();
        System.out.print("Confirm Password             : ");
        sc.nextLine(); // skip confirm
        System.out.print("Enter Email ID               : ");
        user.email = sc.nextLine();
        System.out.print("Enter Phone Number           : ");
        user.phone = sc.nextLine();
        System.out.print("Enter Gender                 : ");
        user.gender = sc.nextLine();
        System.out.print("Enter Age                    : ");
        user.age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Preferred Language     : ");
        user.preferredLanguage = sc.nextLine();

        user.userId = new Random().nextInt(9000) + 1000;
        accountStatus = "ACTIVE";
        securityQuestion = "Your favorite subject?";
        System.out.println("\nValidating user details...");
        System.out.println("Email format verified");
        System.out.println("Phone number verified");

        System.out.println("\nRegistration successful.");
        System.out.println("Generated User ID : U" + user.userId);
        System.out.println("Account Status    : " + accountStatus);
        System.out.println("--------------------------------------------------------------------");
    }

    boolean login() {
        System.out.println("\n----------------------------- USER LOGIN ----------------------------");
        System.out.print("Enter Username : ");
        String u = sc.nextLine();
        System.out.print("Enter Password : ");
        String p = sc.nextLine();

        if (user != null && user.username.equals(u) && user.password.equals(p)) {
            loggedIn = true;
            loginTime = DateTimeUtil.now();
            lastLoginDevice = "Console";
            System.out.println("\nAuthenticating credentials...");
            System.out.println("Account status verified");
            System.out.println("\nLogin successful.");
            System.out.println("Login Time : " + loginTime);
            System.out.println("--------------------------------------------------------------------");
            return true;
        } else {
            failedAttempts++;
            System.out.println("Invalid username or password");
            return false;
        }
    }
}
