import org.junit.jupiter.api.Test;
import praktikum.Bun;

import static model.BunData.NAME;
import static model.BunData.PRICE;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class BunTest {

    @Test
    public void getNamePriceTest() {
        Bun bun = new Bun(NAME, PRICE);
        assertAll(
                () -> assertEquals(NAME, bun.getName()),
                () -> assertEquals(PRICE, bun.getPrice())
        );
    }


}

