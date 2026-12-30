package hust.soict.computerengineering.test.polymorphism;

import java.util.ArrayList;
import java.util.List;
import hust.soict.computerengineering.aims.media.*;

public class TestPolymorphism {
    public static void main(String[] args) {
        List<Media> mediae = new ArrayList<Media>();

        CompactDisc cd = new CompactDisc(1, "Thriller", "Pop", 15.0f, "Quincy Jones", "Michael Jackson");
        cd.addTrack(new Track("Beat It", 258));
        DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        Book book = new Book(2, "Clean Code", "Programming", 35.5f);
        book.addAuthor("Robert C. Martin");

        mediae.add(cd);
        mediae.add(dvd);
        mediae.add(book);

        for (Media m : mediae) {
            System.out.println(m.toString());
        }
    }
}