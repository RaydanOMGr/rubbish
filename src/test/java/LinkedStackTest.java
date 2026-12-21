import stack.LinkedStack;
import stack.Stack;

class LinkedStackTest extends StackTest {
    @Override
    protected <T> Stack<T> newStack() {
        return new LinkedStack<>();
    }
}
