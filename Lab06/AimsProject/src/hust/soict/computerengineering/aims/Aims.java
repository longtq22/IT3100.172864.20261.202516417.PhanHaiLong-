package hust.soict.computerengineering.aims;

import java.util.Scanner;

import javax.swing.JOptionPane;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.exception.LimitExceededException;
import hust.soict.computerengineering.aims.exception.PlayerException;
import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;
import hust.soict.computerengineering.aims.media.Track;
import hust.soict.computerengineering.aims.store.Store;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        Book book1 = new Book(10, "Clean Code", "Programming", 35.5f);
        book1.addAuthor("Robert C. Martin");
        CompactDisc cd1 = new CompactDisc(20, "Thriller", "Pop", 15.0f, "Quincy Jones", "Michael Jackson");
        cd1.addTrack(new Track("Beat It", 258));
        cd1.addTrack(new Track("Billie Jean", 294));

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(book1);
        store.addMedia(cd1);

        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    seeCurrentCart();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
        sc.close();
    }

    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void viewStore() {
        store.print();
        int choice;
        do {
            storeMenu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("Enter media title: ");
                    Media m1 = store.searchByTitle(sc.nextLine());
                    if (m1 != null) {
                        System.out.println(m1.toString());
                        handleMediaDetails(m1);
                    } else {
                        System.out.println("Media not found!");
                    }
                    break;
                case 2:
                    System.out.print("Enter media title to add to cart: ");
                    Media m2 = store.searchByTitle(sc.nextLine());
                    if (m2 != null) {
                        try {
							cart.addMedia(m2);
						} catch (LimitExceededException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
                        if (m2 instanceof DigitalVideoDisc) {
                            System.out.println("Number of DVDs in cart: " + cart.countDVDs());
                        }
                    } else {
                        System.out.println("Media not found!");
                    }
                    break;
                case 3:
                    System.out.print("Enter media title to play: ");
                    Media m3 = store.searchByTitle(sc.nextLine());
                    if (m3 instanceof Playable) {
                        try {
							((Playable) m3).play();
                        } catch (PlayerException e) {
                            System.err.println(e.getMessage());
                            System.err.println(e.toString());
                            e.printStackTrace();
                            JOptionPane.showMessageDialog(null, e.getMessage(), "Illegal Media Length", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        System.out.println("Media not found or cannot be played!");
                    }
                    break;
                case 4:
                    seeCurrentCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    private static void handleMediaDetails(Media m) {
        int choice;
        do {
            mediaDetailsMenu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
				try {
					cart.addMedia(m);
				} catch (LimitExceededException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                    break;
                case 2:
                    if (m instanceof Playable) {
                        try {
							((Playable) m).play();
                        } catch (PlayerException e) {
                            System.err.println(e.getMessage());
                            System.err.println(e.toString());
                            e.printStackTrace();
                            JOptionPane.showMessageDialog(null, e.getMessage(), "Illegal Media Length", JOptionPane.ERROR_MESSAGE);
                        }

                    } else {
                        System.out.println("This media cannot be played!");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    private static void updateStore() {
        System.out.println("1. Add media | 2. Remove media");
        int choice = Integer.parseInt(sc.nextLine());
        if (choice == 1) {
            System.out.print("Enter DVD title: ");
            String title = sc.nextLine();
            System.out.print("Enter category: ");
            String category = sc.nextLine();
            System.out.print("Enter cost: ");
            float cost = Float.parseFloat(sc.nextLine());
            store.addMedia(new DigitalVideoDisc(category, title, cost));
        } else if (choice == 2) {
            System.out.print("Enter media title to remove: ");
            Media m = store.searchByTitle(sc.nextLine());
            if (m != null) {
                store.removeMedia(m);
            } else {
                System.out.println("Media not found!");
            }
        }
    }

    private static void seeCurrentCart() {
        cart.print();
        int choice;
        do {
            cartMenu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("1. Filter by ID | 2. Filter by Title");
                    int fChoice = Integer.parseInt(sc.nextLine());
                    if (fChoice == 1) {
                        System.out.print("Enter ID: ");
                        cart.searchById(Integer.parseInt(sc.nextLine()));
                    } else if (fChoice == 2) {
                        System.out.print("Enter title: ");
                        cart.searchByTitle(sc.nextLine());
                    }
                    break;
                case 2:
                    System.out.println("1. Sort by Title | 2. Sort by Cost");
                    int sChoice = Integer.parseInt(sc.nextLine());
                    if (sChoice == 1) {
                        cart.sortByTitle();
                    } else if (sChoice == 2) {
                        cart.sortByCost();
                    }
                    cart.print();
                    break;
                case 3:
                    System.out.print("Enter media title to remove: ");
                    Media mRemove = cart.searchByTitle(sc.nextLine());
                    if (mRemove != null) {
                        cart.removeMedia(mRemove);
                    }
                    break;
                case 4:
                    System.out.print("Enter media title to play: ");
                    Media mPlay = cart.searchByTitle(sc.nextLine());
                    if (mPlay instanceof Playable) {
                        try {
							((Playable) mPlay).play();
                        } catch (PlayerException e) {
                            System.err.println(e.getMessage());
                            System.err.println(e.toString());
                            e.printStackTrace();
                            JOptionPane.showMessageDialog(null, e.getMessage(), "Illegal Media Length", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        System.out.println("Media not found or cannot be played!");
                    }
                    break;
                case 5:
                    System.out.println("An order has been created!");
                    cart.clear();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}