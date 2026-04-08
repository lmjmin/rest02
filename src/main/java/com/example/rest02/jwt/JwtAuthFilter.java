package com.example.rest02.jwt;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter{
	
	private final JwtUtil jwtUtil;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String header = request.getHeader("Authorization");
		String uri = request.getRequestURI();
		
		if(!uri.startsWith("/api/")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		if(header == null || !header.startsWith("Bearer ")) {
		    sendError(response, "토큰이 없습니다.");
		    return;
		}
		String token = header.substring(7);
		
		String username = jwtUtil.getUsername(token);
		String role = jwtUtil.getRole(token);

		request.setAttribute("username", username);
		request.setAttribute("role", role);
		
		if(!jwtUtil.isValid(token)) {
		    sendError(response, "토큰이 유효하지 않습니다.");
		    return;
		}
		filterChain.doFilter(request, response);
	}
	
	private void sendError(HttpServletResponse response, String message) throws IOException{
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json;charset=UTF-8");
		response.getWriter().write("{\"message\": \""+message+"}\"");
	}
	
}
