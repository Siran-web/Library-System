package com.Library.librarySystem.services;

import com.Library.librarySystem.dtos.BookDTO;
import com.Library.librarySystem.entities.BookEntity;
import com.Library.librarySystem.repositories.BookRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final  BookRepository bookRepository;
    private final ModelMapper modelMapper;

    public BookService(BookRepository bookRepository, ModelMapper modelMapper) {
        this.bookRepository = bookRepository;
        this.modelMapper = modelMapper;
    }

    public List<BookDTO> getAllBooks() {
        List<BookEntity> bookEntities = bookRepository.findAll();

        return bookEntities
                .stream()
                .map(bookEntity -> modelMapper.map(bookEntity , BookDTO.class))
                .collect(Collectors.toList());
    }

    public BookDTO addBook(BookDTO inputBook) {
        BookEntity toSavedBook= modelMapper.map(inputBook, BookEntity.class);
        BookEntity savedBook = bookRepository.save(toSavedBook);
        return modelMapper.map(savedBook, BookDTO.class);
    }

    public BookDTO getBookById(Long bookId) {
        Optional<BookEntity> bookEntity = bookRepository.findById(bookId);
        return modelMapper.map(bookEntity, BookDTO.class);
    }

}
