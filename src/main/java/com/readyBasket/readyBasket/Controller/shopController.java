package com.readyBasket.readyBasket.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.readyBasket.readyBasket.Entity.Items;
import com.readyBasket.readyBasket.service.ItemService;

@RestController
@RequestMapping("/api/readyBasket")
public class shopController {
	
	@Autowired
	public ItemService itemService;
	
	@PostMapping("/addItem")
	public Items createItems(@RequestBody Items item) {
		return itemService.createItem(item);	
		
	}

}
