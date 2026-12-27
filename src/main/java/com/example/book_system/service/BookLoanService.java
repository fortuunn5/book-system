package com.example.book_system.service;

import com.example.book_system.dto.BookLoanDto;
import com.example.book_system.dto.NewBookLoanDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookLoanService {
    BookLoanDto createBookLoan(NewBookLoanDto bookLoan);

    List<BookLoanDto> getAllBookLoansByReaderId(Long readerId);

    Page<BookLoanDto> getAllBookLoansByReaderId(Long readerId, Pageable pageable);

    Page<BookLoanDto> getAllOverdueBooks(Pageable pageable);

    BookLoanDto returnBookById(Long id);

    void updateOverdueLoans();
}
