package com.example.book_system.service;

import com.example.book_system.dto.NewReaderDto;
import com.example.book_system.dto.ReaderDto;
import com.example.book_system.dto.ReaderWithoutBookDto;

import java.util.List;

public interface ReaderService {
    ReaderWithoutBookDto createReader(NewReaderDto reader);

    ReaderDto getReaderById(Long id);

    List<ReaderWithoutBookDto> getAllReaders();

    ReaderDto updateReader(ReaderWithoutBookDto reader);

    void deleteReaderById(Long id);
}
