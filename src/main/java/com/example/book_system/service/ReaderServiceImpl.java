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
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReaderServiceImpl implements ReaderService {
    private final ReaderRepository readerRepository;
    private final BookLoanService bookLoanService;

    @Override
    public ReaderWithoutBookDto createReader(NewReaderDto newReaderDto) {
        Reader newReader = ReaderMapper.toEntity(newReaderDto);
        newReader.setRegistrationDate(LocalDateTime.now());
        return ReaderMapper.toDto(readerRepository.save(newReader));
    }

    @Override
    public ReaderDto getReaderById(Long id) {
        Reader reader = readerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reader not found with id: " + id));

        List<BookLoanDto> bookLoanDtoList = bookLoanService.getAllBookLoansByReaderId(id);

        return ReaderMapper.toDto(reader, bookLoanDtoList);
    }

    @Override
    public List<ReaderWithoutBookDto> getAllReaders() {
        return ReaderMapper.toDto(readerRepository.findAll());
    }

    @Override
    public ReaderDto updateReader(ReaderWithoutBookDto readerDto) {
        getReaderById(readerDto.id());

        Reader upReader = ReaderMapper.toEntity(readerDto);
        readerRepository.save(upReader);

        List<BookLoanDto> bookLoanDtoList = bookLoanService.getAllBookLoansByReaderId(upReader.getId());

        return ReaderMapper.toDto(upReader, bookLoanDtoList);
    }

    @Override
    public void deleteReaderById(Long id) {
        readerRepository.deleteById(id);
    }
}
