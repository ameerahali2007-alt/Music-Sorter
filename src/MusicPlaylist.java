import java.util.Comparator;

/**
 *
 * MusicPlaylistStandard.
 *
 * @param <T>
 *            the type of the elements in this playlist
 *
 *
 */
public interface MusicPlaylist extends MusicPlaylistKernel {

    /**
     * Flips the order of the songs in the given playlist.
     *
     * @updates this
     * @ensures this = rev(#this)
     */
    void flipList();

    /**
     * Returns the front song of the given playlist.
     *
     * @param s
     * @return T
     *
     * @requires
     * @ensures frontOfList = s.front()
     *
     */
    Song frontOfList(MusicPlaylist s);

    /**
     * Sorts the songs in the given playlist according to the given order.
     *
     * @param order
     *            the order in which to sort the songs
     * @updates this
     * @requires IS_TOTAL_PREORDER([relation computed by order.compare method])
     * @ensures perms(this, #this) and IS_SORTED(this, [relation computed by
     *          order.compare method])
     * 
     */
    void sort(Comparator<Song> order);

    /**
     * Replaces the front of this with x and returns the old front.
     *
     * @param x
     *            the new front of this
     * @return T the old front of this
     * @updates this
     * @requires this /= <> and x /= null
     * @ensures this.front() = x
     *
     */
    Song replaceFront(Song x);

}
