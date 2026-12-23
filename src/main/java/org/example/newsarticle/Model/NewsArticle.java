package org.example.newsarticle.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewsArticle {

    @NotEmpty(message = "id cannot be null")
    private String id;

    @NotEmpty(message = "title cannot be null")
    @Size(max = 100, message = "title must be at most 100 characters")
    private String title;

    @NotEmpty(message = "author cannot be null")
    @Size(min = 5, max = 20, message = "author must be more than 4 and at most 20 characters")
    private String author;

    @NotEmpty(message = "content cannot be null")
    @Size(min = 201, message = "content must be more than 200 characters")
    private String content;

    @NotEmpty(message = "category cannot be null")
    @Pattern(regexp = "^(politics|sports|technology)$", message = "category must be politics, sports or technology only")
    private String category;

    @NotEmpty(message = "imageUrl cannot be null")
    private String imageUrl;

    @AssertFalse(message = "isPublished must be false when adding")
    private Boolean isPublished = false;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;
}