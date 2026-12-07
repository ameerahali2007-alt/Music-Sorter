import java.util.Comparator;
import java.util.Queue;

/**
 *
 * MusicPlaylistSecondary.
 */
public abstract class MusicPlaylistSecondary implements MusicPlaylist {

    @Override
    public void flipList() {

        while (this.length() > 1) {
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

        return s.dequeueSong();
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
        return oldFront;

    }

    //Common Methods from Object.

    @Override
    public int hashCode() {
        //Example
        int result = 0; 
        int n = 2;
  
        final int prime = 31;
        final int multiplier = 37;
        
        //CHECKY:
        Iterator<T> it = this.iterator();
        int i = 0;
        while(i < n && it.hasNext()) {
            T x = it.next();
            result = prime * result + multiplier * x.hashCode();
            i++;
        }
        
        return result;
    }

    //equals
    @Override
    public boolean equals(Object obj) {
        boolean equals = false; 
        
        if (this == obj) {
            equals = true;
        }
        if (!(obj instanceof MusicPlaylistSecondary)) {
            equals = false;
        }
        MusicPlaylist<?> q = (MusicPlaylist<?>) obj;
        if (this.length() != q.length()) {
            equals = false;
        }

        //PLEASE CHECKY: 
        Iterator<T> itThis = this.iterator();
        Iterator<?> itOther = q.iterator();
        while (itThis.hasNext() && itOther.hasNext()) {
            T x = itThis.next();
            Object y = itOther.next();
            if (!x.equals(y)) {
                equals = false;
            }
        }

        return equals;
    }

    //toString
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
        //CHECKY: 
        sb.append("]}");
        return sb.toString();
    }


}
