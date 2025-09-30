package com.Library.librarySystem.dtos;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {

    private Long  BookID;
    private String title;
    private LocalDate publicationDate;

    private AuthorDTO author;
}
