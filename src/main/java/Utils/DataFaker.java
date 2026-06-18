package Utils;

import net.datafaker.Faker;

import java.util.List;

public class DataFaker {

    public static String generateFirstName() {
        return new Faker().name().firstName();
    }

    public static String generateLastName() {
        return new Faker().name().lastName();
    }

    public static String generateUsername() {
        return new Faker().credentials().username();
    }

    public static String generateEmail() {
        return new Faker().internet().emailAddress();
    }

    public static String generatePassword() {
        return new Faker().credentials().password();
    }

    public static String generatePhoneNumber() {
        return "+3706" + new Faker().phoneNumber().subscriberNumber(7);
    }

    public static String generateTitle() {
        return new Faker().lorem().sentence(3);
    }

    public static String generateContent() {
        return new Faker().lorem().paragraph();
    }
}
