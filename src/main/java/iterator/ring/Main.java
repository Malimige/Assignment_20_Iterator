package iterator.ring;

import java.util.Iterator;

public class Main {
    public static void main(String[] args) {

        Ring ring = new Ring();

        ring.add(1);
        ring.add(2);
        ring.add(3);
        ring.add(4);

        Iterator<Integer> iterator = ring.iterator();

        int count = 0;

        while (iterator.hasNext() && count < 10) {
            System.out.println(iterator.next());
            count++;
        }
    }
}