package stack;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.EmptyStackException;

/**
 * Test cases for the ArrayStack implementation.
 */
public class ArrayStackTest {

    @Test
    void testPushAndPop() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
    }

    @Test
    void testPeek() {
        ArrayStack<String> stack = new ArrayStack<>();
        stack.push("A");
        stack.push("B");

        assertEquals("B", stack.peek());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.peek());
    }

    @Test
    void testIsEmpty() {
        ArrayStack<Double> stack = new ArrayStack<>();
        assertTrue(stack.isEmpty());

        stack.push(3.14);
        assertFalse(stack.isEmpty());

        stack.pop();
        assertTrue(stack.isEmpty());
    }

    @Test
    void testSize() {
        ArrayStack<Character> stack = new ArrayStack<>();
        assertEquals(0, stack.size());

        stack.push('X');
        stack.push('Y');
        stack.push('Z');

        assertEquals(3, stack.size());
        stack.pop();
        assertEquals(2, stack.size());
    }

    @Test
    void testResize() {
        ArrayStack<Integer> stack = new ArrayStack<>(2);
        stack.push(1);
        stack.push(2);
        stack.push(3); // Should trigger a resize

        assertEquals(3, stack.size());
        assertEquals(3, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
    }

    @Test
    void testPopOnEmptyStack() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        assertThrows(EmptyStackException.class, () -> stack.pop());
    }

    @Test
    void testPeekOnEmptyStack() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        assertThrows(EmptyStackException.class, () -> stack.peek());
    }
}