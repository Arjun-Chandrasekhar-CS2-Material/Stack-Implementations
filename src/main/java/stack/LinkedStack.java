package stack;

import java.util.EmptyStackException;

/**
 * A linked list-based implementation of a stack.
 *
 * @param <T> the type of elements stored in the stack
 */
public class LinkedStack<T> {
    /**
     * A node class for the linked stack.
     *
     * @param <T> the type of element stored in the node
     */
    private static class Node<T> {
        T data;
        Node<T> next;

        /**
         * Constructs a Node with the given data and reference to the next node.
         *
         * @param data the data stored in the node
         * @param next the reference to the next node
         */
        Node(T data, Node<T> next) {
            // TODO: Initialize the node fields
        }
    }

    private Node<T> top;
    private int size;

    /**
     * Pushes an item onto the stack.
     *
     * @param item the item to be pushed onto the stack
     */
    public void push(T item) {
        // TODO: Implement push logic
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
}