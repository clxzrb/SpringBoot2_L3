package com.edu.seiryo.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
	@PostMapping("/user/login")    
	public String login(@RequestParam("username") String username,@RequestParam("password") String password,Model model, HttpSession session) {
		if ("admin".equals(username) && "123456".equals(password)){
			//登录成功！将用户信息放入session
			session.setAttribute("loginUser",username);
			 //跳转到首页
			return "dashboard";
		}else {
		//登录失败！存放错误信息
		model.addAttribute("msg","用户名密码错误");
		return "index";
		}
	}
	//退出登录
	@GetMapping("/user/logout")
	public String logout(HttpSession session){
		session.invalidate();
		return "index";
	}
}
