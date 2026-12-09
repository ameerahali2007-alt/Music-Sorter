import java.util.Comparator;

/**
 *
 * MusicPlaylistStandard.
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
     *            a MusicPlaylist
     * @return song the old front of the list.
     * @aliases reference returned by {@code front}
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
     * @aliases reference {@code x}
     * @updates this
     * @requires this /= <> and x /= null
     * @ensures this.front() = x
     *
     */
    Song replaceFront(Song x);

}
