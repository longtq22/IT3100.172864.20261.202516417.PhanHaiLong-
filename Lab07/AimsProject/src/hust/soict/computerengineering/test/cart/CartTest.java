package hust.soict.computerengineering.test.cart;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.exception.LimitExceededException;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;

public class CartTest {
	public static void main(String[] args) throws LimitExceededException {
        Cart cart = new Cart();
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        cart.addMedia(dvd1);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        cart.addMedia(dvd2);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Animation", "Aladin", 18.99f);
        cart.addMedia(dvd3);

        cart.print();
        cart.searchById(1);
        cart.searchByTitle("Star Wars");
        cart.searchByTitle("Not Exist");
    }
}