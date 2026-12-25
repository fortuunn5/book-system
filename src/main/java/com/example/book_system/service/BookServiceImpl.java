package com.example.book_system.service;

import com.example.book_system.dto.BookDto;
import com.example.book_system.dto.BookUpdateDto;
import com.example.book_system.dto.NewBookDto;
import com.example.book_system.exception.BookNotAvailableException;
import com.example.book_system.exception.BookQuantityReductionException;
import com.example.book_system.exception.EntityNotFoundException;
import com.example.book_system.mapper.BookMapper;
import com.example.book_system.model.Book;
import com.example.book_system.repository.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    @Override
    public BookDto createBook(NewBookDto bookDto) {
        Book book = BookMapper.toEntity(bookDto);
        book.setAvailableCopies(book.getTotalCopies());
        return BookMapper.toDto(bookRepository.save(book));
    }

    @Override
    public BookDto getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));
        return BookMapper.toDto(book);
    }

    @Override
    public List<BookDto> getAllBooks(String title, String author) {
        return BookMapper.toDto(bookRepository.findAll(title, author));
    }

    @Override
    public BookDto updateBook(BookUpdateDto upBookDto) {
        BookDto bookDto = getBookById(upBookDto.id());

        if (bookDto.totalCopies() - upBookDto.totalCopies() > bookDto.availableCopies()) {
            throw new BookQuantityReductionException("Cannot reduce total quantity to: " + upBookDto.totalCopies());
        }

        Integer upAvailableCopies = upBookDto.totalCopies() - bookDto.totalCopies() + bookDto.availableCopies();
        Book upBook = BookMapper.toEntity(upBookDto, upAvailableCopies);

        return BookMapper.toDto(bookRepository.save(upBook));
    }

    @Override
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public void takeBook(Long bookId) {
        getBookById(bookId);

        int res = bookRepository.decrementAvailable(bookId);
        if (res == 0) {
            throw new BookNotAvailableException("No available copies of this book");
        }
    }

    @Override
    public void returnBook(Long bookId) {
        getBookById(bookId);

        int res = bookRepository.incrementAvailable(bookId);
        if (res == 0) {
            throw new EntityNotFoundException("Book not found with id: " + bookId);
        }
    }
}
