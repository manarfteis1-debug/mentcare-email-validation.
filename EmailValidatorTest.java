import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class EmailValidatorTest {

    EmailValidator emailChecker;

    @BeforeEach
    public void setUp() {
        emailChecker = new EmailValidator();
    }

    @Test
    public void testValidEmail() {

        Assertions.assertTrue(emailChecker.isValidEmail("manar@gmail.com"));
        Assertions.assertTrue(emailChecker.isValidEmail("manar_2004@gmail.com"));
        Assertions.assertTrue(emailChecker.isValidEmail("user@yahoo.com"));

        Assertions.assertFalse(emailChecker.isValidEmail("test@hotmailcom"));
        Assertions.assertFalse(emailChecker.isValidEmail("user@@yahoo.com"));
        Assertions.assertFalse(emailChecker.isValidEmail(""));
        Assertions.assertFalse(emailChecker.isValidEmail(null));
        Assertions.assertFalse(emailChecker.isValidEmail("user@gmail"));
        Assertions.assertFalse(emailChecker.isValidEmail("manar/fteis@gmail.com"));
        Assertions.assertFalse(emailChecker.isValidEmail("user@"));
        Assertions.assertFalse(emailChecker.isValidEmail("usergmail.com"));
        Assertions.assertFalse(emailChecker.isValidEmail("gmail.com@"));
    }

    @AfterEach
    public void tearDown() {
        emailChecker = null;
    }
}
