import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * JUnit test fixture for kernel methods.
 *
 *
 */
public class SongTest1 {

    /*
    * Constructor ----------------------------------------------
    */

    //Is this right?
    private MusicPlaylist1 createFromArgsTest(Song... args) {
        MusicPlaylist1 playlist = new MusicPlaylist1();
        for (Song s : args) {
            playlist.enqueueSong(s);
        }
        return playlist;
    }
    
    private MusicPlaylist1 createFromArgsRef(Song... args) {
        MusicPlaylist1 playlist = new MusicPlaylist1();
        for (Song s : args) {
            playlist.enqueueSong(s);
        }
        return playlist;
    }

    /*
    * Kernel method ----------------------------------------------
    */
    
    /*
    * 1: This is a test of the enqueueSong method: One added
     */
     @Test
    public void enqueueSongTest1() {
      Song s1 = new Song("Odo", "Ado");
    
      MusicPlaylist1 test = this.createFromArgsTest();
      MusicPlaylist1 expected = this.createFromArgsRef(s1);

      test.enqueueSong(s1);

      assertEquals(expected, test);
    }

    /**
     * 2: This is a test of the enqueueSong method: Multiple added
     */
    @Test
    public void enqueueSongTest2() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2);
    
        test.enqueueSong(s2);
    
        assertEquals(expected, test);
    } 

    /**
     * 3: This is a test of the enqueueSong method: None added
     */
    @Test
    public void enqueueSongTest3() {

        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();
    
        assertEquals(expected, test);
    } 

    /**
     * 4: This is a test of the dequeueSong method: One removed, one song in playlist
     */
    @Test
    public void dequeueSongTest1() {
        Song s1 = new Song("Odo", "Ado");
    
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef();
    
        test.dequeueSong();
    
        assertEquals(expected, test);
    }

     /**
     * 5: This is a test of the dequeueSong method: One removed, multiple songs in playlist
     */
    @Test
    public void dequeueSongTest2() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");
    
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s2, s3);
    
        test.dequeueSong();
    
        assertEquals(expected, test);
    }

     /**
     * 6: This is a test of the dequeueSong method: Multiple removed, multiple songs in playlist
     */
    @Test
    public void dequeueSongTest3() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");
    
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s3);
    
        test.dequeueSong();
        test.dequeueSong(); 
    
        assertEquals(expected, test);
    }

    /**
     * 7: This is a test of the lengthSong method: One song in playlist
     */
    @Test
    public void lengthSongTest1() {
       Song s1 = new Song("Odo", "Ado");
    
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        int actualLength = test.length();
    
        int expectedLength = 1;
        assertEquals(expectedLength, actualLength);
    }

    /**
     * 8: This is a test of the lengthSong method: Multiple songs in playlist
     */
    @Test
    public void lengthSongTest2() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        int actualLength = test.length();

        int expectedLength = 3;
        assertEquals(expectedLength, actualLength);
    }

    /**
     * 9: This is a test of the lengthSong method: No songs in playlist
     */
    @Test
    public void lengthSongTest3() {
        MusicPlaylist1 test = this.createFromArgsTest();
        int actualLength = test.length();

        int expectedLength = 0;
        assertEquals(expectedLength, actualLength);
    }
    
    /*
    *  Common Methods(from Object) ----------------------------------------------
    */

}
