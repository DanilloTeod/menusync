package br.com.project.menusync.database.repository;

import br.com.project.menusync.entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

    boolean existsByNameIgnoreCase(String name); // existe algum? ...
    Optional<Ingredient> findByNameIgnoreCase(String name); // busca pelo nome, retorna o valor ou NULL.

}