package com.javiersillo.bookcatalogapi.mapper;

import com.javiersillo.bookcatalogapi.dto.BookCreateRequest;
import com.javiersillo.bookcatalogapi.dto.BookResponse;
import com.javiersillo.bookcatalogapi.dto.BookUpdateRequest;
import com.javiersillo.bookcatalogapi.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BookMapper {
    Book toEntity(BookCreateRequest request);

    BookResponse toResponse(Book book);

    void updateEntity(BookUpdateRequest request, @MappingTarget Book entity);
}
