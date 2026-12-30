package hust.soict.computerengineering.aims.screen.manager;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;

public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel(media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    showPlayDialog();
                }
            });
            container.add(playButton);
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    private void showPlayDialog() {
        JDialog playDialog = new JDialog();
        playDialog.setTitle("Playing Media");
        playDialog.setSize(400, 250);
        playDialog.setLocationRelativeTo(null);
        playDialog.setModal(true);

        StringBuilder content = new StringBuilder();
        if (media instanceof DigitalVideoDisc) {
            DigitalVideoDisc dvd = (DigitalVideoDisc) media;
            content.append("Playing DVD: ").append(dvd.getTitle()).append("\n");
            content.append("DVD length: ").append(dvd.getLength());
        } else if (media instanceof CompactDisc) {
            CompactDisc cd = (CompactDisc) media;
            content.append("Playing CD: ").append(cd.getTitle()).append("\n");
            content.append("Artist: ").append(cd.getArtist()).append("\n");
            content.append("CD length: ").append(cd.getLength());
        }

        JTextArea textArea = new JTextArea(content.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        playDialog.add(new JScrollPane(textArea));

        playDialog.setVisible(true);
    }
}
