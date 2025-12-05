package com.kuspanova.hard.third;

import java.util.Arrays;

public class MyArrayList<E> extends MyList<E> {

    private Object[] data;
    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList() {
        data = new Object[DEFAULT_CAPACITY];
    }

    @Override
    public void add(E element) {
        if (size == data.length) {
            grow();
        }
        data[size++] = element;
    }

    private void grow() {
        data = Arrays.copyOf(data, data.length * 2);
    }

    @Override
    public E get(int index) {
        checkIndex(index);
        return (E) data[index];
    }

    @Override
    public E remove(int index) {
        checkIndex(index);
        E old = (E) data[index];
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        data[--size] = null;
        return old;
    }
}

