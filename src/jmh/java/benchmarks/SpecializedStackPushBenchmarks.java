package benchmarks;

import org.openjdk.jmh.annotations.*;
import stack.ArrayStack;
import stack.LinkedStack;
import stack.Stack;

import java.util.Map;
import java.util.function.Supplier;

@State(Scope.Thread)
public class SpecializedStackPushBenchmarks {
    private static final Map<String, Supplier<Stack<Integer>>> FACTORIES = Map.of(
            "LinkedStack", LinkedStack::new,
            "ArrayStack", ArrayStack::new
    );

    @Param({ "LinkedStack", "ArrayStack" })
    private String newStackFactory;

    private Stack<Integer> intStack;
    private int ops = 0;

    @Setup
    public void setup() {
        this.intStack = FACTORIES.get(newStackFactory).get();
    }

    @Benchmark
    public void push() {
        intStack.push(150);
    }

    @TearDown(Level.Invocation)
    public void tearDown() {
        if(ops++ > 1000) {
            this.intStack = FACTORIES.get(newStackFactory).get();
            ops = 0;
        }
    }
}
