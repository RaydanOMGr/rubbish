package stack;

import unsafe.UnsafeUtils;

import java.util.Arrays;

public class ArrayStack<ContentType> implements Stack<ContentType>
{
    public static final int DEFAULT_CAPACITY = 16;

    private ContentType[] stack;
    private int size = 0;
//    private int index = -1;

    /**
     * Ein leerer Stapel wird erzeugt. Objekte, die in diesem Stapel verwaltet
     * werden, muessen vom Typ ContentType sein.
     */

    public ArrayStack()
    {
        //noinspection unchecked
        this.stack = (ContentType[])new Object[DEFAULT_CAPACITY];
    }

    @Override
    public boolean isEmpty()
    {
        return size <= 0;
    }

    @Override
    public void push(ContentType pContent)
    {
        if(pContent == null) return;
        int newSize = size + 1;
        if(stack.length < newSize) {
            this.stack = Arrays.copyOf(this.stack, stack.length * 2);
        }

        this.stack[this.size] = pContent;
//        UnsafeUtils.setArrayEl(this.stack, this.size, pContent);
//        this.index = this.size;
        this.size = newSize;
    }

    @Override
    public void pop()
    {
        if(this.isEmpty()) return;
        int newSize = size - 1;

//        this.stack[newSize] = null;
//        UnsafeUtils.setArrayEl(this.stack, newSize, null);
//        this.index = newSize - 1;
        this.size = newSize;
    }

    @Override
    public ContentType top()
    {
//        return this.index < 0 ? null : UnsafeUtils.getArrayEl(this.stack, this.index);
        final ContentType[] stack = this.stack;
//        final int i = this.index;
        final int i = this.size - 1;
        return i < 0 || i >= stack.length ? null : stack[i];
    }

    // ArrayStack spezifische Methoden

    public int getCapacity()
    {
        return this.stack.length;
    }

    public void trimToSize()
    {
        // FIXME: incorrect usage of highestOneBit
        int newCapacity = Math.max(DEFAULT_CAPACITY, Integer.highestOneBit(this.size));
        this.stack = Arrays.copyOf(this.stack, newCapacity);
    }
}
