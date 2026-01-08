package com.ggm.platform.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "book_transaction")
public class BookTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Integer transactionId;
    @Column(name = "book_id")
    private Long bookId;
    @Column(name = "user_id")
    private String userId;
    @Column(name = "borrowed_dt")
    private LocalDateTime borrowedDt;
    @Column(name = "returned_dt")
    private LocalDateTime returnedDt;
    @Column(name = "tentative_release_dt")
    private LocalDateTime tentativeReleaseDt;
}
