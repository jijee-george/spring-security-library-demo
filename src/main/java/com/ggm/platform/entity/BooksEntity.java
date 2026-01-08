package com.ggm.platform.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Table(name="BOOK_MASTER")
public class BooksEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long book_id;
    @Column(name ="book_name")
    private String bookname;
    private String author;
    private String  language;
    @Column(name ="created_dt")
    private Date createdDt;

}
