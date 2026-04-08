package com.example.rest02.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.rest02.dto.LoginRequest;
import com.example.rest02.entity.Member;
import com.example.rest02.jwt.JwtUtil;
import com.example.rest02.repository.MemberRepository;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class LoginController {
	
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	private final MemberRepository memberRepository;
	
	@PostMapping("/login")
	public ResponseEntity<Map<String,String>> login(@RequestBody LoginRequest request,HttpServletResponse response){
		String username = request.getUsername();
		Member member = memberRepository.findByUsername(request.getUsername()).orElse(null);
		  if(member == null) {
		        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
		                .body(Map.of("message", "아이디가 없습니다!"));
		    }
		String role = member.getRole();
		if(!passwordEncoder.matches(request.getPassword(), member.getPassword())) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Oops! 아이디 또는 비밀번호가 틀렸어요."));
		}
		String token = jwtUtil.generateToken(username, role);
		response.setHeader("Authorization", "Bearer "+token);
		return ResponseEntity.ok(Map.of("message","로그인 성공!"+ role, "token", token));
	}
	
}
