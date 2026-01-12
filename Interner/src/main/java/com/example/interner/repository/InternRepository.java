package com.example.interner.repository;

import com.example.interner.model.Intern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InternRepository extends JpaRepository<Intern, Long>
{
    Optional<Intern> findByEmail(String email);
}
