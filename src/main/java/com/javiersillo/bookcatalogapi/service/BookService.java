package com.javiersillo.bookcatalogapi.service;

import com.javiersillo.bookcatalogapi.dto.BookCreateRequest;
import com.javiersillo.bookcatalogapi.dto.BookResponse;
import com.javiersillo.bookcatalogapi.dto.BookUpdateRequest;

import java.util.List;

public interface BookService {

    // CREATE
    BookResponse create(BookCreateRequest bookCreateRequest);

    // READ
    BookResponse findById(Long id);
    List<BookResponse> findAll();

    // UPDATE
    BookResponse update(Long id, BookUpdateRequest bookUpdateRequest);

    // DELETE
    void deleteById(Long id);
}
