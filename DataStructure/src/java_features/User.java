package java_features;

import java.util.Locale;

public record User(String name, int age) {

    public User {
        if (age < 10) {
            throw new IllegalArgumentException("Age is less");
        }
        name = name.toLowerCase(Locale.ROOT);
    }

    public User(String name) {
        this(name, 0);
    }

    public void printName(String name) {
        System.out.println(name);
    }
}
