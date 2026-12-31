package br.com.project.menusync.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateIngredientDTO {
    @NotBlank(message = "Name must not be blank.")
    private String name;
    @NotNull(message = "Available must be informed.")
    private Boolean available;
}
