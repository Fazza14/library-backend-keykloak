package com.fifgroup.restfifsetupntmc.repository;

import org.springframework.stereotype.Repository;
import com.fifgroup.restfifsetupntmc.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>{
}
