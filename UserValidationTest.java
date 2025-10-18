import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UserValidationTest {

    @Test void testValidEmail() {
        assertTrue(UserValidation.validateEmail("user@example.com"));
    }

    @Test void testMissingAtSymbol() {
        assertFalse(UserValidation.validateEmail("userexample.com"));
    }

    @Test void testMissingDomain() {
        assertFalse(UserValidation.validateEmail("user@"));
    }

    @Test void testInvalidTLD() {
        assertFalse(UserValidation.validateEmail("user@mail.c"));
    }

    @Test void testSubdomainEmail() {
        assertTrue(UserValidation.validateEmail("user@mail.company.com"));
    }

    @Test void testEmailWithSpecialChars() {
        assertTrue(UserValidation.validateEmail("ramy.gomaa_21@mail.co"));
    }

    @Test void testUppercaseEmail() {
        assertTrue(UserValidation.validateEmail("USER@MAIL.COM"));
    }

    @Test void testEmailWithSpace() {
        assertFalse(UserValidation.validateEmail("user name@mail.com"));
    }

    @Test void testEmptyEmail() {
        assertFalse(UserValidation.validateEmail(""));
    }

    @Test void testNullEmail() {
        assertFalse(UserValidation.validateEmail(null));
    }


    @Test void testValidUsername() {
        assertTrue(UserValidation.validateUsername("ramy_gomaa"));
    }

    @Test void testUsernameTooShort() {
        assertFalse(UserValidation.validateUsername("ab"));
    }

    @Test void testUsernameTooLong() {
        assertFalse(UserValidation.validateUsername("ramygomaaisaverylongusername"));
    }

    @Test void testUsernameWithSpaces() {
        assertFalse(UserValidation.validateUsername("ramy gomaa"));
    }

    @Test void testUsernameWithSymbols() {
        assertFalse(UserValidation.validateUsername("ramy@123"));
    }

    @Test void testUsernameWithDigits() {
        assertTrue(UserValidation.validateUsername("ramy123"));
    }

    @Test void testEmptyUsername() {
        assertFalse(UserValidation.validateUsername(""));
    }

    @Test void testNullUsername() {
        assertFalse(UserValidation.validateUsername(null));
    }


    @Test void testValidVodafone() {
        assertTrue(UserValidation.validatePhoneNumber("01012345678"));
    }

    @Test void testValidOrange() {
        assertTrue(UserValidation.validatePhoneNumber("01234567890"));
    }

    @Test void testValidEtisalat() {
        assertTrue(UserValidation.validatePhoneNumber("01198765432"));
    }

    @Test void testValidWE() {
        assertTrue(UserValidation.validatePhoneNumber("01555555555"));
    }

    @Test void testValidVodafoneWithCountryCode() {
        assertTrue(UserValidation.validatePhoneNumber("201012345678"));
    }

    @Test void testValidOrangeWithCountryCode() {
        assertTrue(UserValidation.validatePhoneNumber("201234567890"));
    }

    @Test void testInvalidPrefix() {
        assertFalse(UserValidation.validatePhoneNumber("01812345678"));
    }

    @Test void testTooShortPhone() {
        assertFalse(UserValidation.validatePhoneNumber("0101234567"));
    }

    @Test void testTooLongPhone() {
        assertFalse(UserValidation.validatePhoneNumber("010123456789"));
    }

    @Test void testPhoneWithChars() {
        assertFalse(UserValidation.validatePhoneNumber("01012abc678"));
    }

    @Test void testEmptyPhone() {
        assertFalse(UserValidation.validatePhoneNumber(""));
    }

    @Test void testNullPhone() {
        assertFalse(UserValidation.validatePhoneNumber(null));
    }


    @Test void testValidNationalId() {
        assertTrue(UserValidation.validateNationalId("29812251234567"));
    }

    @Test void testTooShortNationalId() {
        assertFalse(UserValidation.validateNationalId("2981225123456"));
    }

    @Test void testTooLongNationalId() {
        assertFalse(UserValidation.validateNationalId("298122512345678"));
    }

    @Test void testNationalIdWithLetters() {
        assertFalse(UserValidation.validateNationalId("2981225AB34567"));
    }

    @Test void testInvalidCenturyCode() {
        assertFalse(UserValidation.validateNationalId("19812251234567"));
    }

    @Test void testInvalidMonth() {
        assertFalse(UserValidation.validateNationalId("29813251234567"));
    }

    @Test void testInvalidDay() {
        assertFalse(UserValidation.validateNationalId("29812323234567"));
    }

    @Test void testInvalidGovernorate() {
        assertFalse(UserValidation.validateNationalId("29812380034567"));
    }

    @Test void testEmptyNationalId() {
        assertFalse(UserValidation.validateNationalId(""));
    }

    @Test void testNullNationalId() {
        assertFalse(UserValidation.validateNationalId(null));
    }
}
