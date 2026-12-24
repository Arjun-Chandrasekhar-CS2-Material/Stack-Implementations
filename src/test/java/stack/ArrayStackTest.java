package stack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

/**
 * Test cases for the ArrayStack implementation.
 */
public class ArrayStackTest {

    @Test
    void testPushAndPopLifoOrder() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void testPeekDoesNotModifyStack() {
        ArrayStack<String> stack = new ArrayStack<>();
        stack.push("A");
        stack.push("B");

        assertEquals("B", stack.peek());
        assertEquals(2, stack.size());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.peek());
        assertEquals(1, stack.size());
    }

    @Test
    void testEmptyStateAfterPushAndPop() {
        ArrayStack<Double> stack = new ArrayStack<>();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());

        stack.push(3.14);
        assertFalse(stack.isEmpty());

        assertEquals(3.14, stack.pop());
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void testSizeTracksPushesAndPops() {
        ArrayStack<Character> stack = new ArrayStack<>();
        assertEquals(0, stack.size());

        stack.push('X');
        stack.push('Y');
        stack.push('Z');
        assertEquals(3, stack.size());

        assertEquals('Z', stack.pop());
        assertEquals(2, stack.size());
        assertEquals('Y', stack.pop());
        assertEquals(1, stack.size());
    }

    @Test
    void testResizeMultipleTimes() {
        ArrayStack<Integer> stack = new ArrayStack<>(1);
        for (int i = 0; i < 32; i++) {
            stack.push(i);
        }

        assertEquals(32, stack.size());
        for (int i = 31; i >= 0; i--) {
            assertEquals(i, stack.pop());
        }
        assertTrue(stack.isEmpty());
    }

    @Test
    void testLargeNumberOfPushesAndPops() {
        final int count = 10_000;
        ArrayStack<Integer> stack = new ArrayStack<>(2);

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
        ArrayStack<Integer> stack = new ArrayStack<>(2);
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
        ArrayStack<Integer> stack = new ArrayStack<>(2);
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
    void testNullCanBeStoredAndPopulated() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        stack.push(null);

        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
        assertNull(stack.peek());
        assertNull(stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void testPopOnEmptyStack() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        assertThrows(EmptyStackException.class, stack::pop);

        stack.push(1);
        stack.pop();
        assertThrows(EmptyStackException.class, stack::pop);
    }

    @Test
    void testPeekOnEmptyStack() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        assertThrows(EmptyStackException.class, stack::peek);

        stack.push(1);
        assertEquals(1, stack.peek());
        stack.pop();
        assertThrows(EmptyStackException.class, stack::peek);
    }
}
