package test;
import java.util.regex.*;

public class PasswordValidator {
    public static String validatePassword(String password) {     
        String re = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%&*]).{8,}$";
        Pattern pattern = Pattern.compile(re);
        Matcher matcher = pattern.matcher(password);
        if (matcher.matches()) {
            return "Valid Password";
        } else {
            return "Invalid Password";
        }
    }
    public static void main(String[] args) {
        System.out.println(validatePassword("P@ssw0rd")); 
        System.out.println(validatePassword("password123")); 
    }
}
