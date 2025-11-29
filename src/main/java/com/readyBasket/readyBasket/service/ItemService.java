package com.readyBasket.readyBasket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.readyBasket.readyBasket.Entity.Items;
import com.readyBasket.readyBasket.repository.itemsRepository;

@Service
public class ItemService {
	
	@Autowired
	public itemsRepository itemRepo;
	
	public Items createItem(Items item) {
		return itemRepo.save(item);
		
	}

}
