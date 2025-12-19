package com.plat.blog.repository;

import com.plat.blog.model.BlogPost;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PostRepository extends MongoRepository<BlogPost, String> {
    List<BlogPost> findByCategory(String category);
}
