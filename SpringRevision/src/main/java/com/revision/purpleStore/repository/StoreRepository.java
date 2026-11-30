package com.revision.purpleStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revision.purpleStore.entity.StoreEntity;

public interface StoreRepository extends JpaRepository<StoreEntity,Long> {

}
