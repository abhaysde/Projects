package com.frontent.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RequestHandler {

	@GetMapping(value = { "/home", "/" })
	public String home() {
		return "/school/index";
	}
}
