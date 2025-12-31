package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.ent.MaterialEnt;

public interface MaterialsJpaRepo extends JpaRepository<MaterialEnt, Long> {}
