package com.plat.blog.controller;

import com.plat.blog.model.BlogPost;
import com.plat.blog.repository.PostRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostRepository repository;

    public PostController(PostRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<BlogPost> getAllPosts(
        @RequestParam(required = false) String category
    ) {
        if (category != null) {
            return repository.findByCategory(category);
        }

        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlogPost> getPost(@PathVariable String id) {
        return repository
            .findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public BlogPost createPost(@RequestBody BlogPost newPost) {
        return repository.save(newPost);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BlogPost> updatePost(
        @PathVariable String id,
        @RequestBody BlogPost postDetails
    ) {
        return repository
            .findById(id)
            .map(existingPost -> {
                existingPost.setTitle(postDetails.getTitle());
                existingPost.setContent(postDetails.getContent());
                existingPost.setCategory(postDetails.getCategory());
                existingPost.setTags(postDetails.getTags());
                return ResponseEntity.ok(repository.save(existingPost));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
