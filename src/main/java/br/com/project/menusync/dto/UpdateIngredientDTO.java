package br.com.project.menusync.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateIngredientDTO {
    @NotNull(message = "Available must be informed.")
    private Boolean available;
}
