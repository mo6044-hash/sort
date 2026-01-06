public class Playlist {
    Song[] songs;
    int numberOfSongs;
    String playlistName;

    public Playlist(String playlistName) {
        this.playlistName = playlistName;
        songs = new Song[20];
        numberOfSongs = 0;
    }
}