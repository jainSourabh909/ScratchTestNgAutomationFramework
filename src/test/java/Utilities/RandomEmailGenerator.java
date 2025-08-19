package Utilities;
import java.util.Random;

import java.util.Random;

public class RandomEmailGenerator {

    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyz0123456789";
    private static final String[] DOMAINS = {
        "gmail.com", "yahoo.com", "outlook.com", "example.com", "protonmail.com"
    };

    // Generate a random string of given length
    public static String generateRandomString(int length) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }

        return sb.toString();
    }

    // Generate a random email with a fixed starting string
    public static String generateEmail(String fixedStart, int randomPartLength) {
        Random random = new Random();
        String randomPart = generateRandomString(randomPartLength);
        String domain = DOMAINS[random.nextInt(DOMAINS.length)];
        return fixedStart + randomPart + "@" + domain;
    }

    public static void main(String[] args) {
        String fixedPrefix = "sourabh"; // email must start with this
        String email = generateEmail(fixedPrefix, 3); // 5 random characters after prefix
        System.out.println("Generated Email: " + email);

    }
}
