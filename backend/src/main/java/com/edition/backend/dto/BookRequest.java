package com.edition.backend.dto;

import com.edition.backend.model.Category;
import lombok.Data;

@Data
public class BookRequest {
    private String title;
    private String author;
    private String isbn;
    private Double price;
    private String description;
    private Category category;
    private Integer publicationYear;
}