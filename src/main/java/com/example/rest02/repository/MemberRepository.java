package com.example.rest02.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rest02.entity.Member;

public interface MemberRepository extends JpaRepository<Member,Long>{
	Optional<Member> findByUsername(String username);
}
