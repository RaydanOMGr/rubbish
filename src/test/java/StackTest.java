import org.junit.jupiter.api.Test;
import stack.Stack;

import static org.junit.jupiter.api.Assertions.*;

abstract class StackTest {
    protected abstract <T> Stack<T> newStack();

    @Test
    void testUsage() {
        Stack<Integer> intStack = newStack();
        assertTrue(intStack.isEmpty());

        Integer myInt = 500;
        intStack.push(myInt);
        assertFalse(intStack.isEmpty());

        assertEquals(myInt, intStack.top());

        intStack.pop();
        assertTrue(intStack.isEmpty());
    }

}
