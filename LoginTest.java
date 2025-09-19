import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {

    @Test
    public void usernameRules() {
        Login L = new Login();
        assertTrue(L.checkUserName("kyl_1"));        // valid
        assertFalse(L.checkUserName("kyle!!!!!!"));  // invalid
    }

    @Test
    public void passwordRules() {
        Login L = new Login();
        assertTrue(L.checkPasswordComplexity("Ch&&sec@ke99!")); // valid
        assertFalse(L.checkPasswordComplexity("password"));     // invalid
    }

    @Test
    public void cellRules() {
        Login L = new Login();
        assertTrue(L.checkCellPhoneNumber("+27838968976")); // valid
        assertFalse(L.checkCellPhoneNumber("08966553"));    // invalid
    }

    @Test
    public void registrationBranches() {
        Login L = new Login();

        // Username error first
        assertEquals(Login.MSG_USERNAME_BAD,
                L.registerUser("wrongname", "Ch&&sec@ke99!", "+27838968976"));

        // Password error next
        assertEquals(Login.MSG_PASSWORD_BAD,
                L.registerUser("kyl_1", "password", "+27838968976"));

        // Cell error next
        assertEquals(Login.MSG_CELL_BAD,
                L.registerUser("kyl_1", "Ch&&sec@ke99!", "08966553"));

        // Success path
        assertEquals(Login.MSG_REGISTER_OK,
                L.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976"));
    }

    @Test
    public void loginFlow() {
        Login L = new Login();
        L.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");

        assertTrue(L.loginUser("kyl_1", "Ch&&sec@ke99!"));
        assertEquals("Welcome kyl, 1 it is great to see you again.", L.returnLoginStatus());

        assertFalse(L.loginUser("kyl_1", "WrongPass"));
        assertEquals(Login.MSG_LOGIN_FAIL, L.returnLoginStatus());
    }
}
