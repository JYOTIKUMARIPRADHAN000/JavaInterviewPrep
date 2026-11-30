package com.revision.purpleStore.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.revision.purpleStore.entity.StoreEntity;
import com.revision.purpleStore.exceptions.ProductNotFoundException;
import com.revision.purpleStore.repository.StoreRepository;
import com.revision.purpleStore.request.StoreRequest;
import com.revision.purpleStore.response.StoreResponse;
import com.revision.purpleStore.service.StoreService;

@Service
public class StoreServiceImpl implements StoreService {
	@Autowired
	StoreRepository storeRepository;

	@Override
	public StoreResponse addProduct(StoreRequest storeRequest) {
		StoreEntity reqEntity = new StoreEntity();
		reqEntity.setName(storeRequest.getName());
		reqEntity.setPrice(storeRequest.getPrice());
		reqEntity.setStatus("created");
		reqEntity.setNotified(true);

		reqEntity.setDescription(storeRequest.getDescription());

		StoreEntity resEntity = storeRepository.save(reqEntity);
		StoreResponse response = mapToResponse(resEntity);

		return response;
	}

	@Override
	public List<StoreResponse> getProducts() {
		List<StoreEntity> allProducts = storeRepository.findAll();
		return allProducts.stream().map(product -> mapToResponse(product)).collect(Collectors.toList());

	}

//	@Override
//	public StoreResponse updateProduct(StoreRequest storeRequest, long id) {
//		Optional<StoreEntity> entity = storeRepository.findById(id);
//		StoreEntity resultEntity = entity.get();
//
//		if (entity.isPresent()) {
//			resultEntity.setName(storeRequest.getName());
//			resultEntity.setPrice(storeRequest.getPrice());
//			resultEntity.setStatus("updated");
//			resultEntity.setDescription(storeRequest.getDescription());
//			resultEntity.setNotified(true);
//		}
//
//		StoreEntity resEntity = storeRepository.save(resultEntity);
//
//		StoreResponse response = mapToResponse(resEntity);
//		return response;
//	}
//	

	@Override
	public StoreResponse updateProduct(StoreRequest storeRequest, long id) throws ProductNotFoundException {
		StoreEntity resultEntity = storeRepository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("The product not found for this id"));
		resultEntity.setName(storeRequest.getName());
		resultEntity.setPrice(storeRequest.getPrice());
		resultEntity.setStatus("updated");
		resultEntity.setDescription(storeRequest.getDescription());
		resultEntity.setNotified(true);

		StoreEntity resEntity = storeRepository.save(resultEntity);

		StoreResponse response = mapToResponse(resEntity);
		return response;
	}

//	@Override
//	public String deleteProduct(long id) {
//		
//		Optional<StoreEntity> entity = storeRepository.findById(id);
//		
//		if(entity.isPresent()) {
//			storeRepository.deleteById(id);
//			return "deleted";
//		}else {
//			return "not found to delete";
//		}
//		
//	}

	@Override
	public String deleteProduct(long id) throws ProductNotFoundException {

		StoreEntity entity = storeRepository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Poduct with this id not found"));
		storeRepository.deleteById(entity.getId());
		return "deleted product";

	}

	private StoreResponse mapToResponse(StoreEntity entity) {
		StoreResponse response = new StoreResponse();
		response.setId(entity.getId());
		response.setName(entity.getName());
		response.setPrice(entity.getPrice());
		response.setStatus(entity.getStatus());
		response.setNotified(entity.isNotified());
		response.setDescription(entity.getDescription());
		return response;

	}
}
