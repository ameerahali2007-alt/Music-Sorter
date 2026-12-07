import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Main class for the Music Playlist application.
 */
public class MusicPlaylistMain2 {

    //Wait, can I put this here? Or is the a secodary method? 
    /**
     * PartyMix: Combination of all the songs in the different playlists.
     *
     * @param playlists
     *            the playlists to be combined
     * @return the combined playlist
     */
    public static MusicPlaylist1 partyMix(MusicPlaylist1... playlists) {
        MusicPlaylist1 combined = new MusicPlaylist1();
        for (MusicPlaylist1 playlist : playlists) {
            for (Song song : playlist) {
                while(song.length() > 0) {
                    combined.enqueueSong(song);
                    song = playlist.dequeueSong();
                }
            }
        }
        return combined;
    }




    /**
     * Entry point for the Music Playlist application.
     *
     * @param args
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        //Juggling more than one instance of an object.
        MusicPlaylist1 ateezMix = new MusicPlaylist1();
        MusicPlaylist1 strayKidsMix = new MusicPlaylist1();
        MusicPlaylist1 blackPinkMix = new MusicPlaylist1();
        MusicPlaylist1 aespaMix = new MusicPlaylist1();

        //Ateez Mix: 
        ateezMix.enqueueSong(new Song("Crazy Form", "Ateez"));
        ateezMix.enqueueSong(new Song("Halazia", "Ateez"));
        ateezMix.enqueueSong(new Song("Guerilla", "Ateez"));

        //Stray Kids Mix:
        strayKidsMix.enqueueSong(new Song("Case 143", "Stray Kids"));
        strayKidsMix.enqueueSong(new Song("Maniac", "Stray Kids"));
        strayKidsMix.enqueueSong(new Song("S-Class", "Stray Kids"));

        //Black Pink Mix:
        blackPinkMix.enqueueSong(new Song("Shut Down", "Black Pink"));
        blackPinkMix.enqueueSong(new Song("Pink Venom", "Black Pink"));
        blackPinkMix.enqueueSong(new Song("Typa Girl", "Black Pink"));

        //Aespa Mix:
        aespaMix.enqueueSong(new Song("Drama", "Aespa"));
        aespaMix.enqueueSong(new Song("Spicy", "Aespa"));
        aespaMix.enqueueSong(new Song("WDA", "Aespa"));

        //Party Mix: Combination of all the songs in the different playlists.
        MusicPlaylist1 partyMix = partyMix(ateezMix, strayKidsMix, blackPinkMix, aespaMix);

        //To Mix up the list more: 
        partyMix.flipList(); 

        //To display the list of songs in the partyMix playlist:
        out.println("Party Mix Playlist: ");
        for (Song song : partyMix) {
            out.println(song); 
        }

        in.close();
        out.close();
    }
    
}
