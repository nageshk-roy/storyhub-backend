package com.nagesh.storyhub.config;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

	private static final int MAX_REQUESTS = 100;
	private static final long TIME_WINDOW = 60 * 1000;

	private final Map<String, RequestInfo> requestCounts = new ConcurrentHashMap<>();

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {

		String ip = request.getRemoteAddr();

		RequestInfo info = requestCounts.getOrDefault(ip, new RequestInfo());

		long currentTime = System.currentTimeMillis();

		if (currentTime - info.startTime > TIME_WINDOW) {
			info.startTime = currentTime;
			info.count = 0;
		}

		info.count++;

		requestCounts.put(ip, info);

		if (info.count > MAX_REQUESTS) {
			response.setStatus(429);
			response.getWriter().write("Too many requests");
			return false;
		}

		return true;
	}

	static class RequestInfo {
		long startTime = System.currentTimeMillis();
		int count = 0;
	}
}