package com.example.book_system.controller;

import com.example.book_system.dto.NewReaderDto;
import com.example.book_system.dto.ReaderDto;
import com.example.book_system.dto.ReaderWithoutBookDto;
import com.example.book_system.service.ReaderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/readers")
public class ReaderController {
    private final ReaderService readerService;

    @PostMapping
    public ResponseEntity<ReaderWithoutBookDto> createReader(@Valid @RequestBody NewReaderDto newReader) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(readerService.createReader(newReader));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReaderDto> getReaderById(@PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(readerService.getReaderById(id));
    }

    @GetMapping
    public ResponseEntity<Page<ReaderWithoutBookDto>> getAllReaders(Pageable pageable) {
        return ResponseEntity.ok(readerService.getAllReaders(pageable));
    }

    @PutMapping
    public ResponseEntity<ReaderDto> updateReader(@Valid @RequestBody ReaderWithoutBookDto upReader) {
        return ResponseEntity.ok(readerService.updateReader(upReader));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReaderById(@PathVariable(name = "id") Long id) {
        readerService.deleteReaderById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .build();
    }
}
