package se.iths.sofia.blogapp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import se.iths.sofia.blogapp.model.BlogPost;
import se.iths.sofia.blogapp.service.BlogPostService;

@Controller
@RequestMapping("/blog")
@RequiredArgsConstructor
public class BlogPostController {

    private final BlogPostService blogPostService;

    @GetMapping
    public String showAllBlogPosts(@RequestParam(required = false) String author, Model model) {
        // Kolla om användaren söker - filtrerar
        if (author != null && !author.isBlank()) {
            model.addAttribute("posts", blogPostService.findByAuthor(author));
        } else {
            model.addAttribute("posts", blogPostService.findAllBlogPosts());
        }
        model.addAttribute("newPost", new BlogPost());
        return "blogpost";
    }

    @GetMapping("/{id}")
    public String showBlogPost(@PathVariable Long id, Model model) {
        model.addAttribute("post", blogPostService.findBlogPostById(id));
        return "blogpost-detail";
    }


    @PostMapping
    public String addBlogPost(@ModelAttribute("newPost")
                              @Valid BlogPost blogPost,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("posts", blogPostService.findAllBlogPosts());
            model.addAttribute("newPost", blogPost);
            model.addAttribute("hasErrors", true);
            return "blogpost";
        }
        blogPostService.createBlogPost(blogPost);
        return "redirect:/blog";

    }


}
