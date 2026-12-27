package com.example.book_system.service;

import com.example.book_system.dto.BookLoanDto;
import com.example.book_system.dto.NewBookLoanDto;
import com.example.book_system.exception.EntityNotFoundException;
import com.example.book_system.mapper.BookLoanMapper;
import com.example.book_system.model.BookLoan;
import com.example.book_system.model.Status;
import com.example.book_system.repository.BookLoanRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class BookLoanServiceImpl implements BookLoanService {
    private final BookLoanRepository bookLoanRepository;
    private final BookService bookService;

    @Value("${book-system.due-period-weeks}")
    private int duePeriodWeeks;

    //TODO: надо ли разрешить читателю выдавать несколько одинаковых книг?
    @Override
    public BookLoanDto createBookLoan(NewBookLoanDto bookLoan) {
        BookLoan newBookLoan = BookLoanMapper.toEntity(bookLoan);

        bookService.takeBook(bookLoan.bookId());

        LocalDate now = LocalDate.now();
        newBookLoan.setLoanDate(now);
        newBookLoan.setDueDate(now.plusWeeks(duePeriodWeeks));
        newBookLoan.setStatus(Status.ACTIVE);

        bookLoanRepository.save(newBookLoan);

        log.info("New loan created with id={}, book_id={}, reader_id={}", bookLoan.bookId(), bookLoan.bookId(), bookLoan.readerId());

        return BookLoanMapper.toDto(bookLoanRepository.save(newBookLoan));
    }

    @Override
    public List<BookLoanDto> getAllBookLoansByReaderId(Long readerId) {
        return BookLoanMapper.toDto(bookLoanRepository.findAllByReaderId(readerId));
    }

    @Override
    public Page<BookLoanDto> getAllBookLoansByReaderId(Long readerId, Pageable pageable) {
        return bookLoanRepository.findAllByReaderId(readerId, pageable)
                .map(BookLoanMapper::toDto);
    }

    @Override
    public Page<BookLoanDto> getAllOverdueBooks(Pageable pageable) {
        return bookLoanRepository.findAllByStatus(Status.OVERDUE, pageable)
                .map(BookLoanMapper::toDto);
    }

    @Override
    public BookLoanDto returnBookById(Long id) {
        BookLoan bookLoan = bookLoanRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book loan not found with id: " + id));
        bookLoan.setStatus(Status.RETURNED);
        bookLoan.setReturnDate(LocalDate.now());

        bookService.returnBook(bookLoan.getBook().getId());
        bookLoanRepository.save(bookLoan);

        log.info("Book returned with id: {}", bookLoan.getBook().getId());

        return BookLoanMapper.toDto(bookLoan);
    }

    //TODO: spring batch
    @Override
    @Scheduled(cron = "0 0 0 * * *", zone = "${book-system.scheduler.zone}")
    public void updateOverdueLoans() {
        int count = bookLoanRepository.overdueBookLoans();

        log.info("Overdue status set for {} books", count);
    }
}
