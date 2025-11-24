package com.javiersillo.bookcatalogapi.dto;

import com.javiersillo.bookcatalogapi.model.BookStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookResponse {

    private Long id;
    private String title;
    private String author;
    private String isbn;
    private Double price;
    private Integer stock;
    private BookStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
