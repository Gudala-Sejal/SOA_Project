package com.recruitment.applicationservice.service;

import com.recruitment.applicationservice.entity.Application;
import com.recruitment.applicationservice.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository repository;

    public ApplicationServiceImpl(ApplicationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Application create(Application application) {
        return repository.save(application);
    }

    @Override
    public Application getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Application not found: " + id));
    }

    @Override
    public List<Application> list() {
        return repository.findAll();
    }

    @Override
    public Application update(Long id, Application changes) {
        Application existing = getById(id);
        if (changes.getJobId() != null) existing.setJobId(changes.getJobId());
        if (changes.getCandidateId() != null) existing.setCandidateId(changes.getCandidateId());
        if (changes.getResumeLink() != null) existing.setResumeLink(changes.getResumeLink());
        if (changes.getStatus() != null) existing.setStatus(changes.getStatus());
        return repository.save(existing);
    }
}
