package hust.soict.computerengineering.aims.media;

import hust.soict.computerengineering.aims.exception.PlayerException;

public class Track implements Playable {
    private String title;
    private int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Playing: " + this.getTitle());
            System.out.println("Length: " + this.getLength());
        } else {
        	System.err.println("ERROR: Media length is non-positive!");
        	throw new PlayerException("ERROR: Media length is non-positive!");

        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Track)) return false;
        Track other = (Track) o;
        return this.length == other.length && this.title != null && this.title.equalsIgnoreCase(other.title);
    }

    @Override
    public String toString() {
        return title + " (" + length + "s)";
    }
}