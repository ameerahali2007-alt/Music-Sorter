import java.util.Comparator;

/**
 *
 * MusicPlaylistStandard.
 *
 */
public interface MusicPlaylist extends MusicPlaylistKernel {

    // TODO: make sure contracts are complete. See frontOfList.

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
     * @return song the old front of the list.
     *
     * @requires this /= <>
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
     */
    void sort(Comparator<Song> order);

    /**
     * Replaces the front of this with x and returns the old front.
     *
     * @param x
     *            the new front of this
     * @return Song the old front of this
     * @updates this
     * @requires this /= <> and x /= null
     * @ensures this.front() = x
     *
     */
    Song replaceFront(Song x);

}
