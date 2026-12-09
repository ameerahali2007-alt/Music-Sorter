import java.util.Comparator;
import java.util.Iterator;

import components.queue.Queue;
import components.queue.Queue1L;

/**
 *
 * MusicPlaylistSecondary.
 */
public abstract class MusicPlaylistSecondary implements MusicPlaylist {

    /**
     * (non-Javadoc to make CheckStyle Happy).
     */
    @Override
    public void flipList() {

        if (this.length() > 1) {
            Song song = this.dequeueSong();
            // recursively flip the list
            this.flipList();
            this.enqueueSong(song);
        }

    }

    /**
     * (non-Javadoc to make CheckStyle Happy).
     */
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

    /**
     * (non-Javadoc to make CheckStyle Happy).
     */
    @Override
    public void sort(Comparator<Song> order) {
        assert order != null : "Violation of: order is not null";

        Queue<Song> q = new Queue1L<>();
        while (this.length() > 0) {
            q.enqueue(this.dequeueSong());
        }
        q.sort(order);
        while (q.length() > 0) {
            this.enqueueSong(q.dequeue());
        }

    }

    /**
     * (non-Javadoc to make CheckStyle Happy).
     */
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

    /**
     * (non-Javadoc to make CheckStyle Happy).
     */
    @Override
    public int hashCode() {
        //Example
        int result = 0;
        int n = 2;

        final int prime = 17;
        //I used the number 17 to give more unique numbers to the hash code
        //Along with it also being a prime number.

        final int multiplier = 37;
        //This is also to make the hashCode more unique and efficient
        //Also needing to be a prime number.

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
     * (non-Javadoc to make CheckStyle Happy).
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
     * (non-Javadoc to make CheckStyle Happy).
     *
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
