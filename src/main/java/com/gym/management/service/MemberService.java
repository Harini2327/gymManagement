package com.gym.management.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.gym.management.model.Member;
import com.gym.management.repository.MemberRepository;

@Service
public class MemberService {
	private final MemberRepository repository;

	public MemberService(MemberRepository repository) {
		this.repository = repository;
	}

	public List<Member> getAllMembers() {
		return repository.findAll();
	}

	public Member saveMember(Member member) {
		return repository.save(member);
	}

	public void deleteMember(Long id) {
		repository.deleteById(id);
	}

	public Member getMemberById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Member updateMember(Long id, Member updatedMember) {
		Member existingMember = repository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Member not found: " + id));

		existingMember.setName(updatedMember.getName());
		existingMember.setAge(updatedMember.getAge());
		existingMember.setGender(updatedMember.getGender());
		existingMember.setMembershipType(updatedMember.getMembershipType());
		existingMember.setContactNumber(updatedMember.getContactNumber());
		
		return repository.save(existingMember);
	}

}
