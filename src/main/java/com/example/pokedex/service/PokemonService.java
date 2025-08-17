package com.example.pokedex.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.pokedex.DTO.PokeApiResponseDTO;
import com.example.pokedex.DTO.PokeApiResponseDTO.AbilityWrapper;
import com.example.pokedex.model.Ability;
import com.example.pokedex.model.Pokemons;
import com.example.pokedex.repository.PokemonRepository;

@Service
public class PokemonService {
    
    private final RestTemplate restTemplate;
    private final PokemonRepository pokemonRepository;

    public PokemonService(RestTemplate restTemplate, PokemonRepository pokemonRepository){
        this.pokemonRepository = pokemonRepository;
        this.restTemplate = restTemplate;
    }

    public Pokemons buscarESalvarPokemon(String name){
        String url = "https://pokeapi.co/api/v2/pokemon/" + name.toLowerCase();

        PokeApiResponseDTO dto = restTemplate.getForObject(url, PokeApiResponseDTO.class);

        if(dto == null){
            throw new RuntimeException("Pokemon não encontrado na API");
        }

        Pokemons pokemons = new Pokemons();
        pokemons.setName(dto.getName());
        pokemons.setImageUrl(dto.getSprites().getFrontDefault());

        List<Ability> habilidades = new ArrayList<>();
        if (dto.getAbilities() != null) {
            for(AbilityWrapper wrapper : dto.getAbilities()){
                Ability habilidade = new Ability();
                habilidade.setName(wrapper.getAbility().getName());
                habilidade.setHidden(wrapper.isIs_hidden());
                habilidade.setSlot(wrapper.getSlot());
                habilidade.setPokemons(pokemons);

                habilidades.add(habilidade);
            }
        }
        
        pokemons.setAbilities(habilidades);

        return pokemonRepository.save(pokemons);
    }

}
