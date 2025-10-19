package Assigmnet_Stack;

import java.util.EmptyStackException;
import java.util.Arrays;

public class SadaamC1230196 {


    public static void main(String[] args) {
        SadaamC1230196 obj = new SadaamC1230196();
        obj.insert('S');
        obj.insert('A');
        obj.insert('D');
        obj.insert('D');
        obj.display();
        System.out.println("Top character: " + obj.checkTop());
        System.out.println("Removed element: " + obj.takeOut());
        obj.display();
    }

    private Character[] data;
    private int pointer;
    private static final int START = 3;


    public SadaamC1230196() {
        this(START);
    }


    public SadaamC1230196(int capacity) {
        data = new Character[capacity];
        pointer = 0;
    }


    public void insert(char ch) {
        if (pointer == data.length) {
            expand();
        }
        data[pointer] = ch;
        pointer++;
    }


    public char takeOut() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        pointer--;
        char temp = data[pointer];
        data[pointer] = null;
        return temp;
    }


    public char checkTop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return data[pointer - 1];
    }

    public int total() {
        return pointer;
    }


    public boolean isEmpty() {
        return pointer == 0;
    }

    private void expand() {
        data = Arrays.copyOf(data, data.length * 2);
    }


    public void display() {
        System.out.print("Elements: ");
        for (int i = 0; i < pointer; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println("");
    }
}
