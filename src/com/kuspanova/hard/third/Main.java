package com.kuspanova.hard.third;

public class Main {
    public static void main(String[] args) {

        MyList<Integer> arrayList = new MyArrayList<>();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        System.out.println(arrayList.get(1));
        arrayList.remove(0);
        System.out.println(arrayList.get(1));

        MyList<String> linkedList = new MyLinkedList<>();
        linkedList.add("A");
        linkedList.add("B");
        linkedList.add("C");
        System.out.println(linkedList.get(2));
        linkedList.remove(1);
        System.out.println(linkedList.get(1));
    }
}

