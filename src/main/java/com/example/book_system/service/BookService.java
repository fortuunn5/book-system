package com.example.book_system.service;

import com.example.book_system.dto.BookDto;
import com.example.book_system.dto.BookUpdateDto;
import com.example.book_system.dto.NewBookDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    BookDto createBook(NewBookDto book);

    BookDto getBookById(Long id);

    Page<BookDto> getAllBooks(String title, String author, Pageable pageable);

    BookDto updateBook(BookUpdateDto book);

    void deleteBookById(Long id);

    void takeBook(Long bookId);

    void returnBook(Long bookId);
}
