package com.nikita.produk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nikita.produk.entity.Produk;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {

    List<Produk> findByJenisIgnoreCase(String jenis);
}
