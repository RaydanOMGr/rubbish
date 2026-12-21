package benchmarks.macro;

import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import stack.ArrayStack;
import stack.LinkedStack;
import stack.Stack;

import java.util.Map;
import java.util.function.Supplier;

@State(Scope.Thread)
public abstract class StackBenchmarks {
    protected static final Map<String, Supplier<Stack<Integer>>> INT_STACK_FACTORIES = Map.of(
            "LinkedStack", LinkedStack::new,
            "ArrayStack", ArrayStack::new
    );

    @Param({ "LinkedStack", "ArrayStack" })
    protected String implementation;
}
