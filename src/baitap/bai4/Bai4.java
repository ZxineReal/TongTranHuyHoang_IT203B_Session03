package baitap.bai4;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Bai4 {
    static void main(String[] args) {
        record User(String name, String email, String Status){}

        User u1 = new User("alice", "alice@gmail.com", "ACTIVE");
        User u2 = new User("bob", "bob@gmail.com", "INACTIVE");
        User u3 = new User("charlie", "charlie@gmail.com", "ACTIVE");
        User u4 = new User("alice", "alice@yahoo.com", "ACTIVE");

        List<User> users = new ArrayList<>();
        users.add(u1);
        users.add(u2);
        users.add(u3);
        users.add(u4);

        List<User> uniqueUsers = users.stream().collect(Collectors.toMap(User::name, u -> u, (us1, us2) -> us1)).values().stream().toList();

        uniqueUsers.forEach(System.out::println);
    }
}