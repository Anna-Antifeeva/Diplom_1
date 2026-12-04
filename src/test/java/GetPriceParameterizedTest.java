import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;


@RunWith(Parameterized.class)

public class GetPriceParameterizedTest {

    private final float bunPrice;
    private final float ingredientPrice;
    private final float expectedPrice;

    public GetPriceParameterizedTest(float bunPrice, float ingredientPrice, float expectedPrice) {
        this.bunPrice = bunPrice;
        this.ingredientPrice = ingredientPrice;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters

    public static Object[][] data() {
        return new Object[][] {
                {100f, 200f, 400f},
                {0f, 0f, 0f},
                {100.0f, 500.0f, 700.0f}
        };
    }

    @Test

    public void checkGetPrice() {

    Bun bun = new Bun("white bun", bunPrice);
    Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "sour cream", ingredientPrice);

    Burger burger = new Burger();
    burger.setBuns(bun);
    burger.addIngredient(ingredient);

    Assert.assertEquals(expectedPrice, burger.getPrice(), 0);

    }
}
