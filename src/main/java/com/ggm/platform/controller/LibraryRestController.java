package com.ggm.platform.controller;


import com.ggm.platform.dto.BookRequest;
import com.ggm.platform.entity.BooksEntity;
import com.ggm.platform.service.LibraryService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/library")

public class LibraryRestController {

    private final LibraryService libraryService;

    public LibraryRestController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }


    @GetMapping("/public")
    public String hello() {
        return "Hello";
    }

    @GetMapping("/public/book")
    public List<BooksEntity> getBookList() {
        return libraryService.getAllBooks();
    }

    @GetMapping("/public/books/{id}")
    public Optional<BooksEntity> getBookDetails(@PathVariable("id") Long bookId) {
        return libraryService.findById(bookId);
    }

    @PostMapping("/borrow/book")
    public ResponseEntity<String> borrowBook( @RequestBody BookRequest request,
                                              Authentication authentication)
   {
       String username = authentication.getName(); // from JWT
       return libraryService.borrowBook(request.getBookId(), username);

    }
}
