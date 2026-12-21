import org.junit.jupiter.api.Test;
import stack.ArrayStack;
import stack.Stack;

import static org.junit.jupiter.api.Assertions.*;

class ArrayStackTest extends StackTest {
    @Override
    protected <T> Stack<T> newStack() {
        return new ArrayStack<>();
    }

    @Test
    void testExpansionBehavior() {
        ArrayStack<Integer> intStack = new ArrayStack<>();
        assertEquals(ArrayStack.DEFAULT_CAPACITY, intStack.getCapacity());

        int elementsToAdd = intStack.getCapacity() + 1;
        for(int i = 0; i < elementsToAdd; ++i) {
            intStack.push(i);
        }

        assertEquals(ArrayStack.DEFAULT_CAPACITY * 2, intStack.getCapacity());
    }

    @Test
    void testShrinkageBehavior() {
        ArrayStack<Integer> intStack = new ArrayStack<>();
        assertEquals(ArrayStack.DEFAULT_CAPACITY, intStack.getCapacity());

        int elementsToAdd = intStack.getCapacity() + 1;
        for(int i = 0; i < elementsToAdd; ++i) {
            intStack.push(i);
        }

        assertEquals(ArrayStack.DEFAULT_CAPACITY * 2, intStack.getCapacity());

        while(!intStack.isEmpty()) {
            intStack.pop();
        }

        intStack.trimToSize();

        assertEquals(ArrayStack.DEFAULT_CAPACITY, intStack.getCapacity());
    }
}
