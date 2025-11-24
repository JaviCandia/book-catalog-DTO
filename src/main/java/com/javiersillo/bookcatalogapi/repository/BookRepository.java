package com.javiersillo.bookcatalogapi.repository;

import com.javiersillo.bookcatalogapi.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository  extends JpaRepository<Book, Long> {

}
