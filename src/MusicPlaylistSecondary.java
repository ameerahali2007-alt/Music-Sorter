import java.util.Comparator;
import java.util.Iterator;

/**
 *
 * MusicPlaylistSecondary.
 */
public abstract class MusicPlaylistSecondary implements MusicPlaylist {

    @Override
    public void flipList() {

        if (this.length() > 1) {
            Song song = this.dequeueSong();
            // recursively flip the list
            this.flipList();
            this.enqueueSong(song);
        }

    }

    @Override
    public Song frontOfList(MusicPlaylist s) {
        assert s != null : "Violation of: s is not null";
        assert s != this : "Violation of: s is not this";

        Song front = s.dequeueSong();
        //Moves the new song to the front and the others to the back of the list:
        while (s.length() > 0) {
            Song song = s.dequeueSong();
            this.enqueueSong(song);
        }

        return front;
    }

    @Override
    public void sort(Comparator<Song> order) {
        assert order != null : "Violation of: order is not null";

        MusicPlaylist sorted = this.newInstance();
        while (this.length() > 0) {
            Song min = this.dequeueSong();

            for (int i = 0; i < sorted.length() - 1; i++) {
                // removing the new front
                Song compareMin = sorted.dequeueSong();
                if (order.compare(min, compareMin) < 0) {
                    this.enqueueSong(min);
                    min = compareMin;
                } else {
                    this.enqueueSong(compareMin);
                }
                this.transferFrom(sorted);
            }

        }

    }

    @Override
    public Song replaceFront(Song x) {
        assert x != null : "Violation of: x is not null";

        Song oldFront = this.dequeueSong();
        this.enqueueSong(x);

        //To move the new song to the front:
        for (int i = 0; i < this.length() - 1; i++) {
            Song song = this.dequeueSong();
            this.enqueueSong(song);
        }

        return oldFront;

    }

    @Override
    public int hashCode() {
        //Example
        int result = 0;
        int n = 2;

        final int prime = 17;
        // TODO: justify this
        //Explain the choice of prime number.
        final int multiplier = 37;

        //CHECKY:
        Iterator<Song> it = this.iterator();
        int i = 0;
        while (i < n && it.hasNext()) {
            Song x = it.next();
            result = prime * result + multiplier * x.hashCode();
            i++;
        }

        return result;
    }

    /**
     * (non-Javadoc).
     *
     */
    @Override
    public boolean equals(Object obj) {

        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicPlaylistSecondary)) {
            return false;
        }
        MusicPlaylist q = (MusicPlaylist) obj;
        if (this.length() != q.length()) {
            return false;
        }

        //PLEASE CHECKY:
        Iterator<Song> itThis = this.iterator();
        Iterator<?> itOther = q.iterator();
        while (itThis.hasNext() && itOther.hasNext()) {
            Song x = itThis.next();
            Object y = itOther.next();
            if (!x.equals(y)) {
                return false;
            }
        }

        return true;
    }

    /**
     * (non-Javadoc).
     *
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MusicPlaylistSecondary{");
        sb.append("length=").append(this.length());
        sb.append(", songs=[");

        Iterator<Song> it = this.iterator();
        while (it.hasNext()) {
            Song song = it.next();
            sb.append(song.toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }

        sb.append("]}");
        return sb.toString();
    }

}
