package benchmarks.macro;

import org.openjdk.jmh.annotations.*;
import stack.Stack;

@State(Scope.Thread)
public class SpecializedStackTopBenchmarks extends StackBenchmarks {
    private Stack<Integer> intStack;

    @Setup
    public void setup() {
        this.intStack = INT_STACK_FACTORIES.get(implementation).get();
        this.intStack.push(1500);
    }

    @Benchmark
    public Integer top() {
        return intStack.top();
    }
}
