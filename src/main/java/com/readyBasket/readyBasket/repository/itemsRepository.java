package com.readyBasket.readyBasket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.readyBasket.readyBasket.Entity.Items;

@Repository
public interface itemsRepository extends JpaRepository<Items, Integer>{
	
	

}
