package com.gym.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gym.management.model.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
	
	
}
