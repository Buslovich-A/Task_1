package praktikum;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class DatabaseTest {
    Database database;

    @Before
    public void setDatabase() {
        database = new Database();
    }
    @Test
    public void checkAvailableBunsNotEmpty() {
        Assert.assertEquals(3, database.availableBuns().size());
    }

    @Test
    public void checkAvailableIngredientsNotEmpty() {
        Assert.assertEquals(6, database.availableIngredients().size());
    }
}
