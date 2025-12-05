package com.kuspanova.hard.third;

public abstract class MyList<E> {
    protected int size = 0;

    public abstract void add(E element);

    public abstract E get(int index);

    public abstract E remove(int index);

    protected void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
    }
}

