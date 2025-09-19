import java.util.Objects;
import java.util.regex.Pattern;

public class Login {
    // Stored “registered” details
    private String username;
    private String password;
    private String cell;
    private boolean lastLoginOk;

    // Messages (kept identical to spec)
    public static final String MSG_USERNAME_OK =
            "Username successfully captured.";
    public static final String MSG_USERNAME_BAD =
            "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
    public static final String MSG_PASSWORD_OK =
            "Password successfully captured.";
    public static final String MSG_PASSWORD_BAD =
            "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
    public static final String MSG_CELL_OK =
            "Cell number successfully captured.";
    public static final String MSG_CELL_BAD =
            "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
    public static final String MSG_REGISTER_OK = "Registration successful.";
    public static final String MSG_LOGIN_FAIL =
            "Username or password incorrect, please try again.";

    // Compiled patterns (different implementation from prior version)
    private static final Pattern USERNAME_PATTERN =
            // <= 5 total chars and must contain an underscore somewhere
            Pattern.compile("^(?=.{1,5}$)(?=.*_).+$");

    private static final Pattern PASSWORD_PATTERN =
            // >=8 chars, at least 1 uppercase, 1 digit, 1 special (non-word)
            Pattern.compile("^(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$");

    private static final Pattern ZA_CELL_PATTERN =
            // +27 followed by 9–10 digits
            Pattern.compile("^\\+27\\d{9,10}$");

    // ===== Required methods per brief =====

    public boolean checkUserName(String user) {
        return user != null && USERNAME_PATTERN.matcher(user).matches();
    }

    public boolean checkPasswordComplexity(String pass) {
        return pass != null && PASSWORD_PATTERN.matcher(pass).matches();
    }

    public boolean checkCellPhoneNumber(String number) {
        return number != null && ZA_CELL_PATTERN.matcher(number).matches();
    }

    public String registerUser(String user, String pass, String number) {
        if (!checkUserName(user))  return MSG_USERNAME_BAD;
        if (!checkPasswordComplexity(pass)) return MSG_PASSWORD_BAD;
        if (!checkCellPhoneNumber(number))  return MSG_CELL_BAD;

        this.username = user;
        this.password = pass;
        this.cell     = number;
        return MSG_REGISTER_OK;
    }

    public boolean loginUser(String user, String pass) {
        lastLoginOk = Objects.equals(user, username) && Objects.equals(pass, password);
        return lastLoginOk;
    }

    public String returnLoginStatus() {
        if (!lastLoginOk) return MSG_LOGIN_FAIL;

        // username format guaranteed to contain "_"
        String[] parts = username.split("_", 2);
        String first = parts.length > 0 ? parts[0] : "";
        String last  = parts.length > 1 ? parts[1] : "";
        return "Welcome " + first + ", " + last + " it is great to see you again.";
    }

    // Convenience getters (not necessary for marking, but useful)
    public String getRegisteredUsername() { return username; }
    public String getRegisteredCell()     { return cell; }
}
