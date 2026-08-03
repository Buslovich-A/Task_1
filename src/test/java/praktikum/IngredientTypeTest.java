package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientTypeTest {

    private final String enumType;
    private final IngredientType expectedType;

    public IngredientTypeTest(String enumType, IngredientType expectedType) {
        this.enumType = enumType;
        this.expectedType = expectedType;
    }

    @Parameterized.Parameters
    public static Object[][] ingredientTypeTestData() {
        return new Object[][] {
                {"SAUCE", IngredientType.SAUCE},
                {"FILLING", IngredientType.FILLING}
        };
    }

    @Test
    public void checkIngredientTypeValues() {
        assertEquals(expectedType, IngredientType.valueOf(enumType));
    }

}