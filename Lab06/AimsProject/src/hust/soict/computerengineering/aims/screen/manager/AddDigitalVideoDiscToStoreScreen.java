package hust.soict.computerengineering.aims.screen.manager;

import java.awt.*;
import javax.swing.*;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfLength;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store, "Add DVD");
    }

    @Override
    protected JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        tfTitle = new JTextField();
        tfCategory = new JTextField();
        tfDirector = new JTextField();
        tfLength = new JTextField();
        tfCost = new JTextField();

        center.add(createInputRow("Title:", tfTitle));
        center.add(createInputRow("Category:", tfCategory));
        center.add(createInputRow("Director:", tfDirector));
        center.add(createInputRow("Length (minutes):", tfLength));
        center.add(createInputRow("Cost ($):", tfCost));

        JButton btnAdd = new JButton("Add DVD");
        btnAdd.addActionListener(e -> {
            String title = tfTitle.getText();
            String category = tfCategory.getText();
            String director = tfDirector.getText();
            int length = Integer.parseInt(tfLength.getText());
            float cost = Float.parseFloat(tfCost.getText());

            DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
            store.addMedia(dvd);
            JOptionPane.showMessageDialog(this, "DVD added to store successfully!");
            new StoreManagerScreen(store);
            dispose();
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnAdd);
        center.add(btnPanel);

        return center;
    }
}
