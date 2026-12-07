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


    /**
     * Constructor Test ----------------------------------------------
     */


    /**
     * 1: This is a test of the constructor method: No songs in playlist
     */
    @Test 
    public void constructorTest1() {
        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();

        assertEquals(expected, test);
    }

    /**
     * 2: This is a test of the constructor method: One song in playlist
     */
    @Test 
    public void constructorTest2() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);     

        assertEquals(expected, test);
    }

    /**
     * 3: This is a test of the constructor method: Multiple songs in playlist
     */
    @Test
    public void constructorTest3() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2, s3);

        assertEquals(expected, test);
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

     /**
     * 10: This is a test of the clear method: No songs in playlist
     */
    @Test
    public void clearTest1() {
        MusicPlaylist1 test = this.createFromArgsTest();
        test.clear();

        MusicPlaylist1 expected = this.createFromArgsRef();
        assertEquals(expected, test);
    }

     /**
     * 11: This is a test of the clear method: One song in playlist
     */
    @Test
    public void clearTest2() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        test.clear();

        MusicPlaylist1 expected = this.createFromArgsRef();
        assertEquals(expected, test);
    }

     /**
     * 12: This is a test of the clear method: Multiple songs in playlist
     */
    @Test
    public void clearTest3() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        test.clear(); 

        MusicPlaylist1 expected = this.createFromArgsRef();
        assertEquals(expected, test);
    }

    
    /*
    *  Common Methods(from Object) ----------------------------------------------
    */

    /**
     * 13: This is a test of the toString method: No songs in playlist
     */
    @Test 
    public void testToString1() {
        MusicPlaylist1 test = this.createFromArgsTest();
        String actualString = test.toString();

        String expectedString = "[]";
        assertEquals(expectedString, actualString);
    }

    /**
     * 14: This is a test of the toString method: One song in playlist
     */
    @Test 
    public void testToString2() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 test = this.createFromArgsTest(s1);
        String actualString = test.toString();

        String expectedString = "[Odo by Ado]";
        assertEquals(expectedString, actualString);
    }


    /**
     * 15: This is a test of the toString method: Multiple songs in playlist
     */
    @Test 
    public void testToString3() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        String actualString = test.toString();

        String expectedString = "[Odo by Ado, Drip by Ateez, Dynamite by BTS]";
        assertEquals(expectedString, actualString);
    }

    /**
     * 16: This is a test of the equals method: No songs in playlist
     */
    @Test
    public void testEquals1() {
        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();     

        assertTrue(test.equals(expected));
    }

    /**
     * 17: This is a test of the equals method: One song in playlist
     */
    @Test
    public void testEquals2() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);     
        
        assertTrue(test.equals(expected));
}

     /**
     * 18: This is a test of the equals method: More than one songs in playlist
     */
    @Test
    public void testEquals3() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2);   

        assertTrue(test.equals(expected));
    }

    /**
     * 19: This is a test of the hashCode method: One song in playlist
     */
    @Test1
    public void testHashCode1() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);
    
        assertEquals(expected.hashCode(), test.hashCode());
    }

    /**
     * 20: This is a test of the hashCode method: One song in playlist
     */
    @Test1
    public void testHashCode2() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2);

        assertEquals(expected.hashCode(), test.hashCode());
    }

    /**
     * 21: This is a test of the hashCode method: No songs in playlist
     */
    @Test1
    public void testHashCode3() {
        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();

        assertEquals(expected.hashCode(), test.hashCode());
    }


}
