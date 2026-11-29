package com.recruitment.recruitmentservice.service;

import com.recruitment.recruitmentservice.entity.Recruitment;
import com.recruitment.recruitmentservice.repository.RecruitmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class RecruitmentServiceImpl implements RecruitmentService {

    private final RecruitmentRepository repository;

    public RecruitmentServiceImpl(RecruitmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Recruitment create(Recruitment recruitment) {
        return repository.save(recruitment);
    }

    @Override
    public Recruitment getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Recruitment not found: " + id));
    }

    @Override
    public List<Recruitment> list() {
        return repository.findAll();
    }

    @Override
    public Recruitment update(Long id, Recruitment changes) {
        Recruitment existing = getById(id);
        if (changes.getApplicationId() != null) existing.setApplicationId(changes.getApplicationId());
        if (changes.getInterviewStatus() != null) existing.setInterviewStatus(changes.getInterviewStatus());
        if (changes.getFinalStatus() != null) existing.setFinalStatus(changes.getFinalStatus());
        return repository.save(existing);
    }
}
