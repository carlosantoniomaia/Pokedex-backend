package com.example.pokedex.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pokedex.model.Pokemons;

public interface PokemonRepository extends JpaRepository<Pokemons, Long> {
        
}
