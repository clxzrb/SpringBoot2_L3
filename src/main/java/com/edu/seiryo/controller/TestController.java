package com.edu.seiryo.controller;

import java.util.Arrays;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class TestController {
	@RequestMapping("/test1")
	public String test1(){
		//classpath:/templates/test.html
		return "test";
	}
	
	@RequestMapping("/test2")
	public String test2(Model model){
		//存入数据
		model.addAttribute("msg","Hello,Thymeleaf");
		//classpath:/templates/test.html
		return "test";
	}
	
	@RequestMapping("/test3")
	public String test3(Map<String,Object> map){
		//存入数据
		map.put("msg","<h1>Hello</h1>");
		map.put("users", Arrays.asList("张三","李四"));
		//classpath:/templates/test.html
		return "test";
	}
}
