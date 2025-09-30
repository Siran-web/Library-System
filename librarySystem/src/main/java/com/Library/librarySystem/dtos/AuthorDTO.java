package com.Library.librarySystem.dtos;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthorDTO {

    private Long AuthorID;
    private String AuthorName;
    private String AuthorEmail;

    private List<BookDTO> bookDTOList;
}
