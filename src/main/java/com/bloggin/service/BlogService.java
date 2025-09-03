package com.bloggin.service;

import com.bloggin.controller.dto.BlogDTO;
import com.bloggin.exceptions.BlogNotFound;
import com.bloggin.models.BlogEntity;
import com.bloggin.models.CategoryEntity;
import com.bloggin.models.ECategory;
import com.bloggin.repository.BlogRepository;
import com.bloggin.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public BlogEntity createBlog(BlogDTO blogDTO) {

        BlogEntity blog = BlogEntity.builder()
                .title(blogDTO.getTitle())
                .content(blogDTO.getContent())
                .tags(blogDTO.getTags())
                .createdAt(LocalDateTime.now())
                .categories(categoryEntities(blogDTO.getCategories()))
                .build();

        return blogRepository.save(blog);
    }

    public BlogEntity update(Long id,BlogDTO blogDTO) {

        BlogEntity existingBlog = blogRepository.findById(id).orElseThrow(() -> new BlogNotFound("Blog not found"));

        existingBlog.setTitle(blogDTO.getTitle());
        existingBlog.setContent(blogDTO.getContent());


        existingBlog.setCategories(categoryEntities(blogDTO.getCategories()));
        existingBlog.setUpdatedAt(LocalDateTime.now());
        existingBlog.getTags().clear();
        existingBlog.setTags(blogDTO.getTags());

        return blogRepository.save(existingBlog);
    }

    public void deleteBlog(Long id) {
        if (!blogRepository.existsById(id)) {
            throw new BlogNotFound("Blog not found");
        }
        blogRepository.deleteById(id);
    }

    public BlogEntity getBlogSingle(Long id) {
        return blogRepository.findById(id).orElseThrow(() -> new BlogNotFound("Blog not found"));
    }

    public List<BlogEntity> getBlogsAll() {
        return blogRepository.findAll();
    }

    public List<BlogEntity> blogFilterByCategory(String category) {
        return blogRepository.findByCategory(Enum.valueOf(ECategory.class, category.toUpperCase()));
    }

    private Set<CategoryEntity> categoryEntities(Set<String> categories) {
        return categories.stream()
                .map(cat -> {
                    ECategory enumCat;
                    try {
                        enumCat = ECategory.valueOf(cat.toUpperCase());
                    } catch (IllegalArgumentException e) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                "Invalid category: " + cat);
                    }

                    return categoryRepository.findByCategory(enumCat)
                            .orElseGet(() -> categoryRepository.save(
                                    CategoryEntity.builder()
                                            .category(enumCat)
                                            .build()));
                })
                .collect(Collectors.toSet());
    }

}
