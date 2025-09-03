package com.bloggin.controller;
import com.bloggin.controller.dto.BlogDTO;
import com.bloggin.service.BlogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class BlogController {

    @Autowired
    private BlogService blogService;

    @PostMapping("/createBlog")
    public ResponseEntity<?> createBlog(@Valid @RequestBody BlogDTO blogDTO) {

        return ResponseEntity.ok(blogService.createBlog(blogDTO));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBlog(@PathVariable Long id, @Valid @RequestBody BlogDTO blogDTO) {

        return ResponseEntity.ok(blogService.update(id,blogDTO));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBlog(@PathVariable Long id) {

        blogService.deleteBlog(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                Map.of(
                        "status", HttpStatus.NO_CONTENT.value(),
                        "message", "Blog deleted successfully"
                )
        );
    }

    @GetMapping("/getBlog/{id}")
    public ResponseEntity<?> getBlogSingle(@PathVariable Long id) {
        return ResponseEntity.ok(blogService.getBlogSingle(id));
    }

    @GetMapping("/getBlogsAll")
    public ResponseEntity<?> getBlogsAll() {
        return ResponseEntity.ok(blogService.getBlogsAll());
    }

    @GetMapping("/getBlogsByCategory/{category}")
    public ResponseEntity<?> getBlogsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(blogService.blogFilterByCategory(category));
    }

}
