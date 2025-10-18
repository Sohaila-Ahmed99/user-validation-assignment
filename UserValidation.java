import java.util.regex.*;

public class UserValidation {

    public static boolean validateEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(regex);
    }

    public static boolean validateUsername(String username) {
        if (username == null || username.isEmpty()) return false;
        String regex = "^[A-Za-z0-9_]{3,20}$";
        return username.matches(regex);
    }

    public static boolean validatePhoneNumber(String phone) {
        if (phone == null || phone.isEmpty()) return false;
        String regex = "^(?:010|011|012|015)\\d{8}$|^(?:20)(?:10|11|12|15)\\d{8}$";
        return phone.matches(regex);
    }

    public static boolean validateNationalId(String nationalId) {
        if (nationalId == null || nationalId.isEmpty()) return false;
        if (!nationalId.matches("\\d{14}")) return false;

        int century = Character.getNumericValue(nationalId.charAt(0));
        if (century != 2 && century != 3) return false;

        int month = Integer.parseInt(nationalId.substring(3, 5));
        if (month < 1 || month > 12) return false;

        int day = Integer.parseInt(nationalId.substring(5, 7));
        if (day < 1 || day > 31) return false;

        int governorate = Integer.parseInt(nationalId.substring(7, 9));
        if (governorate < 1 || governorate > 88) return false;

        return true;
    }
}
