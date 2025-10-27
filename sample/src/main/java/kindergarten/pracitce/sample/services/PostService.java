package kindergarten.pracitce.sample.services;

import kindergarten.pracitce.sample.controllers.Post;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {

    List<Post> posts = new ArrayList<>();

    public PostService() {
        posts.add(new Post(1, "Global News", "New Java Framework appears"));
        posts.add(new Post(2, "Tech Blog", "Microservices Best Practices"));
        posts.add(new Post(3, "Health Care", "Don't sit in Gaming Chair"));
    }

    public List<Post> getPosts() {
        return posts;
    }
}
