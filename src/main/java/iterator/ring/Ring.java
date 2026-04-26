package iterator.ring;

import java.util.Iterator;

public class Ring implements SimpleCollection {

    private Node head = null;
    private Node tail = null;

    @Override
    public boolean add(Integer data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head; // circular link
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head; // keep circular
        }
        return true;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new RingIterator(head);
    }
}