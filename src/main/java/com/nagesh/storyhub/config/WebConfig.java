package com.nagesh.storyhub.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	private final RateLimitInterceptor rateLimitInterceptor;

	public WebConfig(RateLimitInterceptor rateLimitInterceptor) {
		this.rateLimitInterceptor = rateLimitInterceptor;
	}

	@Override
	public void addInterceptors(InterceptorRegistry registry) {

		registry.addInterceptor(rateLimitInterceptor).addPathPatterns("/api/**");
	}
	 @Override
	    public void addResourceHandlers(ResourceHandlerRegistry registry) {

	        registry
	            .addResourceHandler("/uploads/**")
	            .addResourceLocations("file:uploads/");
	    }
}
