package baitap.bai1;

import java.util.ArrayList;
import java.util.List;

public class Bai1 {
    static void main() {
        record User(String name, String email, String Status){};

        User u1 = new User("alice", "alice@gmail.com", "ACTIVE");
        User u2 = new User("bob", "bob@gmail.com", "INACTIVE");
        User u3 = new User("charlie", "charlie@gmail.com", "ACTIVE");

        List<User> users = new ArrayList<>();
        users.add(u1);
        users.add(u2);
        users.add(u3);

        users.forEach(System.out::println);
    }
}
