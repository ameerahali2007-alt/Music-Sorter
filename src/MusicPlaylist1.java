import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Represents a music playlist that extends MusicPlaylistSecondary.
 * MusicPlaylist class extends MusicPlaylistSecondary.
 *
 * @convetion $this.rep is not null and $this.rep does not contain null entries
 *
 *
 * @correspondence this = [value of $this.rep based on List's "proper sequence"]
 *
 */
public class MusicPlaylist1 extends MusicPlaylistSecondary {

    /*
     * Private members --------------------------------------------------------
     */

    /**
     * Representation of this.
     */
    private List<Song> rep;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.rep = new LinkedList<Song>(); // TODO: this is fine, but I would use ArrayList. To be honest, LinkedList might be more efficient since you're only adding/removing from one end.
    }

    /*
     * Constructors --------------------------------------------------------
     */

    /**
     * No-argument constructor.
     */
    public MusicPlaylist1() {
        this.createNewRep();
    }

    /**
     * Do I need this?
     *
     * @param song
     *            the song to be added to the playlist
     */
    public MusicPlaylist1(Song song) {
        this.createNewRep();
        this.enqueueSong(song);
    }

    /*
     * Kernel methods --------------------------------------------------------
     */

    @Override
    public final void enqueueSong(Song x) {
        assert x != null : "Violation of: x is not null";
        this.rep.add(x);
    }

    @Override
    public final Song dequeueSong() {
        assert this.length() > 0 : "Violation of: this /= <>";
        return this.rep.remove(0);

    }

    @Override
    public final int length() {
        return this.rep.size();
    }

    /*
     * Standard methods --------------------------------------------------------
     */

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @SuppressWarnings("unchecked")
    @Override
    public final MusicPlaylist newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void transferFrom(MusicPlaylist source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof MusicPlaylist1 : "Violation of: source is of dynamic type Queue1L<?>";

        MusicPlaylist1 localSource = (MusicPlaylist1) source;
        this.rep = localSource.rep;
        localSource.createNewRep();

    }

    @Override
    public final Iterator<Song> iterator() {
        return this.rep.iterator();
    }

}
