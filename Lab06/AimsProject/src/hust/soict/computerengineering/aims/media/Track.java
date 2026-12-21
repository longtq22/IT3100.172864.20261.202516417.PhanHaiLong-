package hust.soict.computerengineering.aims.media;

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
    public void play() {
        if (this.length <= 0) {
            System.out.println("Cannot play track: " + this.title + " (invalid length)");
            return;
        }
        System.out.println("Playing track: " + this.title);
        System.out.println("Track length: " + this.length);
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