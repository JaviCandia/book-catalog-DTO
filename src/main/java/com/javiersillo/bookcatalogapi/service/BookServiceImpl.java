package com.javiersillo.bookcatalogapi.service;

import com.javiersillo.bookcatalogapi.dto.BookCreateRequest;
import com.javiersillo.bookcatalogapi.dto.BookResponse;
import com.javiersillo.bookcatalogapi.dto.BookUpdateRequest;
import com.javiersillo.bookcatalogapi.exception.IsbnAlreadyExistsException;
import com.javiersillo.bookcatalogapi.exception.ResourceNotFoundException;
import com.javiersillo.bookcatalogapi.mapper.BookMapper;
import com.javiersillo.bookcatalogapi.model.Book;
import com.javiersillo.bookcatalogapi.model.BookStatus;
import com.javiersillo.bookcatalogapi.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookServiceImpl(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    @Override
    public BookResponse create (BookCreateRequest request) {
        //Verify ISBN
        Optional<Book> existingBook = bookRepository.findByIsbn(request.getIsbn());
        if (existingBook.isPresent()) {
            throw new IsbnAlreadyExistsException(request.getIsbn());
        }

        // 2. Mapeo: DTO a Entidad
        Book newBook = bookMapper.toEntity(request);

        // 3. Lógica: Asignar Status inicial (Regla de negocio)
        newBook.setStatus(BookStatus.AVAILABLE);

        // 4. Persistencia: Guardar en la DB
        Book savedBook = bookRepository.save(newBook);

        // 5. Mapeo: Entidad a DTO de Respuesta
        return bookMapper.toResponse(savedBook);
    }

    @Override
    public BookResponse findById(Long id) {
        Optional<Book> bookOptional = bookRepository.findById(id);

        Book book = bookOptional.orElseThrow(() ->
                new ResourceNotFoundException("Libro", id));

        return bookMapper.toResponse(book);
    }

    @Override
    public List<BookResponse> findAll() {
        List<Book> books = this.bookRepository.findAll();

        return books.stream()
                .map(bookMapper::toResponse)
                .toList();
    }

    @Override
    public BookResponse update(Long id, BookUpdateRequest bookUpdateRequest) {

        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Libro", id));

        bookMapper.updateEntity(bookUpdateRequest, existingBook);

        Book updatedBook = bookRepository.save(existingBook);

        return bookMapper.toResponse(updatedBook);
    }

    @Override
    public void deleteById(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Libro", id);
        }

        bookRepository.deleteById(id);
    }
}
