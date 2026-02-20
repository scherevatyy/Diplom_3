package utils;

import models.User;

public class UserGenerator {

    public static String generateEmail() {
        return "test" + System.currentTimeMillis() + "@mail.com";
    }

    public static String generatePassword() {
        return "Test1234";
    }

    public static String generateName() {
        return "TestUser";
    }

    public static User generateUser() {
        return new User(
                generateEmail(),
                generatePassword(),
                generateName()
        );
    }
}