package com.example.pokedex.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PokeApiResponseDTO {

    private Long id;
    private String name;
    private Sprites sprites;
    private List<AbilityWrapper> abilities;
   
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
    public Sprites getSprites() {
        return sprites;
    }
    public void setSprites(Sprites sprites) {
        this.sprites = sprites;
    }
    public List<AbilityWrapper> getAbilities() {
        return abilities;
    }
    public void setAbilities(List<AbilityWrapper> abilities) {
        this.abilities = abilities;
    }

    

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Sprites{
        @JsonProperty("front_default")
        private String frontDefault;

        public String getFrontDefault() {
            return frontDefault;
        }

        public void setFrontDefault(String frontDefault) {
            this.frontDefault = frontDefault;
        }

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AbilityWrapper{
        private AbilityInfo ability;
        private boolean is_hidden;
        private int slot;
        public AbilityInfo getAbility() {
            return ability;
        }
        public void setAbility(AbilityInfo ability) {
            this.ability = ability;
        }
        public boolean isIs_hidden() {
            return is_hidden;
        }
        public void setIs_hidden(boolean is_hidden) {
            this.is_hidden = is_hidden;
        }
        public int getSlot() {
            return slot;
        }
        public void setSlot(int slot) {
            this.slot = slot;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AbilityInfo{
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        
    }
    

}
