package com.Library.librarySystem.services;

import com.Library.librarySystem.dtos.AuthorDTO;
import com.Library.librarySystem.entities.AuthorEntity;
import com.Library.librarySystem.repositories.AuthorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    public AuthorService(AuthorRepository authorRepository, ModelMapper modelMapper) {
        this.authorRepository = authorRepository;
        this.modelMapper = modelMapper;
    }

    public AuthorDTO addAuthor(AuthorDTO inputAuthorDTO) {
        AuthorEntity toSavedAuthor = modelMapper.map(inputAuthorDTO, AuthorEntity.class);
        AuthorEntity savedAuthor = authorRepository.save(toSavedAuthor);
        return modelMapper.map(savedAuthor , AuthorDTO.class);
    }

    public List<AuthorDTO> getAllAuthors() {
        List<AuthorEntity> authorEntities = authorRepository.findAll();

        return authorEntities
                .stream()
                .map(authorEntity -> modelMapper.map(authorEntity , AuthorDTO.class))
                .collect(Collectors.toList());
    }

    public AuthorDTO getAuthorById(@PathVariable Long authorId){
        AuthorEntity authorEntity = authorRepository.findById(authorId).orElse(null);
        return modelMapper.map(authorEntity ,AuthorDTO.class);
    }

}
