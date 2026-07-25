package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientTest {

    private final IngredientType ingredientType;
    private final String name;
    private final float price;

    public IngredientTest (IngredientType ingredientType, String name, float price) {
        this.ingredientType = ingredientType;
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getTestData() {
        return Arrays.asList(new Object[][] {
                {IngredientType.SAUCE, "Wooster", 1.01f},
                {IngredientType.FILLING, "Ham", 3.99f},
        });
    }

    @Test
    public void getNameReturnName() {
        Ingredient ingredient = new Ingredient(ingredientType, name, price);
        String actual = ingredient.getName();
        assertEquals(name, actual);
    }

    @Test
    public void getPriceReturnPrice() {
        Ingredient ingredient = new Ingredient(ingredientType, name, price);
        float actual = ingredient.getPrice();
        assertEquals(price, actual, 0.0f);
    }

    @Test
    public void getTypeReturnType() {
        Ingredient ingredient = new Ingredient(ingredientType, name, price);
        IngredientType actual = ingredient.getType();
        assertEquals(ingredientType, actual);
    }
}