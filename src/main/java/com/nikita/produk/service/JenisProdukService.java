package com.nikita.produk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nikita.produk.entity.JenisProduk;
import com.nikita.produk.repository.JenisRepository;

@Service
public class JenisProdukService {

    private final JenisRepository jenisRepository;

    public JenisProdukService(JenisRepository jenisRepository) {
        this.jenisRepository = jenisRepository;
    }

    public List<JenisProduk> getAllJenis() {
        return jenisRepository.findAll();
    }

    public JenisProduk getJenisById(Long id) {
        return jenisRepository.findById(id).orElse(null);
    }

    public List<JenisProduk> getJenisByNama(String jenis) {
        return jenisRepository.findByJenisIgnoreCase(jenis);
    }

    public JenisProduk saveJenis(JenisProduk jenisProduk) {
        jenisProduk.setId(null);
        return jenisRepository.save(jenisProduk);
    }
}
