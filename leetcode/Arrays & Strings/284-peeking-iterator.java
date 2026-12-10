// Java Iterator interface reference:
// https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html

import java.util.*;

class PeekingIterator implements Iterator<Integer> {
    private Iterator<Integer> iterator;
    private Integer nextElement;
    private boolean hasCachedElement;

    public PeekingIterator(Iterator<Integer> iterator) {
        this.iterator = iterator;
        advance();
    }

    public Integer peek() {
        if (!hasCachedElement) {
            throw new NoSuchElementException();
        }
        return nextElement;
    }

    @Override
    public Integer next() {
        if (!hasCachedElement) {
            throw new NoSuchElementException();
        }

        Integer result = nextElement;
        advance();
        return result;
    }

    @Override
    public boolean hasNext() {
        return hasCachedElement;
    }

    private void advance() {
        if (iterator.hasNext()) {
            nextElement = iterator.next();
            hasCachedElement = true;
        } else {
            nextElement = null;
            hasCachedElement = false;
        }
    }
}