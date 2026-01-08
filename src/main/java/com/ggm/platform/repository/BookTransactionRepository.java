package com.ggm.platform.repository;

import com.ggm.platform.entity.BookTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookTransactionRepository extends JpaRepository<BookTransaction,Integer> {
    Optional<BookTransaction> findByBookIdAndReturnedDtIsNull(Long bookId);
}
