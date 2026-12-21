package benchmarks;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.infra.Blackhole;
import stack.ArrayStack;
import stack.LinkedStack;

public class CommonStackBenchmarks {
    @Benchmark
    public ArrayStack<Integer> arrayStack(Blackhole hole) {
        ArrayStack<Integer> intStack = new ArrayStack<>();
        for(int i = 0; i < 10000; ++i) {
            intStack.push(i * 2);
        }

        hole.consume(intStack.top());

        while(!intStack.isEmpty()) {
            intStack.pop();
        }
        return intStack;
    }

    @Benchmark
    public LinkedStack<Integer> linkedStack(Blackhole hole) {
        LinkedStack<Integer> intStack = new LinkedStack<>();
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
