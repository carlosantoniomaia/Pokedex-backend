package com.example.pokedex.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pokedex.model.Ability;

public interface AbilityRepository extends JpaRepository<Ability, Long>{
    
}
