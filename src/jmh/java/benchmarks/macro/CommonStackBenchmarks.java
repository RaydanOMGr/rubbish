package benchmarks.macro;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.infra.Blackhole;
import stack.Stack;

public class CommonStackBenchmarks extends StackBenchmarks {
    @Benchmark
    public Stack<Integer> testStack(Blackhole hole) {
        Stack<Integer> intStack = INT_STACK_FACTORIES.get(implementation).get();
        for(int i = 0; i < 10000; ++i) {
            intStack.push(i * 2);
        }

        hole.consume(intStack.top());

        while(!intStack.isEmpty()) {
            intStack.pop();
        }
        return intStack;
    }
}
