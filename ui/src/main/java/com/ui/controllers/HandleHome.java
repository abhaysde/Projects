package com.ui.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

import com.ui.model.Product;

@Controller
@RequestMapping("/home")
public class HandleHome {
	@Autowired
	private RestTemplate restTemplate;

	private final String productURL = "http://localhost:9090/product";
	private final String checkoutURL = "http://localhost:9093/checkout";

	@GetMapping("/products")
	public List<Product> getAllProductsByAccountId() {
		ResponseEntity<Product[]> response = restTemplate.getForEntity(productURL, Product[].class);
		return Arrays.asList(response.getBody());
	}

	@GetMapping
	public String home() {
		return "/pages/index";
	}

}
