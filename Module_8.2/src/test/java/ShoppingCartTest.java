import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShoppingCartTest {
    ShoppingCart cart = new ShoppingCart();

    @Test
    public void testAddItem(){

        cart.addItem("apple", 1.0);

        cart.addItem("banana", 4.0);

        assertEquals(2,cart.getItemCount());

    }
}
