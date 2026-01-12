package com.example.interner.service;

import com.example.interner.model.Intern;
import com.example.interner.repository.InternRepository;
import org.hibernate.annotations.Cache;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org. springframework.cache.annotation.CachePut;
import org. springframework.cache.annotation.Cacheable;

import java.util.List;
import java.util.Optional;


@Service
@Transactional
public class InternService
{
    @Autowired
    private InternRepository internRepository;

    @CacheEvict(value = "allInterns", allEntries = true)
    public Intern createIntern(Intern intern)
    {
        return internRepository.save(intern);
    }

    @Cacheable(value = "allInterns")
    public List<Intern> getAllInterns()
    {
        return internRepository.findAll();
    }

    @Cacheable(value = "interns", key = "#id")
    public Optional<Intern> getInternById(Long id)
    {
        return internRepository.findById(id);
    }

    @Cacheable(value = "interns", key= "#email")
    public Optional<Intern> getInternByEmail(String email)
    {
        return internRepository.findByEmail(email);
    }

    @CachePut(value = "interns", key = "#id")
    @CacheEvict(value = "allInterns", allEntries = true)
    public Optional<Intern> updateIntern(Long id, Intern internDetails)
    {
        return internRepository.findById(id) .map(intern ->
        {
            intern.setFirstName(internDetails.getFirstName());
            intern.setLastName(internDetails.getLastName());
            intern.setEmail(internDetails.getEmail());
            intern.setDepartment(internDetails.getDepartment());
            intern.setStartDate(internDetails.getStartDate());
            return internRepository.save(intern);
        });
    }

    @CacheEvict(value = {"interns", "allInterns"}, allEntries = true)
    public boolean deleteIntern(Long id)
    {
        return internRepository.findById(id).map(intern ->{
            internRepository.delete(intern);
            return true;
        }).orElse(false);
    }

    public long countInterns()
    {
        return internRepository.count();
    }

    public boolean existsById(Long id)
    {
        return internRepository.existsById(id);
    }
}
