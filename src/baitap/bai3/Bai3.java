package baitap.bai3;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Bai3 {
    static void main() {
        record User(String name, String email, String Status){}

        User u1 = new User("alice", "alice@gmail.com", "ACTIVE");
        User u2 = new User("bob", "bob@gmail.com", "INACTIVE");
        User u3 = new User("charlie", "charlie@gmail.com", "ACTIVE");

        List<User> users = new ArrayList<>();
        users.add(u1);
        users.add(u2);
        users.add(u3);

        Optional<User>findUserByName = users.stream().filter(u -> u.name.equals("alice")).findFirst();
        if (findUserByName.isPresent()) {
            System.out.println("Welcome " + findUserByName.get().name());
        } else {
            System.out.println("Guest login");
        }
    }
}
