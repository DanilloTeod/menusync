package br.com.project.menusync.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateIngredientDTO {
    private String name;
    private boolean available;
}
