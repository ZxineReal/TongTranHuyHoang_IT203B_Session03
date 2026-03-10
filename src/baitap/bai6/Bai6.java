package baitap.bai6;
import java.util.Arrays;
import java.util.List;

public class Bai6 {
    static void main(String[] args) {
        record Post(String title, List<String> tags) {}

        List<Post> posts = Arrays.asList(
                new Post("Java Post", List.of("java", "backend")),
                new Post("Python Post", List.of("python", "data"))
        );

        List<String> allTags = posts.stream().flatMap(post -> post.tags().stream()).toList();

        System.out.println(allTags);
    }
}