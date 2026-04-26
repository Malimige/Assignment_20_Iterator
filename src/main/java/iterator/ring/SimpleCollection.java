package iterator.ring;

import java.util.Iterator;

public interface SimpleCollection {
    boolean add(Integer element);
    Iterator<Integer> iterator();
}