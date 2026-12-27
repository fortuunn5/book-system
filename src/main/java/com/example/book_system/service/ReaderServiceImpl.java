package com.example.book_system.service;

import com.example.book_system.dto.BookLoanDto;
import com.example.book_system.dto.NewReaderDto;
import com.example.book_system.dto.ReaderDto;
import com.example.book_system.dto.ReaderWithoutBookDto;
import com.example.book_system.exception.EntityNotFoundException;
import com.example.book_system.mapper.ReaderMapper;
import com.example.book_system.model.Reader;
import com.example.book_system.repository.ReaderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ReaderServiceImpl implements ReaderService {
    private final ReaderRepository readerRepository;
    private final BookLoanService bookLoanService;

    @Override
    public ReaderWithoutBookDto createReader(NewReaderDto newReaderDto) {
        Reader newReader = ReaderMapper.toEntity(newReaderDto);
        newReader.setRegistrationDate(LocalDateTime.now());

        readerRepository.save(newReader);

        log.info("New reader created with name: {} {}", newReaderDto.firstName(), newReaderDto.lastName());

        return ReaderMapper.toDto(newReader);
    }

    @Override
    public ReaderDto getReaderById(Long id) {
        Reader reader = readerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reader not found with id: " + id));

        List<BookLoanDto> bookLoanDtoList = bookLoanService.getAllBookLoansByReaderId(id);

        return ReaderMapper.toDto(reader, bookLoanDtoList);
    }

    @Override
    public Page<ReaderWithoutBookDto> getAllReaders(Pageable pageable) {
        return readerRepository.findAll(pageable)
                .map(ReaderMapper::toDto);
    }

    @Override
    public ReaderDto updateReader(ReaderWithoutBookDto readerDto) {
        getReaderById(readerDto.id());

        Reader upReader = ReaderMapper.toEntity(readerDto);
        readerRepository.save(upReader);

        log.info("Reader updated with id: {}", readerDto.id());

        List<BookLoanDto> bookLoanDtoList = bookLoanService.getAllBookLoansByReaderId(upReader.getId());

        return ReaderMapper.toDto(upReader, bookLoanDtoList);
    }

    @Override
    public void deleteReaderById(Long id) {
        readerRepository.deleteById(id);

        log.info("Reader deleted with id: {}", id);
    }
}
