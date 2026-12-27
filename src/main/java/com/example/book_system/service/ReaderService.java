package com.example.book_system.service;

import com.example.book_system.dto.NewReaderDto;
import com.example.book_system.dto.ReaderDto;
import com.example.book_system.dto.ReaderWithoutBookDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReaderService {
    ReaderWithoutBookDto createReader(NewReaderDto reader);

    ReaderDto getReaderById(Long id);

    Page<ReaderWithoutBookDto> getAllReaders(Pageable pageable);

    ReaderDto updateReader(ReaderWithoutBookDto reader);

    void deleteReaderById(Long id);
}
