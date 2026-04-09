package com.example.rest02.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/member")
public class MemberController {
	
	@GetMapping("/mypage")
	public ResponseEntity<Map<String, String>> mypage(HttpServletRequest request){
		
		String username = (String)request.getAttribute("username");
		String role = (String)request.getAttribute("role");
		
		if(!"ROLE_MEMBER".equals(role) && !"ROLE_ADMIN".equals(role)) {
		    return ResponseEntity.status(HttpStatus.FORBIDDEN)
		            .body(Map.of("message", "멤버만 접근 가능"));
		}
		
		return ResponseEntity.ok(Map.of("message",username+"님의 memberPage"));
	}
	
}
