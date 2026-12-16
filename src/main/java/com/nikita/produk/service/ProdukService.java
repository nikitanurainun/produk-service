 package com.nikita.produk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nikita.produk.entity.JenisProduk;
import com.nikita.produk.entity.Produk;
import com.nikita.produk.repository.JenisRepository;
import com.nikita.produk.repository.ProdukRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProdukService {

    @Autowired
    private ProdukRepository produkRepository;

    @Autowired
    private JenisRepository jenisRepository;

    public List<Produk> getAllProduk() {
        log.info("ambil semua data produk");
        return produkRepository.findAll();
    }

    @Transactional
    public Produk saveProduk(Produk produk) {
        log.info("Permintaan simpan produk");
        sinkronkanJenisProduk(produk);
        return produkRepository.save(produk);
    }

    public Produk getProdukById(Long id) {
        log.info("Ambil produk dengan id " + id);
        return produkRepository.findById(id).orElse(null);
    }

    public boolean deleteProduk(Long id) {
       log.info("hapus produk dengan id " + id);
        if (!produkRepository.existsById(id)) {
            return false;
        }

        produkRepository.deleteById(id);
        return true;
    }

    @Transactional
    public Produk updateProduk(Long id, Produk updatedProduk) {
        log.info("Permintaan update produk dengan id " + id);
        Produk existingProduk = produkRepository.findById(id).orElse(null);
        if (existingProduk != null) {
            sinkronkanJenisProduk(updatedProduk);
            existingProduk.setNama(updatedProduk.getNama());
            existingProduk.setDeskripsi(updatedProduk.getDeskripsi());
            existingProduk.setHarga(updatedProduk.getHarga());
            existingProduk.setJenis(updatedProduk.getJenis());
            return produkRepository.save(existingProduk);
        }
        return null;
    }

    private void sinkronkanJenisProduk(Produk produk) {
        String jenis = produk.getJenis();

        if (jenis == null || jenis.isBlank()) {
            return;
        }

        jenis = jenis.trim();
        List<JenisProduk> jenisTersimpan = jenisRepository.findByJenisIgnoreCase(jenis);

        if (jenisTersimpan.isEmpty()) {
            jenisRepository.save(new JenisProduk(jenis));
        } else {
            jenis = jenisTersimpan.get(0).getJenis();
        }

        produk.setJenis(jenis);
    }
}
