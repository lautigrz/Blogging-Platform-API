package com.bloggin.repository;

import com.bloggin.models.BlogEntity;
import com.bloggin.models.CategoryEntity;
import com.bloggin.models.ECategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlogRepository extends JpaRepository<BlogEntity, Long> {

    @Query("SELECT b FROM BlogEntity b JOIN b.categories c WHERE c.category = :category")
    List<BlogEntity> findByCategory(@Param("category") ECategory category);

}
