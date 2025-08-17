package com.example.pokedex.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "habilidades")
public class Ability {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private boolean isHidden;
    private int slot;

    @ManyToOne
    @JoinColumn(name = "pokemon_id")
    private Pokemons pokemons;

    public Ability(){}

    public Ability(Long id, String name, boolean isHidden, int slot){
        this.id = id;
        this.isHidden = isHidden;
        this.slot = slot;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isHidden() {
        return isHidden;
    }

    public void setHidden(boolean isHidden) {
        this.isHidden = isHidden;
    }

    public int getSlot() {
        return slot;
    }

    public void setSlot(int slot) {
        this.slot = slot;
    }

    public Pokemons getPokemons() {
        return pokemons;
    }

    public void setPokemons(Pokemons pokemons) {
        this.pokemons = pokemons;
    }

    
}
