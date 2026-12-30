package hust.soict.computerengineering.aims.cart;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import hust.soict.computerengineering.aims.exception.LimitExceededException;
import java.util.ArrayList;
import java.util.Collections;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;

public class Cart {
	public static final int MAX_NUMBERS_ORDERED = 20;
	private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

	public ObservableList<Media> getItemsOrdered() {
	    return itemsOrdered;
	}

	public void addMedia(Media media) throws LimitExceededException {
	    if (itemsOrdered.size() < MAX_NUMBERS_ORDERED) {
	        itemsOrdered.add(media);
	    } else {
	        throw new LimitExceededException("ERROR: The number of media has reached its limit");
	    }
	}

	public void empty() {
	    itemsOrdered.clear();
	}

    public void removeMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println("Removed from cart: " + media.getTitle());
        } else {
            System.out.println("Media not found in cart: " + media.getTitle());
        }
    }

    public float totalCost() {
        float total = 0;
        for (Media m : itemsOrdered) {
            total += m.getCost();
        }
        return total;
    }

    public int countDVDs() {
        int count = 0;
        for (Media m : itemsOrdered) {
            if (m instanceof DigitalVideoDisc) {
                count++;
            }
        }
        return count;
    }

    public void print() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i).toString());
        }
        System.out.println("Total cost: " + totalCost() + " $");
        System.out.println("***************************************************");
    }

    public Media searchById(int id) {
        for (Media m : itemsOrdered) {
            if (m.getId() == id) {
                System.out.println("Found: " + m.toString());
                return m;
            }
        }
        System.out.println("No match found for ID: " + id);
        return null;
    }

    public Media searchByTitle(String title) {
        for (Media m : itemsOrdered) {
            if (m.isMatch(title)) {
                System.out.println("Found: " + m.toString());
                return m;
            }
        }
        System.out.println("No match found for title: " + title);
        return null;
    }

    public void sortByTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }

    public void clear() {
        itemsOrdered.clear();
    }
}