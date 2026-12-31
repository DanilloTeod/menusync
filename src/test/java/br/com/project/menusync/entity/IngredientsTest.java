package br.com.project.menusync.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IngredientsTest {

    @Test
    void shouldCreateIngredient() {
        Ingredient sud = new Ingredient("Hamburguer", true);

        assertNull(sud.getId());
        assertEquals("Hamburguer", sud.getName());
        assertTrue(sud.isAvailable());
    }

    @Test
    void shouldRejectBlankNameIngredient() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient("", false));
    }

    @Test
    void shouldRejectNullNameIngredient() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient(null, false));
    }

    @Test
    void shouldRejectOnlySpacesNameIngredient() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient("   ", false));
    }


}
