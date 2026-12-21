package benchmarks;

import org.openjdk.jmh.annotations.*;
import stack.ArrayStack;
import stack.LinkedStack;
import stack.Stack;

import java.util.Map;
import java.util.function.Supplier;

@State(Scope.Thread)
public class SpecializedStackTopBenchmarks {
    private static final Map<String, Supplier<Stack<Integer>>> FACTORIES = Map.of(
            "LinkedStack", LinkedStack::new,
            "ArrayStack", ArrayStack::new
    );

    @Param({ "LinkedStack", "ArrayStack" })
    private String newStackFactory;

    private Stack<Integer> intStack;

    @Setup
    public void setup() {
        this.intStack = FACTORIES.get(newStackFactory).get();
        this.intStack.push(1500);
    }

    @Benchmark
    public Integer top() {
        return intStack.top();
    }
}
