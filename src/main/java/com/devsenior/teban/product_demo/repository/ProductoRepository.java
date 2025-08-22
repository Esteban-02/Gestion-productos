package com.devsenior.teban.product_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devsenior.teban.product_demo.entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}