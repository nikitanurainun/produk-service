package com.nikita.produk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nikita.produk.entity.JenisProduk;
import com.nikita.produk.entity.Produk;
import com.nikita.produk.repository.ProdukRepository;
import com.nikita.produk.service.JenisProdukService;
import com.nikita.produk.service.ProdukService;

@RestController
@RequestMapping("/api/produk")
public class ProdukController {

    @Autowired
    ProdukRepository produkRepository;

    @Autowired
    JenisProdukService jenisProdukService;

    @Autowired
    ProdukService produkService;

    @GetMapping
    public List<Produk> getAllProduk() {
        return produkService.getAllProduk();
    }

    @GetMapping("/jenis")
    public List<JenisProduk> getAllJenis() {
        return jenisProdukService.getAllJenis();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produk> getProdukById(@PathVariable("id") Long id) {
        Produk produk = produkService.getProdukById(id);
        if (produk != null) {
            return ResponseEntity.ok(produk);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/jenis/{id}")
    public ResponseEntity<JenisProduk> getJenisById(@PathVariable("id") Long id) {
        JenisProduk jenisProduk = jenisProdukService.getJenisById(id);
        if (jenisProduk != null) {
            return ResponseEntity.ok(jenisProduk);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Produk> createProduk(@RequestBody Produk produk) {
        Produk savedProduk = produkService.saveProduk(produk);
        return ResponseEntity.ok(savedProduk); /// @PostMapping menghubungkan method dengan request HTTP POST.
                                               /// @RequestBody mengubah JSON request menjadi objek Java Produk.
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produk> updateProduk(
            @PathVariable("id") Long id,
            @RequestBody Produk produk) {
        Produk updatedProduk = produkService.updateProduk(id, produk);

        if (updatedProduk == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProduk);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduk(@PathVariable("id") Long id) {
        if (!produkService.deleteProduk(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/jenis")
    public ResponseEntity<JenisProduk> createJenis(@RequestBody JenisProduk jenisProduk) {
        JenisProduk savedJenis = jenisProdukService.saveJenis(jenisProduk);
        return ResponseEntity.ok(savedJenis);
    }

    @GetMapping("/jenis/nama/{jenis}")
    public List<JenisProduk> getJenisByNama(@PathVariable("jenis") String jenis) {
        return jenisProdukService.getJenisByNama(jenis);
    }
}
