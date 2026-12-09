import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Comparator;

import org.junit.Test;

/**
 * JUnit test fixture for MusicPlaylistSecondary.
 *
 *
 */
public class SongTest2 {

    /*
     * Constructor ----------------------------------------------
     */

    /**
     * Creates a music playlist for testing purposes.
     *
     * @param args
     * @return MusicPlaylist1
     */
    private MusicPlaylist1 createFromArgsTest(Song... args) {
        MusicPlaylist1 playlist = new MusicPlaylist1();
        for (Song s : args) {
            playlist.enqueueSong(s);
        }
        return playlist;
    }

    /**
     * Creates a music playlist for reference purposes.
     *
     * @param args
     * @return MusicPlaylist1
     */
    private MusicPlaylist1 createFromArgsRef(Song... args) {
        MusicPlaylist1 playlist = new MusicPlaylist1();
        for (Song s : args) {
            playlist.enqueueSong(s);
        }
        return playlist;
    }

    /*
     * My Secondary Methods ----------------------------------------------
     */

    /**
     * 1: This is a test of the flipList method: One song in playlist.
     */
    @Test
    public void flipListTestOne() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);

        test.flipList();
        assertEquals(expected, test);
    }

    /**
     * 2: This is a test of the flipList method: Multiple song in playlist.
     */
    @Test
    public void flipListTestMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);

        MusicPlaylist1 expected = this.createFromArgsRef(s3, s2, s1);
        test.flipList();
        assertEquals(expected, test);
    }

    /**
     * 3: This is a test of the flipList method: Multiple song in playlist.
     */
    @Test
    public void flipListTestMoreMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");
        Song s4 = new Song("Turbulence", "Ateez");
        Song s5 = new Song("Guerrilla", "Ateez");
        Song s6 = new Song("Eternal Sunshine", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3, s4, s5, s6);

        MusicPlaylist1 expected = this.createFromArgsRef(s6, s5, s4, s3, s2,
                s1);
        test.flipList();
        assertEquals(expected, test);
    }

    /**
     * 4: This is a test of the flipList method: No songs in playlist.
     */
    @Test
    public void flipListTestNone() {
        MusicPlaylist1 test = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();

        test.flipList();
        assertEquals(expected, test);
    }

    /**
     * 5: This is a test of the frontOfList method: One song in playlist.
     */
    @Test
    public void frontOfListTestOne() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 helper = this.createFromArgsTest();

        Song front = helper.frontOfList(test);
        assertEquals(s1, front);
    }

    /**
     * 6: This is a test of the frontOfList method: More than one songs in
     * playlist.
     */
    @Test
    public void frontOfListTestMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        //To make sure s and this are different!
        MusicPlaylist1 helper = this.createFromArgsTest(s2, s3);

        Song front = helper.frontOfList(test);
        assertEquals(s1, front);
    }

    /**
     * 7: This is a test of the replaceFront method: One song in playlist.
     */
    @Test
    public void replaceFrontTestOne() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s2);

        test.replaceFront(s2);

        assertEquals(expected, test);
    }

    /**
     * 8: This is a test of the replaceFront method: More than one songs in
     * playlist.
     */
    @Test
    public void replaceFrontTestMoreMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");
        Song s4 = new Song("Turbulence", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s4, s2, s3);

        test.replaceFront(s4);

        assertEquals(expected, test);
    }

    /**
     * 9: This is a test of the replaceFront method: More than one songs in
     * playlist.
     */
    @Test
    public void replaceFrontTestMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2, s3);

        test.replaceFront(s1);

        assertEquals(expected, test);
    }

    /**
     * 10: This is a test of the replaceFront method: More than one songs in
     * playlist.
     */
    @Test
    public void replaceFrontTestMany2() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s3, s2, s3);

        test.replaceFront(s3);

        assertEquals(expected, test);
    }

    /**
     * 11: This is a test of the replaceFront method: No songs in playlist.
     */
    @Test
    public void replaceFrontTestOne2() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s2);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);

        test.replaceFront(s1);

        assertEquals(expected, test);
    }

    /**
     * Standard methods --------------------------------------------------------
     */

    /**
     * 12: New instance test with no songs in the playlist.
     */
    @Test
    public void testnewInstance1() {
        MusicPlaylist1 test = this.createFromArgsTest();

        MusicPlaylist result = test.newInstance();

        assertEquals(0, result.length());
        assertTrue(result instanceof MusicPlaylist1);
        // TODO: I don't think you need to do this. You only need one test case
        // for this, and I would do what you normally do
        // (i.e., test if two instances are equal)
    }

    /**
     * 13: TransferFrom test: More than one songs in the playlist.
     */
    @Test
    public void testTransferFromMany() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");

        MusicPlaylist1 origins = this.createFromArgsTest(s1, s2);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2);
        MusicPlaylist1 test = this.createFromArgsTest();

        test.transferFrom(origins);

        assertEquals(expected, test);
        assertEquals(0, origins.length());
    }

    /**
     * 14: TransferFrom test: One song in the playlist.
     */
    @Test
    public void testTransferFromOne() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 origins = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s1);
        MusicPlaylist1 test = this.createFromArgsTest();

        test.transferFrom(origins);

        assertEquals(expected, test);
        assertEquals(0, origins.length());
    }

    /**
     * 15: TransferFrom test: Non-empty playlist becoming an empty playlist.
     */
    @Test
    public void testTransferFromNone() {
        Song s1 = new Song("Odo", "Ado");

        MusicPlaylist1 origins = this.createFromArgsTest();
        MusicPlaylist1 expected = this.createFromArgsRef();
        MusicPlaylist1 test = this.createFromArgsTest(s1);

        test.transferFrom(origins);

        assertEquals(expected, test);
        assertEquals(0, origins.length());
    }

    /**
     * Need a clean up
     */
    @Test
    public void testSort1() {
        Comparator<Song> byName = new Comparator<>() {
            @Override
            public int compare(Song s1, Song s2) {
                return String.CASE_INSENSITIVE_ORDER.compare(s1.title(),
                        s2.title());
            }
        };

        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");

        MusicPlaylist1 origins = this.createFromArgsTest(s1, s2);
        MusicPlaylist1 sorted = this.createFromArgsTest(s2, s1);

        origins.sort(byName);

        assertEquals(sorted, origins);
    }
}
