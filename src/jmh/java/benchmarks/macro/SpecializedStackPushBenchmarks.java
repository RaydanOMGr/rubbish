package benchmarks.macro;

import org.openjdk.jmh.annotations.*;
import stack.Stack;

@State(Scope.Thread)
public class SpecializedStackPushBenchmarks extends StackBenchmarks {
    private Stack<Integer> intStack;
    private int ops = 0;

    @Setup
    public void setup() {
        this.intStack = INT_STACK_FACTORIES.get(implementation).get();
    }

    @Benchmark
    public void push() {
        intStack.push(150);
    }

    @TearDown(Level.Invocation)
    public void tearDown() {
        if(ops++ > 1000) {
            this.intStack = INT_STACK_FACTORIES.get(implementation).get();
            ops = 0;
        }
    }
}
