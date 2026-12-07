import static org.junit.Assert.assertEquals;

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
    * My Secondary Methods ----------------------------------------------
    */


    /*
    * 1: This is a test of the flipList method: One song in playlist
     */
    @Test
    public void flipListTest1() {
       Song s1 = new Song("Odo", "Ado");
       MusicPlaylist1 test = this.createFromArgsTest(s1); 
       MusicPlaylist1 expected = this.createFromArgsRef(s1);
      
       test.flipList();
       assertEquals(expected, test);
    }

    /*
    * 2: This is a test of the flipList method: Multiple song in playlist
     */
    @Test
    public void flipListTest2() {
       Song s1 = new Song("Odo", "Ado");
       Song s2 = new Song("Drip", "Ateez");
       Song s3 = new Song("Halazia", "Ateez");
       MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        
       MusicPlaylist1 expected = this.createFromArgsRef(s3, s2, s1);
       test.flipList();
       assertEquals(expected, test);
    }

    /*
    * 3: This is a test of the flipList method: Multiple song in playlist
     */
    @Test
    public void flipListTest3() {
       Song s1 = new Song("Odo", "Ado");
       Song s2 = new Song("Drip", "Ateez");
       Song s3 = new Song("Halazia", "Ateez");
       Song s4 = new Song("Turbulence", "Ateez");
       Song s5 = new Song("Guerrilla", "Ateez");
       Song s6 = new Song("Eternal Sunshine", "Ateez");

       MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3,s4, s5, s6);
        
       MusicPlaylist1 expected = this.createFromArgsRef(s6, s5, s4, s3, s2, s1);
       test.flipList();
       assertEquals(expected, test);
    }

    /*
    * 4: This is a test of the flipList method: No songs in playlist
     */
    @Test
    public void flipListTest4() {
       MusicPlaylist1 test = this.createFromArgsTest(); 
       MusicPlaylist1 expected = this.createFromArgsRef();

       test.flipList();
       assertEquals(expected, test);
    }

    /*
    * 5: This is a test of the frontOfList method: One song in playlist
     */
    @Test
    public void frontOfListTest1() {
        Song s1 = new Song("Odo", "Ado");
        MusicPlaylist1 test = this.createFromArgsTest(s1); 

        Song front = test.frontOfList(test);
        assertEquals(s1, front);
    }

     /*
    * 6: This is a test of the frontOfList method: More than one songs in playlist
     */
    @Test
    public void frontOfListTest2() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");
        
        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        Song front = test.frontOfList(test);
        assertEquals(s1, front);
    }


    /*
    * 7: This is a test of the replaceFront method: One song in playlist
     */
    @Test
    public void replaceFrontTest1() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        MusicPlaylist1 test = this.createFromArgsTest(s1);
        MusicPlaylist1 expected = this.createFromArgsRef(s2);

        test.replaceFront(s2);

        assertEquals(expected, test);
    }

    /*
    * 8: This is a test of the replaceFront method: More than one songs in playlist
     */
    @Test
    public void replaceFrontTest2() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");
        Song s4 = new Song("Turbulence", "Ateez");


        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s4, s2, s3);

        test.replaceFront(s4);

        assertEquals(expected, test);
    }

    /*
    * 9: This is a test of the replaceFront method: More than one songs in playlist
     */
    @Test
    public void replaceFrontTest3() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");

        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s1, s2, s3);

        test.replaceFront(s1);

        assertEquals(expected, test);
    }

    /*
    * 10: This is a test of the replaceFront method: More than one songs in playlist
    */
    @Test
    public void replaceFrontTest4() {
        Song s1 = new Song("Odo", "Ado");
        Song s2 = new Song("Drip", "Ateez");
        Song s3 = new Song("Halazia", "Ateez");


        MusicPlaylist1 test = this.createFromArgsTest(s1, s2, s3);
        MusicPlaylist1 expected = this.createFromArgsRef(s3, s2, s3);

        test.replaceFront(s3);

        assertEquals(expected, test);
    }






}
