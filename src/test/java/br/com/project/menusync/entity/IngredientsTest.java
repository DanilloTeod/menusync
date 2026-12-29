package br.com.project.menusync.entity;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest

public class IngredientsTest {

    @Test
    void shouldCreateIngredient() {
        Ingredient sud = new Ingredient(1, "Hamburguer", true);

        assertEquals(1, sud.getId());
        assertEquals("Hamburguer", sud.getName());
    }

    @Test
    void shouldRejectBlankNameIngredient() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient(23, "", false));
    }

    @Test
    void shouldRejectNullNameIngredient() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient(23, null, false));
    }

    @Test
    void shouldRejectOnlySpacesNameIngredient() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient(23, "   ", false));
    }


}
