package stack;

import java.util.EmptyStackException;

/**
 * An array-based implementation of a stack.
 *
 * @param <T> the type of elements stored in the stack
 */
public class ArrayStack<T> {
    private static final int DEFAULT_CAPACITY = 10;
    private T[] stack;
    private int top;

    /**
     * Constructs an ArrayStack with a specified capacity.
     *
     * @param capacity the initial capacity of the stack
     */
    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity) {
        // TODO: Initialize the stack array and top index
    }

    /**
     * Constructs an ArrayStack with the default capacity.
     */
    public ArrayStack() {
        // TODO: Call the other constructor with the default capacity
    }

    /**
     * Pushes an item onto the stack.
     *
     * @param item the item to be pushed onto the stack
     */
    public void push(T item) {
        // TODO: Implement push logic, resizing if necessary
    }

    /**
     * Removes and returns the top item of the stack.
     *
     * @return the popped item
     * @throws EmptyStackException if the stack is empty
     */
    public T pop() {
        // TODO: Implement pop logic
        return null;
    }

    /**
     * Returns the top item of the stack without removing it.
     *
     * @return the top item
     * @throws EmptyStackException if the stack is empty
     */
    public T peek() {
        // TODO: Implement peek logic
        return null;
    }

    /**
     * Checks if the stack is empty.
     *
     * @return true if the stack is empty, false otherwise
     */
    public boolean isEmpty() {
        // TODO: Implement isEmpty logic
        return false;
    }

    /**
     * Returns the number of elements in the stack.
     *
     * @return the size of the stack
     */
    public int size() {
        // TODO: Implement size logic
        return 0;
    }

    /**
     * Resizes the internal array to a new capacity.
     *
     * @param newCapacity the new capacity of the stack
     */
    @SuppressWarnings("unchecked")
    private void resize(int newCapacity) {
        // TODO: Implement resize logic
    }
}