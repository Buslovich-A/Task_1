package praktikum;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class BunTest {
    Bun bun;

    @Before
    public void setBun() {
        bun = new Bun("TestName", 2.5f);
    }

    @Test
    public void getNameReturnName() {
        String expectedResult = "TestName";
        String actualResult = bun.getName();
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void getPriceReturnPrice() {
        float expectedResult = 2.5f;
        float actualResult = bun.getPrice();
        assertEquals(expectedResult, actualResult, 0.0f);
    }
}