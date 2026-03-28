package se.iths.sofia.blogapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.sofia.blogapp.model.BlogPost;

import java.util.List;

public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {
    List<BlogPost> findByAuthorContainingIgnoreCase(String author);

    List<BlogPost> findAllByOrderByCreatedAtDesc();

}
