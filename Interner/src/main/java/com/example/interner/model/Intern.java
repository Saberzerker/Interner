package com.example.interner.model;

import jakarta. persistence.*;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok. Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "interns")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Intern implements Serializable
{

    @Id
    @GeneratedValue(strategy = GenerationType. IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String email;

    private String department;

    private LocalDate startDate;
}
