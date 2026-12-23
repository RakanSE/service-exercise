package com.example.serviceexercise.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticale {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Title cannot be empty")
    @Size(max = 100, message = "Maximum length of title characters should be 100")
    private String title;

    @NotEmpty(message = "Author cannot be empty")
    @Size(min = 5, max = 20, message = "Author should be between 5-20 characters")
    private String author;

    @NotEmpty(message = "Content cannot be empty")
    @Size(min = 201, message = "Content should be more than 200 characters")
    private String content;

    @NotEmpty(message = "Category cannot be empty")
    @Pattern(regexp = "^(politics|sports|technology)$" , message = "Category should be politics or sports or technology")
    private String category;

    @NotEmpty(message = "Image URL cannot be empty")
    private String imageUrl;

    private Boolean isPublished;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;

}

