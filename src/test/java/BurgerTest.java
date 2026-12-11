import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

@RunWith(MockitoJUnitRunner.class)

public class BurgerTest {

    @Mock
    Bun bun;

    @Mock
    Ingredient ingredient;

    @Mock
    Ingredient newIngredient;

    @Test
    public void checkSetBuns() {

        Burger burger = new Burger();
        burger.setBuns(bun);

        Assert.assertEquals(bun, burger.bun);
    }

    @Test

    public void checkAddIngredient() {
    Burger burger = new Burger();
    burger.addIngredient(ingredient);

    Assert.assertEquals(1, burger.ingredients.size());
    }

    @Test

    public void checkRemoveIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient);
        burger.removeIngredient(0);
        Assert.assertTrue(burger.ingredients.isEmpty());
    }

    @Test

    public void checkMoveIngredientNewIndex() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient);
        burger.addIngredient(newIngredient);
        burger.moveIngredient(0, 1);
        Assert.assertEquals(ingredient, burger.ingredients.get(1));
    }

    @Test

    public void checkIngredientRetainsIndexAfterBeingMoved() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient);
        burger.addIngredient(newIngredient);
        burger.moveIngredient(0, 1);
        Assert.assertEquals(newIngredient, burger.ingredients.get(0));
    }


    @Test

    public void checkGetReceipt() {

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        Mockito.when(bun.getName()).thenReturn("red bun");
        Mockito.when(bun.getPrice()).thenReturn(200f);
        Mockito.when(ingredient.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(ingredient.getName()).thenReturn("chili sauce");
        Mockito.when(ingredient.getPrice()).thenReturn(300f);

        String expected = String.format(
                "(==== red bun ====)%n" +
                        "= sauce chili sauce =%n" +
                        "(==== red bun ====)%n" +
                        "%nPrice: %f%n", 700f

        );

        Assert.assertEquals(expected, burger.getReceipt());


    }

}
