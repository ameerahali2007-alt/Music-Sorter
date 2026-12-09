import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * JUnit test fixture for kernel methods.
 *
 *
 */
public class SongTest1 {

    /**
     * Creates a music playlist for testing purposes.
     *
     * @param args
     * @return MusicPlaylist1 playlist createFromArgsTest
     *
     */
    private MusicPlaylist1 createFromArgsTest(Song... args) {
        MusicPlaylist1 playlist = new MusicPlaylist1();
        for (Song s : args) {
            playlist.enqueueSong(s);
        }
        return playlist;
    }

    /**
     * Creates a reference music playlist for testing purposes.
     *
     * @param args
     * @return MusicPlaylist1 playlist createFromArgsRef
     */
    private MusicPlaylist1 createFromArgsRef(Song... args) {
        MusicPlaylist1 playlist = new MusicPlaylist1();
        for (Song s : args) {
            playlist.enqueueSong(s);
        }
        return playlist;
    }

    /**
     * Constructor ----------------------------------------------
     */

    // TODO: not in love with the naming conventions. I would mirror what they do: constructorZero, ConstructorOne, ConstructorMany.

    /**
     * 1: This is a test of the constructor method: No songs in playlist.
     */
    @Test
    public void constructorTestNone() {
        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();

        assertEquals(expected, test);
    }

    /**
     * 2: This is a test of the constructor method: One song in playlist.
     */
    @Test
    public void constructorTestOne() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);

        assertEquals(expected, test);
    }

    /**
     * 3: This is a test of the constructor method: Multiple songs in playlist.
     */
    @Test
    public void constructorTestMany() {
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

    /**
     * 1: This is a test of the enqueueSong method: One added.
     */
    @Test
    public void enqueueSongTestOne() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef(s1);

        test.enqueueSong(s1);

        assertEquals(expected, test);
    }

    /**
     * 2: This is a test of the enqueueSong method: Multiple added.
     */
    @Test
    public void enqueueSongTestMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2);

        test.enqueueSong(s2);

        assertEquals(expected, test);
    }

    /**
     * 3: This is a test of the enqueueSong method: None added.
     */
    @Test
    public void enqueueSongTestManyMore() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Guerilla", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2, s3);

        test.enqueueSong(s2);
        test.enqueueSong(s3);

        assertEquals(expected, test);
    }

    /**
     * 4: This is a test of the dequeueSong method: One removed, one song in
     * playlist.
     */
    @Test
    public void dequeueSongTestOne() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef();

        test.dequeueSong();

        assertEquals(expected, test);
    }

    /**
     * 5: This is a test of the dequeueSong method: One removed, multiple songs
     * in playlist.
     */
    @Test
    public void dequeueSongTestMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s2, s3);

        test.dequeueSong();

        assertEquals(expected, test);
    }

    /**
     * 7: This is a test of the lengthSong method: One song in playlist.
     */
    @Test
    public void lengthSongTestOne() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 test = this.createFromArgsTest(s1);
        int actualLength = test.length();

        MusicPlaylist1 expected = this.createFromArgsRef(s1);

        int expectedLength = 1;
        assertEquals(expectedLength, actualLength);
        assertEquals(expected, test);
        // TODO: I would still make sure that test restores using assertEquals.
    }

    /**
     * 8: This is a test of the lengthSong method: Multiple songs in playlist.
     */
    @Test
    public void lengthSongTestMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        int actualLength = test.length();
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2, s3);

        final int expectedLength = 3;
        assertEquals(expectedLength, actualLength);
        assertEquals(expected, test);
    }

    /**
     * 9: This is a test of the lengthSong method: No songs in playlist.
     */
    @Test
    public void lengthSongTestNone() {
        MusicPlaylist1 test = this.createFromArgsTest();
        int actualLength = test.length();

        MusicPlaylist1 expected = this.createFromArgsRef();

        final int expectedLength = 0;
        assertEquals(expectedLength, actualLength);
        assertEquals(expected, test);
    }

    /**
     * 10: This is a test of the clear method: No songs in playlist.
     */
    @Test
    public void clearTestNone() {
        MusicPlaylist1 test = this.createFromArgsTest();
        test.clear();

        MusicPlaylist1 expected = this.createFromArgsRef();
        assertEquals(expected, test);
    }

    /**
     * 11: This is a test of the clear method: One song in playlist.
     */
    @Test
    public void clearTestOne() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        test.clear();

        MusicPlaylist1 expected = this.createFromArgsRef();
        assertEquals(expected, test);
    }

    /**
     * 12: This is a test of the clear method: Multiple songs in playlist.
     */
    @Test
    public void clearTestMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        test.clear();

        MusicPlaylist1 expected = this.createFromArgsRef();
        assertEquals(expected, test);
    }

    /*
     * Common Methods(from Object)----------------------------------------------
     */

    /**
     * 13: This is a test of the toString method: No songs in playlist.
     */
    @Test
    public void testToStringNone() {
        MusicPlaylist1 test = this.createFromArgsTest();
        String actualString = test.toString();

        String expectedString = "MusicPlaylistSecondary{length=0, songs=[]}";
        assertEquals(expectedString, actualString);
    }

    /**
     * 14: This is a test of the toString method: One song in playlist.
     */
    @Test
    public void testToStringOne() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 test = this.createFromArgsTest(s1);
        String actualString = test.toString();

        String expectedString = "MusicPlaylistSecondary{length=1, songs=[Song[title=Odo, artist=Ado]]}";
        assertEquals(expectedString, actualString);
    }

    /**
     * 15: This is a test of the toString method: Multiple songs in playlist.
     */
    @Test
    public void testToStringMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Dynamite", "BTS");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        String actualString = test.toString();

        String expectedString = "MusicPlaylistSecondary{length=3, songs=[Song[title=Odo, artist=Ado], Song[title=Drip, artist=Ateez], Song[title=Dynamite, artist=BTS]]}";
        assertEquals(expectedString, actualString);
    }

    /**
     * 16: This is a test of the equals method: No songs in playlist.
     */
    @Test
    public void testEqualsNone() {
        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();

        assertTrue(test.equals(expected));
    }

    /**
     * 17: This is a test of the equals method: One song in playlist.
     */
    @Test
    public void testEqualsOne() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);

        assertTrue(test.equals(expected));
    }

    /**
     * 18: This is a test of the equals method: More than one songs in playlist.
     */
    @Test
    public void testEqualsMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2);

        assertTrue(test.equals(expected));
    }

    /**
     * 19: This is a test of the hashCode method: One song in playlist.
     */
    @Test
    public void testHashCodeOne() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);

        assertEquals(expected.hashCode(), test.hashCode());
    }

    /**
     * 20: This is a test of the hashCode method: Multiple songs in playlist.
     */
    @Test
    public void testHashCodeMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2);

        assertEquals(expected.hashCode(), test.hashCode());
    }

    /**
     * 21: This is a test of the hashCode method: No songs in playlist.
     */
    @Test
    public void testHashCodeNone() {
        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();

        assertEquals(expected.hashCode(), test.hashCode());
    }

    /**
     * 22: This is a test of sort method: More than one song in playlist.
     */
    @Test
    public void sortTestMany() {
    }

}
