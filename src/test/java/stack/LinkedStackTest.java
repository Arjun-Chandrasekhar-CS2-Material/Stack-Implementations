package stack;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.EmptyStackException;

/**
 * Test cases for the LinkedStack implementation.
 */
public class LinkedStackTest {

    @Test
    void testPushAndPop() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        stack.push(5);
        stack.push(10);
        stack.push(15);

        assertEquals(15, stack.pop());
        assertEquals(10, stack.pop());
        assertEquals(5, stack.pop());
    }

    @Test
    void testPeek() {
        LinkedStack<String> stack = new LinkedStack<>();
        stack.push("Alpha");
        stack.push("Beta");

        assertEquals("Beta", stack.peek());
        assertEquals("Beta", stack.pop());
        assertEquals("Alpha", stack.peek());
    }

    @Test
    void testIsEmpty() {
        LinkedStack<Double> stack = new LinkedStack<>();
        assertTrue(stack.isEmpty());

        stack.push(2.71);
        assertFalse(stack.isEmpty());

        stack.pop();
        assertTrue(stack.isEmpty());
    }

    @Test
    void testSize() {
        LinkedStack<Character> stack = new LinkedStack<>();
        assertEquals(0, stack.size());

        stack.push('A');
        stack.push('B');
        stack.push('C');

        assertEquals(3, stack.size());
        stack.pop();
        assertEquals(2, stack.size());
    }

    @Test
    void testPopOnEmptyStack() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        assertThrows(EmptyStackException.class, () -> stack.pop());
    }

    @Test
    void testPeekOnEmptyStack() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        assertThrows(EmptyStackException.class, () -> stack.peek());
    }
}