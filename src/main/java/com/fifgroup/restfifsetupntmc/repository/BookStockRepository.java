package com.fifgroup.restfifsetupntmc.repository;

import org.springframework.stereotype.Repository;

import com.fifgroup.restfifsetupntmc.Entity.BookStock;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface BookStockRepository extends JpaRepository<BookStock, Long> {

}