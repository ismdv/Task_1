import org.junit.jupiter.api.Test;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static model.IngredientData.NAME;
import static model.IngredientData.PRICE;
import static org.junit.jupiter.api.Assertions.*;

public class IngredientTest {

    @Test
    void getPriceNameTest() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, NAME, PRICE);
        assertAll(
                () -> assertEquals(NAME, ingredient.getName()),
                () -> assertEquals(PRICE, ingredient.getPrice())
        );
    }

    @Test
    void getTypeTest() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, NAME, PRICE);
        assertTrue(IngredientType.SAUCE.equals(ingredient.getType()));

    }

}
