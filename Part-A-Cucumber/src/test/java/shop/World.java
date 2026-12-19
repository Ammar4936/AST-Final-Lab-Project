package shop;

public class World {

    public Cart cart;
    public Exception caughtException;

    public void reset() {
        cart = new Cart();
        caughtException = null;
    }

    public void cleanup() {

        if (cart != null) {
            cart.clear();
        }

        cart = null;
        caughtException = null;
    }
}