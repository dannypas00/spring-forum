package com.dannypas00.springforum.controllers;

import com.dannypas00.springforum.entities.Post;
import com.dannypas00.springforum.services.PostService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    public record PostCreateRequest(@NotBlank String title, @NotBlank String content) {
    }

    public record PostUpdateRequest(String title, String content) {
    }

    @GetMapping("/")
    public List<Post> getAllPosts() {
        return this.postService.findAll();
    }

    @PostMapping("/")
    public Post create(@Valid @RequestBody PostCreateRequest request) {
        Post post = new Post();
        post.setTitle(request.title);
        post.setContent(request.content);
        return this.postService.create(post);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPostById(@PathVariable Long id) {
        Optional<Post> post = this.postService.findById(id);

        if (post.isPresent()) {
            return ResponseEntity.ok(post.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody PostUpdateRequest request) {
        Optional<Post> post = this.postService.findById(id);

        if (post.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Post model = post.get();

        if (!request.title.isEmpty()) {
            model.setTitle(request.title);
        }
        if (!request.content.isEmpty()) {
            model.setContent(request.content);
        }

        return new ResponseEntity<Post>(this.postService.update(model), HttpStatusCode.valueOf(200));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        this.postService.delete(id);

        return ResponseEntity.ok().build();
    }
}
