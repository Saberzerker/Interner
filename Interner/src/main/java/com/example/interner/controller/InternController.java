package com.example.interner.controller;

import com.example.interner.model.Intern;
import com. example.interner.service.InternService;
import org.springframework.beans.factory.annotation. Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interns")
public class InternController
{
    @Autowired
    private InternService internService;  // ✅ Using Service instead of Repository

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Intern> createIntern(@RequestBody Intern intern)
    {
        Intern savedIntern = internService.createIntern(intern);
        return new ResponseEntity<>(savedIntern, HttpStatus.CREATED);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'TEAM', 'INTERN')")
    public ResponseEntity<List<Intern>> getAllInterns()
    {
        List<Intern> interns = internService.getAllInterns();
        return ResponseEntity.ok(interns);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'TEAM', 'INTERN')")
    public ResponseEntity<Intern> getInternById(@PathVariable Long id)
    {
        return internService.getInternById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'TEAM', 'INTERN')")
    public ResponseEntity<Intern> getInternByEmail(@PathVariable String email)
    {
        return internService.getInternByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity. notFound().build());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Intern> updateIntern(@PathVariable Long id, @RequestBody Intern internDetails)
    {
        return internService. updateIntern(id, internDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<Void> deleteIntern(@PathVariable Long id)
    {
        if (internService.deleteIntern(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/count")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<Long> countInterns()
    {
        return ResponseEntity.ok(internService.countInterns());
    }
}