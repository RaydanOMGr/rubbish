package stack;

class LinkedStackTest extends StackTest {
    @Override
    protected <T> Stack<T> newStack() {
        return new LinkedStack<>();
    }
}
