package com.nikita.produk;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.nikita.produk.entity.JenisProduk;
import com.nikita.produk.entity.Produk;
import com.nikita.produk.repository.JenisRepository;
import com.nikita.produk.service.ProdukService;

@SpringBootTest
class ProdukApplicationTests {

	@Autowired
	private ProdukService produkService;

	@Autowired
	private JenisRepository jenisRepository;

	@Test
	void contextLoads() {
	}

	@Test
	@Transactional
	void menyimpanProdukJugaMenyimpanJenisProduk() {
		Produk produk = new Produk("Mouse", "Barang Elektronik", 660000.0, "Elektronik");
		Produk produkKedua = new Produk("Keyboard", "Barang Elektronik", 750000.0, "elektronik");

		produkService.saveProduk(produk);
		produkService.saveProduk(produkKedua);

		List<JenisProduk> jenisProduk = jenisRepository.findByJenisIgnoreCase("elektronik");
		assertEquals(1, jenisProduk.size());
		assertEquals("Elektronik", jenisProduk.get(0).getJenis());
	}

}
