package com.example.ingredient.service;


import com.example.ingredient.entity.Ingredient;
import org.springframework.stereotype.Service;
import com.example.ingredient.repository.IngredientRepository;

import java.util.List;
import java.util.Optional;

@Service
public class IngredientService {
    private IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository){
        this.ingredientRepository = ingredientRepository;
    }

    public List<Ingredient> getAllIngredient(){
        return ingredientRepository.findAll();
    }

    public Ingredient getIngredientById(Integer id){
        Optional<Ingredient> ingredientOptional = ingredientRepository.findById(id);
        return ingredientOptional.orElse(null);
    }
}
