package io.capgemini.SpringBootWithJPADemo.services;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.capgemini.SpringBootWithJPADemo.models.Product;
import io.capgemini.SpringBootWithJPADemo.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;

	public List<Product> getProducts() {

		return productRepository.findAll();
	}

	public Product addProduct(Product product) {
		return productRepository.save(product);
	}

	public Product deleteProduct(Product requestBody) {
		productRepository.delete(requestBody);
		return requestBody;
	}

	public Product deleteProductById(int productId) {
		Optional<Product> optionalProduct = productRepository.findById(productId);
		productRepository.deleteById(productId);
		return optionalProduct.orElse(new Product()); // (optionalProduct.get(), new Product());
	}

	public Product getProductById(int productId) {
		return productRepository.findById(productId).orElse(new Product());
	}

	public Product updateProduct(Product product) {
		return productRepository.save(product);
	}

	public Product updateProduct(int productId, Map<String, Object> productValues) {

		Optional<Product> optionalProduct = productRepository.findById(productId);
		if (optionalProduct == null || optionalProduct.get() == null) {
			throw new RuntimeException("Product doesn't exist");
		} else {

			Product dbProduct = optionalProduct.get();
//			dbProduct.setName((String) productValues.get("name"));// setName((String)productValues.get("name"));
//			dbProduct.setPrice((float) productValues.get("price"));// setName((String)productValues.get("name"));
//			dbProduct.setStock((int) productValues.get("stock"));// setName((String)productValues.get("name"));
			//
			productValues.forEach((k, v) -> {
				switch (k) {
				case "name" -> dbProduct.setName((String) v);
				case "price" -> dbProduct.setPrice(((Number) v).floatValue());
				case "stock" -> dbProduct.setStock((Integer) v);
				}
			});
			return productRepository.save(dbProduct);
		}
	}

	public Product getProductByName(String name) {
		return productRepository.findByName(name).get();
	}

}
