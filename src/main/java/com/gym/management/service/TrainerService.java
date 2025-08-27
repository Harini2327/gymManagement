package com.gym.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gym.management.model.Trainer;
import com.gym.management.repository.TrainerRepository;

@Service
public class TrainerService {
	private final TrainerRepository repository;

    public TrainerService(TrainerRepository repository) {
        this.repository = repository;
    }

    public List<Trainer> getAllTrainers() {
        return repository.findAll();
    }

    public Optional<Trainer> getTrainerById(Long id) {
        return repository.findById(id);
    }

    public Trainer saveTrainer(Trainer trainer) {
        return repository.save(trainer);
    }

    public void deleteTrainer(Long id) {
        repository.deleteById(id);
    }
    public Trainer updateTrainer(Long id, Trainer updatedTrainer) {
    	Trainer existingTrainer =repository.findById(id).get();
           
                existingTrainer.setName(updatedTrainer.getName());
                existingTrainer.setExpertise(updatedTrainer.getExpertise());
                existingTrainer.setExperienceYears(updatedTrainer.getExperienceYears());
               
                return repository.save(existingTrainer);
            
    }
}
