package hust.soict.computerengineering.aims.screen.manager;

import java.awt.*;
import javax.swing.*;
import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfAuthors;

    public AddBookToStoreScreen(Store store) {
        super(store, "Add Book");
    }

    @Override
    protected JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        tfTitle = new JTextField();
        tfCategory = new JTextField();
        tfCost = new JTextField();
        tfAuthors = new JTextField();

        center.add(createInputRow("Title:", tfTitle));
        center.add(createInputRow("Category:", tfCategory));
        center.add(createInputRow("Cost ($):", tfCost));
        center.add(createInputRow("Authors (comma-sep):", tfAuthors));

        JButton btnAdd = new JButton("Add Book");
        btnAdd.addActionListener(e -> {
            String title = tfTitle.getText();
            String category = tfCategory.getText();
            float cost = Float.parseFloat(tfCost.getText());

            Book book = new Book(title, category, cost);
            if (!tfAuthors.getText().trim().isEmpty()) {
                for (String author : tfAuthors.getText().split(",")) {
                    book.addAuthor(author.trim());
                }
            }

            store.addMedia(book);
            JOptionPane.showMessageDialog(this, "Book added to store successfully!");
            new StoreManagerScreen(store);
            dispose();
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnAdd);
        center.add(btnPanel);

        return center;
    }
}
