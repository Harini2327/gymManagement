package com.gym.management.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.gym.management.model.Trainer;
import com.gym.management.service.TrainerService;

@Controller
@RequestMapping("/trainers")
public class TrainerController {
	private final TrainerService service;

    public TrainerController(TrainerService service) {
        this.service = service;
    }
    
	@GetMapping
	 public String getAllTrainers(Model model) {
        List<Trainer> trainers = service.getAllTrainers();
        model.addAttribute("trainers", trainers);
        return "trainers";
	}
	
	@GetMapping("/new")
	public String showAddForm(Model model) {
        model.addAttribute("trainer", new Trainer());
        return "add_trainer";
    }
	
	@PostMapping
	public String saveTrainer(@ModelAttribute Trainer trainer) {
        service.saveTrainer(trainer);
        return "redirect:/trainers";
    }
	
	@GetMapping("/api")
	@ResponseBody
	public List<Trainer> getTrainersApi() {
        return service.getAllTrainers();
    }
	//Edit Page
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable Long id, Model model) {
	    Trainer trainer = service.getTrainerById(id)
	    		.orElseThrow(() -> new RuntimeException("Trainer not found: " +id));
	    model.addAttribute("trainer", trainer);
	    return "edit_trainer"; // Create this Thymeleaf template
	}
    // Update from form submit
	@PostMapping("/update/{id}")
	public String updateTrainerForm(@PathVariable Long id, @ModelAttribute Trainer trainer) {
	    service.updateTrainer(id, trainer);
	    return "redirect:/trainers";
	}
	//Delete for API clients
	@DeleteMapping("/{id}")
	@ResponseBody
	public String deleteTrainerApi(@PathVariable Long id) {
		service.deleteTrainer(id);
		return "deleted";
}
	// DELETE for your HTML link
    @GetMapping("/delete/{id}")
    public String deleteTrainer(@PathVariable Long id) {
        service.deleteTrainer(id);
        return "redirect:/trainers";
    }
}
