package com.edu.seiryo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.edu.seiryo.interceptor.LoginHandlerInterceptor;

@Configuration
public class MyMvcConfig implements WebMvcConfigurer {
	@Override
	public void addViewControllers(ViewControllerRegistry registry) {
		// 浏览器发送/t，就会跳转到test页面；
		registry.addViewController("/t").setViewName("test");
		registry.addViewController("/").setViewName("index");
		registry.addViewController("/index.html").setViewName("index");
	}
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		// 注册拦截器，及拦截请求和要剔除哪些请求!
		// 我们还需要过滤静态资源文件，否则样式显示不出来
		registry.addInterceptor(new LoginHandlerInterceptor())
		.addPathPatterns("/**")
		.excludePathPatterns("/index.html","/","/user/login","/asserts/**");
	}

}
