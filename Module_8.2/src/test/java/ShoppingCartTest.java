import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShoppingCartTest {
    ShoppingCart cart = new ShoppingCart();

    @Test
    public void testAddItem(){
        ShoppingCart cart = new ShoppingCart();


        cart.addItem("apple", 1.0);

        cart.addItem("banana", 4.0);

        assertEquals(2,cart.getItemCount());

    }
    @Test
    public void testRemoveItem(){
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("apple", 1.0);

        cart.addItem("banana", 4.0);

        cart.removeItem("apple");

        assertEquals(1,cart.getItemCount());
    }
    @Test
    public void testCalculateTotal(){
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("apple", 1.0);

        cart.addItem("orange", 3.0);

        cart.addItem("banana", 4.0);

        assertEquals(8.0,cart.calculateTotal());

    }
}
