package org.example.newsarticle.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.newsarticle.ApiResponse.ApiResponse;
import org.example.newsarticle.Model.NewsArticle;
import org.example.newsarticle.Service.NewsArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService newsArticleService;


    @GetMapping("/get")
    public ResponseEntity<?> getArticles() {
        return ResponseEntity.status(200).body(newsArticleService.getArticles());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addArticle(@RequestBody @Valid NewsArticle article, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        newsArticleService.addArticle(article);
        return ResponseEntity.status(200).body(new ApiResponse("article added"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateArticle(@PathVariable String id, @RequestBody @Valid NewsArticle article, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isUpdated = newsArticleService.updateArticle(id, article);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("article updated"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("article not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable String id) {
        boolean isDeleted = newsArticleService.deleteArticle(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("article deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("article not found"));
    }


    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishArticle(@PathVariable String id) {
        NewsArticle article = newsArticleService.getArticleById(id);
        if (article == null) {
            return ResponseEntity.status(404).body(new ApiResponse("article not found"));
        }
        if (article.getIsPublished()) {
            return ResponseEntity.status(400).body(new ApiResponse("article is already published"));
        }
        newsArticleService.publishArticle(article);
        return ResponseEntity.status(200).body(new ApiResponse("article published"));
    }


    @GetMapping("/published")
    public ResponseEntity<?> getPublishedArticles() {
        ArrayList<NewsArticle> result = newsArticleService.getPublishedArticles();
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no published articles"));
        }
        return ResponseEntity.status(200).body(result);
    }


    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        if (!category.equalsIgnoreCase("politics") && !category.equalsIgnoreCase("sports") && !category.equalsIgnoreCase("technology")) {
            return ResponseEntity.status(400).body(new ApiResponse("category must be politics, sports or technology only"));
        }
        ArrayList<NewsArticle> result = newsArticleService.getByCategory(category);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("no articles in this category"));
        }
        return ResponseEntity.status(200).body(result);
    }
}



