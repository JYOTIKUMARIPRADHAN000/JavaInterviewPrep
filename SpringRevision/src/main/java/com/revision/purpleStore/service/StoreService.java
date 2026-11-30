package com.revision.purpleStore.service;

import java.util.List;

import com.revision.purpleStore.entity.StoreEntity;
import com.revision.purpleStore.exceptions.ProductNotFoundException;
import com.revision.purpleStore.request.StoreRequest;
import com.revision.purpleStore.response.StoreResponse;

public interface StoreService {
	StoreResponse addProduct(StoreRequest storeRequest);

	List<StoreResponse> getProducts();
	
	StoreResponse updateProduct(StoreRequest storeRequest,long id) throws ProductNotFoundException;
	
	String deleteProduct(long id) throws ProductNotFoundException;

}
