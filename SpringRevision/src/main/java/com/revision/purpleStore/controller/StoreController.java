package com.revision.purpleStore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.revision.purpleStore.entity.StoreEntity;
import com.revision.purpleStore.exceptions.ProductNotFoundException;
import com.revision.purpleStore.request.StoreRequest;
import com.revision.purpleStore.response.StoreResponse;
import com.revision.purpleStore.service.StoreService;

/*
 * pagination
 * redis
 * transaction commit rollback
 * n+1
 */



@RestController
@RequestMapping("store")
public class StoreController {

	@Autowired
	StoreService storeService;

	@PostMapping("/create")
	public ResponseEntity<StoreResponse> addProduct(@RequestBody StoreRequest storeRequest) {
		StoreResponse response = storeService.addProduct(storeRequest);
		return ResponseEntity.status(201).body(response);
	}

	@GetMapping("/products")
	public ResponseEntity<List<StoreResponse>> getProducts() {
		List<StoreResponse> response = storeService.getProducts();
		return ResponseEntity.status(201).body(response);
	}

	@PutMapping("/{id}/product")
	public ResponseEntity<StoreResponse> updateProduct(@RequestBody StoreRequest storeRequest, @PathVariable long id) throws ProductNotFoundException {
		StoreResponse response = storeService.updateProduct(storeRequest, id);
		return ResponseEntity.status(200).body(response);
	}
	
	@DeleteMapping("/{id}/delete")
	public ResponseEntity<String> deleteProduct(@PathVariable long id) throws ProductNotFoundException{
		String entityDlt = storeService.deleteProduct(id);
		return ResponseEntity.status(200).body(entityDlt);
	}
 }
