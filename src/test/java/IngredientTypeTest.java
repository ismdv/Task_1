import org.junit.jupiter.api.Test;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTypeTest {

    @Test
    void getNamesConstantTest() {
        assertAll(
                () -> assertEquals("SAUCE",IngredientType.SAUCE.name()),
                () -> assertEquals("FILLING", IngredientType.FILLING.name())
        );
    }


}
