package com.example.book_system.mapper;

import com.example.book_system.dto.BookLoanDto;
import com.example.book_system.dto.NewReaderDto;
import com.example.book_system.dto.ReaderDto;
import com.example.book_system.dto.ReaderWithoutBookDto;
import com.example.book_system.model.Reader;

import java.util.List;

public class ReaderMapper {
    public static Reader toEntity(ReaderDto readerDto) {
        return new Reader(
                readerDto.id(),
                readerDto.firstName(),
                readerDto.lastName(),
                readerDto.email(),
                readerDto.phone(),
                readerDto.registrationDate()
        );
    }

    public static ReaderDto toDto(Reader reader, List<BookLoanDto> bookLoanList) {
        return new ReaderDto(
                reader.getId(),
                reader.getFirstName(),
                reader.getLastName(),
                reader.getEmail(),
                reader.getPhone(),
                reader.getRegistrationDate(),
                bookLoanList
        );
    }

    public static Reader toEntity(NewReaderDto readerDto) {
        return new Reader(
                null,
                readerDto.firstName(),
                readerDto.lastName(),
                readerDto.email(),
                readerDto.phone(),
                null
        );
    }

    public static List<ReaderWithoutBookDto> toDto(List<Reader> readerList) {
        return readerList.stream()
                .map(x -> new ReaderWithoutBookDto(
                        x.getId(),
                        x.getFirstName(),
                        x.getLastName(),
                        x.getEmail(),
                        x.getPhone(),
                        x.getRegistrationDate()
                ))
                .toList();
    }

    public static ReaderWithoutBookDto toDto(Reader reader) {
        return new ReaderWithoutBookDto(
                reader.getId(),
                reader.getFirstName(),
                reader.getLastName(),
                reader.getEmail(),
                reader.getPhone(),
                reader.getRegistrationDate()
        );
    }

    public static Reader toEntity(ReaderWithoutBookDto readerWithoutBookDto) {
        return new Reader(
                readerWithoutBookDto.id(),
                readerWithoutBookDto.firstName(),
                readerWithoutBookDto.lastName(),
                readerWithoutBookDto.email(),
                readerWithoutBookDto.phone(),
                readerWithoutBookDto.registrationDate()
        );
    }
}
