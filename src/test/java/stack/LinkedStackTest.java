package stack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

/**
 * Test cases for the LinkedStack implementation.
 */
public class LinkedStackTest {

    @Test
    void testPushAndPopLifoOrder() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        stack.push(5);
        stack.push(10);
        stack.push(15);

        assertEquals(15, stack.pop());
        assertEquals(10, stack.pop());
        assertEquals(5, stack.pop());
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void testPeekDoesNotModifyStack() {
        LinkedStack<String> stack = new LinkedStack<>();
        stack.push("Alpha");
        stack.push("Beta");

        assertEquals("Beta", stack.peek());
        assertEquals(2, stack.size());
        assertEquals("Beta", stack.pop());
        assertEquals("Alpha", stack.peek());
        assertEquals(1, stack.size());
    }

    @Test
    void testEmptyStateAfterPushAndPop() {
        LinkedStack<Double> stack = new LinkedStack<>();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());

        stack.push(2.71);
        assertFalse(stack.isEmpty());

        assertEquals(2.71, stack.pop());
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void testSizeTracksPushesAndPops() {
        LinkedStack<Character> stack = new LinkedStack<>();
        assertEquals(0, stack.size());

        stack.push('A');
        stack.push('B');
        stack.push('C');
        assertEquals(3, stack.size());

        assertEquals('C', stack.pop());
        assertEquals(2, stack.size());
        assertEquals('B', stack.pop());
        assertEquals(1, stack.size());
    }

    @Test
    void testLargeNumberOfPushesAndPops() {
        final int count = 10_000;
        LinkedStack<Integer> stack = new LinkedStack<>();

        for (int i = 0; i < count; i++) {
            stack.push(i);
            assertEquals(i + 1, stack.size());
            assertEquals(i, stack.peek());
        }

        for (int i = count - 1; i >= 0; i--) {
            assertEquals(i, stack.pop());
            assertEquals(i, stack.size());
        }

        assertTrue(stack.isEmpty());
    }

    @Test
    void testStackCanBeReusedAfterEmptying() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        stack.push(1);
        stack.push(2);
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());

        stack.push(3);
        stack.push(4);
        assertEquals(4, stack.peek());
        assertEquals(4, stack.pop());
        assertEquals(3, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void testInterleavedPushPopOperations() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        stack.push(1);
        stack.push(2);
        assertEquals(2, stack.pop());
        stack.push(3);
        stack.push(4);
        assertEquals(4, stack.pop());
        assertEquals(3, stack.pop());
        stack.push(5);

        assertEquals(1, stack.size());
        assertEquals(5, stack.peek());
        assertEquals(5, stack.pop());
        assertEquals(1, stack.size());
        assertEquals(1, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void testNullCanBeStoredAndPopped() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        stack.push(null);

        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
        assertNull(stack.peek());
        assertNull(stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void testPopOnEmptyStack() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        assertThrows(EmptyStackException.class, stack::pop);

        stack.push(1);
        stack.pop();
        assertThrows(EmptyStackException.class, stack::pop);
    }

    @Test
    void testPeekOnEmptyStack() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        assertThrows(EmptyStackException.class, stack::peek);

        stack.push(1);
        assertEquals(1, stack.peek());
        stack.pop();
        assertThrows(EmptyStackException.class, stack::peek);
    }
}
