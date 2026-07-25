package praktikum;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {
    Burger burger;

    @Mock
    Bun bun;

    @Mock
    Ingredient ingredient;

    @Before
    public void setBurger() {
        burger = new Burger();
    }

    @Test
    public void checkSetBuns() {
        burger.setBuns(bun);
        Assert.assertEquals(bun, burger.bun);
    }

    @Test
    public void checkAddIngredient() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Wooster", 1.01f);
        burger.addIngredient(ingredient);
        Assert.assertEquals(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void checkRemoveIngredient() {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "Ham", 3.99f);
        burger.addIngredient(ingredient);
        burger.removeIngredient(0);
        Assert.assertEquals(0, burger.ingredients.size());
    }

    @Test
    public void checkMoveIngredient() {
        Ingredient ingredient1 = new Ingredient(IngredientType.FILLING, "Ham1", 1.00f);
        Ingredient ingredient2 = new Ingredient(IngredientType.SAUCE, "Chili2", 2.00f);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);
        burger.moveIngredient(0, 1);
        Assert.assertEquals("Ham1", burger.ingredients.get(1).getName());
    }

    @Test
    public void checkGetPrice() {
        burger.setBuns(bun);
        burger.addIngredient(ingredient);
        Mockito.when(bun.getPrice()).thenReturn(100.00f);
        Mockito.when(ingredient.getPrice()).thenReturn(50.00f);
        Assert.assertEquals(250.00f, burger.getPrice(), 0.0f);
    }

    @Test
    public void checkGetReceipt() {
        burger.setBuns(bun);
        burger.addIngredient(ingredient);
        Mockito.when(bun.getName()).thenReturn("bun-test-name");
        Mockito.when(ingredient.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(ingredient.getName()).thenReturn("chili");
        Mockito.when(bun.getPrice()).thenReturn(100.00f);
        Mockito.when(ingredient.getPrice()).thenReturn(50.00f);
        String expectedResult = String.format("(==== %s ====)%n" + "= %s %s =%n" + "(==== %s ====)%n" + "%nPrice: %f%n",
                "bun-test-name", "sauce", "chili", "bun-test-name", 250.00f);
        Assert.assertEquals(expectedResult, burger.getReceipt());
    }

}
