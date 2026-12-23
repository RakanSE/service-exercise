package com.example.serviceexercise.Controller;

import com.example.serviceexercise.Api.ApiResponse;
import com.example.serviceexercise.Model.NewsArticale;
import com.example.serviceexercise.Service.NewsArticaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/NewsArticale")
@RequiredArgsConstructor
public class NewsArticaleController {

    private final NewsArticaleService newsArticaleService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllArticles(){
        return ResponseEntity.status(200).body(newsArticaleService.getAllArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addArticle(@RequestBody @Valid NewsArticale article, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        newsArticaleService.addArticle(article);
        return ResponseEntity.status(200).body(new ApiResponse("Article added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateArticle(@PathVariable String id, @RequestBody @Valid NewsArticale article, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = newsArticaleService.updateArticle(id, article);
        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Article updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable String id){
        boolean isDeleted = newsArticaleService.deleteArticle(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Article deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishArticle(@PathVariable String id){
        boolean isPublished = newsArticaleService.publishArticle(id);
        if (isPublished){
            return ResponseEntity.status(200).body(new ApiResponse("Article published"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }

    @GetMapping("/published")
    public ResponseEntity<?> getPublishedArticles(){
        return ResponseEntity.status(200).body(newsArticaleService.getPublishedArticles());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category){
        if (!category.equals("politics") && !category.equals("sports") && !category.equals("technology")){
            return ResponseEntity.status(400).body(new ApiResponse("Category should be politics or sports or technology"));
        }
        return ResponseEntity.status(200).body(newsArticaleService.getByCategory(category));
    }
}