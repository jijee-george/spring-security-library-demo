package com.ggm.platform.repository;

import com.ggm.platform.entity.BooksEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<BooksEntity,Long> {


}
