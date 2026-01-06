public class Song implements Comparable<Song>{
    String title;
    String artist;
    int playcount;
    double duration;

    public Song(String title, String artist, int playcount, double duration) {
        if (title == null || artist == null || playcount < 0 || duration < 0) {
            throw new IllegalArgumentException("Invalid arguments");
        }

        this.title = title;
        this.artist = artist;
        this.playcount = playcount;
        this.duration = duration;
    }

    public int compareTo(Song other) {
        return this.title.compareTo(other.title);
    }

    public String toString() {
        return this.title + " ,by" + this.artist;
    }

    public String getTitle() {
        return this.title;
    }

    public String getArtist() {
        return this.artist;
    }

    public int playcount() {
        return this.playcount;
    }

    public double getDuration() {
        return this.duration;
    }
}