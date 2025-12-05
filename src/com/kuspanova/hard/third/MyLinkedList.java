package com.kuspanova.hard.third;

public class MyLinkedList<E> extends MyList<E> {

    private static class Node<E> {
        E value;
        Node<E> next;

        Node(E value) {
            this.value = value;
        }
    }

    private Node<E> head;

    @Override
    public void add(E element) {
        Node<E> newNode = new Node<>(element);

        if (head == null) {
            head = newNode;
        } else {
            Node<E> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    @Override
    public E get(int index) {
        checkIndex(index);
        Node<E> current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.value;
    }

    @Override
    public E remove(int index) {
        checkIndex(index);

        if (index == 0) {
            E value = head.value;
            head = head.next;
            size--;
            return value;
        }

        Node<E> prev = head;

        for (int i = 0; i < index - 1; i++) {
            prev = prev.next;
        }

        Node<E> removed = prev.next;
        prev.next = removed.next;
        size--;

        return removed.value;
    }
}

