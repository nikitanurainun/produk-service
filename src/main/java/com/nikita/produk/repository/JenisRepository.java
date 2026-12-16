package com.nikita.produk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nikita.produk.entity.JenisProduk;

@Repository
public interface JenisRepository extends JpaRepository<JenisProduk, Long> {

    List<JenisProduk> findByJenisIgnoreCase(String jenis);
}
