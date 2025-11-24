package com.javiersillo.bookcatalogapi.dto;

import com.javiersillo.bookcatalogapi.model.BookStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class BookUpdateRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotNull
    @Positive
    private Double price;

    @NotNull
    @PositiveOrZero
    private Integer stock;

    @NotNull(message = "El status es obligatorio para la actualización.")
    private BookStatus status;
}