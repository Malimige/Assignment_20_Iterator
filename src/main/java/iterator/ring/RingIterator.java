package iterator.ring;

import java.util.Iterator;

public class RingIterator implements Iterator<Integer> {

    private Node current;

    public RingIterator(Node start) {
        this.current = start;
    }

    @Override
    public boolean hasNext() {
        return current != null;
    }

    @Override
    public Integer next() {
        int data = current.data;
        current = current.next; // moves in circle
        return data;
    }
}