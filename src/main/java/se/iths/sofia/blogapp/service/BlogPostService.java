package se.iths.sofia.blogapp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import se.iths.sofia.blogapp.model.BlogPost;
import se.iths.sofia.blogapp.repository.BlogPostRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogPostService {

    private final BlogPostRepository blogPostRepository;

    public BlogPost findBlogPostById(Long id) {
        return blogPostRepository.findById(id).orElseThrow();
    }

    public void createBlogPost(BlogPost blogPost) {
        blogPostRepository.save(blogPost);
    }

    public List<BlogPost> findAllBlogPosts() {
        return blogPostRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<BlogPost> findByAuthor(String author) {
        return blogPostRepository.findByAuthorContainingIgnoreCase(author);
    }


}
