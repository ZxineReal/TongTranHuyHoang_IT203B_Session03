package baitap.bai5;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class Bai5 {
    static void main(String[] args) {
        record User(String name, String email, String Status){}

        User u1 = new User("alexander", "alex@gmail.com", "ACTIVE");
        User u2 = new User("bob", "bob@gmail.com", "INACTIVE");
        User u3 = new User("charlotte", "charlotte@gmail.com", "ACTIVE");
        User u4 = new User("Benjamin", "ben@gmail.com", "ACTIVE");
        User u5 = new User("anna", "anna@gmail.com", "ACTIVE");

        List<User> users = new ArrayList<>();
        users.add(u1);
        users.add(u2);
        users.add(u3);
        users.add(u4);
        users.add(u5);

        users.stream().sorted(Comparator.comparingInt((User u) -> u.name().length()).reversed()).limit(3).map(User::name).forEach(System.out::println);
    }
}