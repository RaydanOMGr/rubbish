package benchmarks.macro;

import org.openjdk.jmh.annotations.*;
import stack.Stack;

import java.util.concurrent.ThreadLocalRandom;

@State(Scope.Thread)
public class SpecializedStackPopBenchmarks extends StackBenchmarks {
    private Stack<Integer> intStack;
    private int ops = 0;

    @Setup
    public void setup() {
        this.intStack = INT_STACK_FACTORIES.get(implementation).get();
    }

    @Benchmark
    public void pop() {
        intStack.pop();
    }

    @Setup(Level.Invocation)
    public void setupForInvoke() {
        intStack.push(ThreadLocalRandom.current().nextInt(1000));
    }

    @TearDown(Level.Invocation)
    public void tearDown() {
        if(ops++ > 1000) {
            ops = 0;
        }
    }
}
