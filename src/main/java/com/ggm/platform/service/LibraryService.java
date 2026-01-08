package com.ggm.platform.service;

import com.ggm.platform.entity.BookTransaction;
import com.ggm.platform.entity.BooksEntity;
import com.ggm.platform.repository.LibraryRepository;

import com.ggm.platform.repository.BookTransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class LibraryService {
    private final LibraryRepository libraryRepository;
    private final BookTransactionRepository bookTransactionRepository;

    public LibraryService(LibraryRepository libRepository, BookTransactionRepository bookTransactionRepository) {
        this.libraryRepository = libRepository;
        this.bookTransactionRepository = bookTransactionRepository;
    }

    public List<BooksEntity> getAllBooks() {
        List<BooksEntity> books = new ArrayList<>();
        libraryRepository.findAll().forEach(books::add);
        return books;
    }

    public Optional<BooksEntity> findById(Long id) {
        Optional<BooksEntity> t=  libraryRepository.findById(id);
        return t;
}
    public ResponseEntity<String> borrowBook(Long bookId, String userName){
        Optional<BooksEntity> bookOpt=  libraryRepository.findById(bookId);
        if (bookOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid bookId");
        }

        Optional<BookTransaction> activeTransaction =
                bookTransactionRepository.findByBookIdAndReturnedDtIsNull(bookId);

        if (activeTransaction.isPresent()) {
            return ResponseEntity.badRequest().body("Book already borrowed");
        }

            BookTransaction transaction = new BookTransaction();
            transaction.setBookId(bookId);
            transaction.setUserId(userName);   // or userId if you use IDs
            transaction.setBorrowedDt(LocalDateTime.now());
            transaction.setTentativeReleaseDt(LocalDateTime.now().plusDays(7));

            // returnedDt remains NULL
           bookTransactionRepository.save(transaction);

            return ResponseEntity.ok("Book borrowed successfully");
        
    }
}

