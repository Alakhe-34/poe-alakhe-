import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Login auth = new Login();

        System.out.println("=== Registration (Console) ===");

        // Username
        System.out.print("Enter username (must include '_' and be <= 5 chars): ");
        String u = in.nextLine();
        System.out.println(auth.checkUserName(u) ? Login.MSG_USERNAME_OK : Login.MSG_USERNAME_BAD);
        if (!auth.checkUserName(u)) return;

        // Password
        System.out.print("Enter password (>=8, uppercase, number, special): ");
        String p = in.nextLine();
        System.out.println(auth.checkPasswordComplexity(p) ? Login.MSG_PASSWORD_OK : Login.MSG_PASSWORD_BAD);
        if (!auth.checkPasswordComplexity(p)) return;

        // Cell number
        System.out.print("Enter South African phone (+27 followed by 9–10 digits): ");
        String c = in.nextLine();
        System.out.println(auth.checkCellPhoneNumber(c) ? Login.MSG_CELL_OK : Login.MSG_CELL_BAD);
        if (!auth.checkCellPhoneNumber(c)) return;

        // Register
        System.out.println(auth.registerUser(u, p, c));

        // Login
        System.out.println("\n=== Login ===");
        System.out.print("Username: ");
        String lu = in.nextLine();
        System.out.print("Password: ");
        String lp = in.nextLine();
        auth.loginUser(lu, lp);
        System.out.println(auth.returnLoginStatus());
    }
}
