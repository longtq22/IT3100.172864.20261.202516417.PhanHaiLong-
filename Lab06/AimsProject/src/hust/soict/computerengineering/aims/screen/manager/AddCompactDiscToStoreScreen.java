package hust.soict.computerengineering.aims.screen.manager;

import java.awt.*;
import javax.swing.*;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfArtist;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store, "Add CD");
    }

    @Override
    protected JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        tfTitle = new JTextField();
        tfCategory = new JTextField();
        tfDirector = new JTextField();
        tfArtist = new JTextField();
        tfCost = new JTextField();

        center.add(createInputRow("Title:", tfTitle));
        center.add(createInputRow("Category:", tfCategory));
        center.add(createInputRow("Director:", tfDirector));
        center.add(createInputRow("Artist:", tfArtist));
        center.add(createInputRow("Cost ($):", tfCost));

        JButton btnAdd = new JButton("Add CD");
        btnAdd.addActionListener(e -> {
            String title = tfTitle.getText();
            String category = tfCategory.getText();
            String director = tfDirector.getText();
            String artist = tfArtist.getText();
            float cost = Float.parseFloat(tfCost.getText());

            CompactDisc cd = new CompactDisc(title, category, director, artist, cost);
            store.addMedia(cd);
            JOptionPane.showMessageDialog(this, "CD added to store successfully!");
            new StoreManagerScreen(store);
            dispose();
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnAdd);
        center.add(btnPanel);

        return center;
    }
}
