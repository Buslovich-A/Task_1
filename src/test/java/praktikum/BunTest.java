package praktikum;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

@RunWith(Parameterized.class)
public class BunTest {

    private final String name;
    private final float price;

    public BunTest(String name, float price){
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters
    public static Object[][] bunTestData() {
        return new Object[][] {
                {"TestName", 2.5f},
                {"", 2.5f},
                {null, 2.5f},
                {"Too Long Stellar Burger Bun Name With Spaces For Testing Border Values ", 2.5f},
                {"SpecialName!@#$%^&*()[]-=+?{}`~", 2.5f},
                {"Кириличская Булка", 2.5f},
                {"TestName", 2.5f},
                {"TestName", -2.5f},
                {"TestName", 0.0f},
                {"TestName", 0.0001f},
                {"TestName", Float.MAX_VALUE}
        };
    }

    @Test
    public void getNameReturnsCorrectValue() {
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName());
    }

    @Test
    public void getPriceReturnsCorrectValue() {
        Bun bun = new Bun(name, price);
        assertEquals(price, bun.getPrice(), 0.0f);
    }
}