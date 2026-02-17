package io.capgemini.SpringBootWithJPADemo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.capgemini.SpringBootWithJPADemo.models.Product;
import io.capgemini.SpringBootWithJPADemo.services.ProductService;

@RestController
@RequestMapping("/home")
public class ProductsController {

	@Autowired
	ProductService productService;

	@GetMapping("/get_product")
	public ResponseEntity<List<Product>> getProducts() {
		System.out.println(productService.getProducts());
		return new ResponseEntity<List<Product>>(productService.getProducts(), HttpStatus.OK);
	}

	@GetMapping("/get_product_by_name/{productName}")
	public ResponseEntity<Product> getProductByName(@PathVariable("productName") String name) {
		System.out.println(productService.getProductByName(name));
		return new ResponseEntity<Product>(productService.getProductByName(name), HttpStatus.OK);
	}

	@GetMapping("/get_product/{product_id}")
	public ResponseEntity<Product> getProducts(@PathVariable("product_id") int productId) {
		return new ResponseEntity<Product>(productService.getProductById(productId), HttpStatus.OK);
	}

	@PostMapping("/add_product")
	public ResponseEntity<Product> addProduct(@RequestBody Product product) {
//		System.out.println(productService.addProduct(requestBody));
		return new ResponseEntity<Product>(productService.addProduct(product), HttpStatus.CREATED);
	}

	@PutMapping("/update_product")
	public ResponseEntity<Product> updateProduct(@RequestBody Product product) {
		return new ResponseEntity<Product>(productService.updateProduct(product), HttpStatus.CREATED);
	}

	@PatchMapping("/patch_product/{product_id}")
	public ResponseEntity<Product> patchProduct(@PathVariable("product_id") int productId,
			@RequestBody Map<String, Object> productValues) {
		return new ResponseEntity<Product>(productService.updateProduct(productId, productValues), HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/delete_product")
	public ResponseEntity<Void> deleteProducts(@RequestBody Product requestBody) {
		productService.deleteProduct(requestBody);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping("/delete_product_by_id/{product_id}")
	public ResponseEntity<Product> deleteProductById(@PathVariable("product_id") int productId) {
		return new ResponseEntity<Product>(productService.deleteProductById(productId), HttpStatus.OK);
	}

	@DeleteMapping("/delete_product_by_id?{product_id}")
	public ResponseEntity<Product> deleteProductByQueryParamId(@RequestParam("product_id") int productId) {
		return new ResponseEntity<Product>(productService.deleteProductById(productId), HttpStatus.OK);
	}
}
