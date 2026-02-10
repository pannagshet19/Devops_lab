package DSCE.PGRM2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {
    
    // Instance of the class under test
    app app = new app();

    @Test
    public void testValidLogin() {
        Assert.assertEquals(
            app.validate("admin", "admin123"),
            "Login Successful"
        );
    }

    @Test
    public void testWrongPassword() {
        Assert.assertEquals(
            app.validate("admin", "wrongpass"),
            "Login Failed"
        );
    }

    @Test
    public void testWrongUsername() {
        Assert.assertEquals(
            app.validate("wronguser", "admin123"),
            "Login Failed"
        );
    }
}