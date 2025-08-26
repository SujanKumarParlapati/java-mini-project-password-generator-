import java.security.SecureRandom;

public class PasswordGenerator {
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@";
    private static final SecureRandom random = new SecureRandom();
    
    public static String generatePassword(int length) {
        return random.ints(length, 0, CHARACTERS.length())
                .mapToObj(CHARACTERS::charAt)
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                .toString();
    }
    
    public static void main(String[] args) {
        System.out.println("Random Password (10 chars): " + generatePassword(10));
        System.out.println("Random Password (11 chars): " + generatePassword(11));
        System.out.println("Random Password (15 chars): " + generatePassword(15));
    }
}
