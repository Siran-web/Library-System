package com.Library.librarySystem.controllers;

import com.Library.librarySystem.dtos.AuthorDTO;
import com.Library.librarySystem.services.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/author")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<AuthorDTO> addAuthor(@RequestBody AuthorDTO inputAuthorEntity) {
        AuthorDTO savedAuthor = authorService.addAuthor(inputAuthorEntity);
        return new ResponseEntity<>(savedAuthor, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AuthorDTO>> getAuthors(){
        List<AuthorDTO> authorDTOList = authorService.getAllAuthors();
        return new ResponseEntity<>(authorDTOList, HttpStatus.OK);
    }

    @GetMapping(path = "/{authorId}")
    public ResponseEntity<AuthorDTO> getAuthorById(@PathVariable Long authorId){
        AuthorDTO authorDTO = authorService.getAuthorById(authorId);
        return new ResponseEntity<>(authorDTO , HttpStatus.OK);
    }

}
