package praktikum;

import org.junit.Assert;
import org.junit.Test;

public class IngredientTypeTest {

    @Test
    public void checkIngredientTypeValues() {
        String sauce = "SAUCE";
        String filling = "FILLING";
        Assert.assertEquals( IngredientType.SAUCE, IngredientType.valueOf(sauce));
        Assert.assertEquals( IngredientType.FILLING, IngredientType.valueOf(filling));
    }
}
