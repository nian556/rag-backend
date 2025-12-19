package com.ai.ragbot.rag_backend.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class TestController {
	
	@RequestMapping("/test")
	public String requestMethodName(@RequestParam(required=false) String param) {
		System.out.println("test1-1");
		return "test1";
	}


}
