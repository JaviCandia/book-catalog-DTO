package com.javiersillo.bookcatalogapi.mapper;

import com.javiersillo.bookcatalogapi.dto.BookCreateRequest;
import com.javiersillo.bookcatalogapi.dto.BookResponse;
import com.javiersillo.bookcatalogapi.dto.BookUpdateRequest;
import com.javiersillo.bookcatalogapi.model.Book;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface BookMapper {
    Book toEntity(BookCreateRequest request);

    BookResponse toResponse(Book book);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(BookUpdateRequest request, @MappingTarget Book entity);
}
