package com.example.book_system.controller;

import com.example.book_system.dto.BookLoanDto;
import com.example.book_system.dto.NewBookLoanDto;
import com.example.book_system.service.BookLoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/loans")
public class BookLoanController {
    private final BookLoanService bookLoanService;

    @PostMapping
    public ResponseEntity<BookLoanDto> createBookLoan(@Valid @RequestBody NewBookLoanDto newBookLoan) {
        return new ResponseEntity<>(bookLoanService.createBookLoan(newBookLoan), HttpStatus.CREATED);
    }

    @GetMapping("/reader/{readerId}")
    public ResponseEntity<Page<BookLoanDto>> getAllBookLoansByReaderId(@PathVariable(name = "readerId") Long readerId,
                                                                       Pageable pageable) {
        return ResponseEntity.ok(bookLoanService.getAllBookLoansByReaderId(readerId, pageable));
    }

    @GetMapping("/overdue")
    public ResponseEntity<Page<BookLoanDto>> getAllOverdueBooks(Pageable pageable) {
        return ResponseEntity.ok(bookLoanService.getAllOverdueBooks(pageable));
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<BookLoanDto> returnBookById(@PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(bookLoanService.returnBookById(id));
    }
}
