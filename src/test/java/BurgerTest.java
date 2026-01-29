
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {


    @Mock
    private Bun bun;

    @Mock
    private Ingredient ingredient1;

    @Mock
    private Ingredient ingredient2;

    @Test
    void setBunsTest() {
        Burger burger = new Burger();
        burger.setBuns(bun);
        assertEquals(burger.bun, bun);
    }

    @Test
    void addIngredientToListTest() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient1);
        assertTrue(burger.ingredients.size() == 1);
    }

    @Test
    void removeIngredientFromListTest() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient1);
        burger.removeIngredient(0);
        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    void moveIngredientListTest() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);
        burger.moveIngredient(0, 1);
        assertTrue(burger.ingredients.get(0).equals(ingredient2));
    }

    @ParameterizedTest
    @MethodSource("priceData")
    void getPriceTest(float bunPrice, List<Ingredient> ingredients, float expectedPrice) {
        when(bun.getPrice()).thenReturn(bunPrice);
        Burger burger = new Burger();
        burger.setBuns(bun);
        for (Ingredient ingredient: ingredients){
            burger.addIngredient(ingredient);
        }
        float actualPrice = burger.getPrice();
        assertEquals(actualPrice, expectedPrice);
    }
    @Test
    void getReceipt_ShouldIncludeAllData() {
        when(ingredient1.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredient1.getName()).thenReturn("Кетчуп");
        when(ingredient1.getPrice()).thenReturn(1.0F);
        when(ingredient2.getType()).thenReturn(IngredientType.FILLING);
        when(ingredient2.getName()).thenReturn("Котлета");
        when(ingredient2.getPrice()).thenReturn(2.0F);
        when(bun.getName()).thenReturn("Булочка");
        when(bun.getPrice()).thenReturn(1.0f);
        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);
        String receipt = burger.getReceipt();
        System.out.println(receipt);
        assertTrue(receipt.contains("(==== Булочка ====)"));
        assertTrue(receipt.contains("= sauce Кетчуп ="));
        assertTrue(receipt.contains("= filling Котлета ="));
        assertTrue(receipt.contains("(==== Булочка ====)"));
        assertTrue(receipt.contains("Price: 5,000000"));

    }




    private static Ingredient mockIngredient() {
        Ingredient ingredient = mock(Ingredient.class);
        when(ingredient.getPrice()).thenReturn(1.0f);
        return ingredient;
    }
    public static Stream<Arguments> priceData() {
        return Stream.of(
                Arguments.of(4, List.of(), 8),
                Arguments.of(3, List.of(mockIngredient()), 7),
                Arguments.of(4,List.of(mockIngredient(),mockIngredient()), 10)
        );
    }

}
