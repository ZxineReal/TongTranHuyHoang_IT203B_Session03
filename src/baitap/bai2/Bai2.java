package baitap.bai2;

import java.util.ArrayList;
import java.util.List;

public class Bai2 {
    static void main() {
        record User(String name, String email, String Status){}

        User u1 = new User("alice", "alice@gmail.com", "ACTIVE");
        User u2 = new User("bob", "bob@yahoo.com", "INACTIVE");
        User u3 = new User("charlie", "charlie@gmail.com", "ACTIVE");

        List<User> users = new ArrayList<>();
        users.add(u1);
        users.add(u2);
        users.add(u3);

        users.stream().filter(u -> u.email.endsWith("gmail.com")).forEach(System.out::println);
    }
}
