package com.jvlcode.jvlcart.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jvlcode.jvlcart.entity.Product;
import com.jvlcode.jvlcart.repository.ProductRepository;

@Component
public class ProductSeeder implements CommandLineRunner {

	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public void run(String... args) throws Exception {
		if(productRepository.count()==0) {
			List<Product> demoProducts = List.of(
					new Product(null, "Apple iPhone 15", 799.0, "Smartphone with A16 Bionic chip", "phones", 4.8, "Amazon", 5,List.of("/products/SP_image1.jpeg")),
				    new Product(null, "Samsung Galaxy S24", 749.0, "Flagship Android phone with Dynamic AMOLED display", "phones", 4.7, "Flipkart", 8,List.of("/products/SP_image2.jpeg")),
				    new Product(null, "Google Pixel 8", 699.0, "AI-powered camera and clean Android experience", "phones", 4.6, "Croma", 6,List.of("/products/SP_image3.jpeg")),
				    new Product(null, "OnePlus 12", 649.0, "Fast and smooth performance with OxygenOS", "phones", 4.5, "Amazon", 10,List.of("/products/SP_image3.jpeg")),
				    new Product(null, "Dell XPS 15", 1399.0, "High-performance laptop with 4K OLED display", "laptops", 4.8, "Dell Store", 4,List.of("/products/SP_image4.jpeg")),
				    new Product(null, "MacBook Air M3", 1199.0, "Lightweight laptop with M3 chip and Retina display", "laptops", 4.9, "Apple Store", 3,List.of("/products/SP_image5.jpeg")),
				    new Product(null, "Sony WH-1000XM5", 349.0, "Noise-cancelling over-ear headphones", "headphones", 4.9, "Reliance Digital", 7,List.of("/products/SP_image6.jpeg")),
				    new Product(null, "Boat Airdopes 441", 49.0, "Wireless earbuds with deep bass", "headphones", 4.3, "Boat Official", 20,List.of("/products/SP_image7.jpeg")),
				    new Product(null, "Samsung 55\" QLED TV", 999.0, "Smart TV with Quantum Dot display", "television", 4.7, "Croma", 5,List.of("/products/SP_image8.jpeg")),
				    new Product(null, "Canon EOS 90D", 1099.0, "Professional DSLR with 32.5MP APS-C sensor", "camera", 4.8, "Amazon", 4,List.of("/products/SP_image9.jpeg"))
				);
			productRepository.saveAll(demoProducts);
			System.out.print("Seeded Demo Products");
		}
		else {
			System.out.print("Products already Exists! Skipping Seed");
		}
	}
}	

