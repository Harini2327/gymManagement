package com.gym.management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.gym.management.model.Member;
import com.gym.management.service.MemberService;

@Controller
@RequestMapping("/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    // List all members
    @GetMapping
    public String listMembers(Model model) {
        model.addAttribute("members", service.getAllMembers());
        return "members";
    }
    // Show add form
    @GetMapping("/new")
    public String addMemberForm(Model model) {
        model.addAttribute("member", new Member());
        return "add_member";
    }

    // Save new member
    @PostMapping
    public String saveMember(@ModelAttribute("member") Member member) {
        service.saveMember(member);
        return "redirect:/members";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String editMemberForm(@PathVariable Long id, Model model) {
        Member member = service.getMemberById(id);
        if (member == null) {
            return "redirect:/members";
        }
        model.addAttribute("member", member);
        return "edit_member";
    }

    // Update member
    @PostMapping("/update/{id}")
    public String updateMember(@PathVariable Long id, @ModelAttribute("member") Member updatedMember) {
        service.updateMember(id, updatedMember);
        return "redirect:/members";
    }

    // Delete member
    @GetMapping("/delete/{id}")
    public String deleteMember(@PathVariable Long id) {
        service.deleteMember(id);
        return "redirect:/members";
    }
}
