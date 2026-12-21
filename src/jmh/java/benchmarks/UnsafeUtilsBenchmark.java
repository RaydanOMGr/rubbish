package benchmarks;

import org.openjdk.jmh.annotations.*;
import stack.ArrayStack;
import stack.LinkedStack;
import stack.Stack;
import unsafe.IUnsafeUtils;
import unsafe.UnsafeUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

@State(Scope.Thread)
public class UnsafeUtilsBenchmark {
    private static final Map<String, Supplier<IUnsafeUtils>> FACTORIES = Map.of(
            "Unsafe", () -> new IUnsafeUtils.UnsafeUtilsImpl(UnsafeUtils.getUnsafe()),
            "Standard", () -> IUnsafeUtils.FALLBACK
    );

    @Param({"Unsafe", "Standard"})
    private String implementation;

    private IUnsafeUtils unsafe;
    private Object[] objectArray;
    private int num;

    @Setup
    public void setup() {
        this.unsafe = FACTORIES.get(implementation).get();
        this.objectArray = new Object[20];
        Arrays.fill(this.objectArray, this.unsafe);
    }

    @Setup(Level.Invocation)
    public void preInvoke() {
        this.num = (this.num + 1) % 20;
    }

    @Benchmark
    public Object get() {
        return this.unsafe.getArrayEl(this.objectArray, this.num);
    }

    @Benchmark
    public void set() {
        this.unsafe.setArrayEl(this.objectArray, this.num, this.unsafe);
    }

    @Benchmark
    public void setWithBoundsCheck() {
        int number = this.num;
        if (number < 0 || number >= this.objectArray.length) return;
        this.unsafe.setArrayEl(this.objectArray, number, this.unsafe);
    }
}
