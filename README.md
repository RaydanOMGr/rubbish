# Rubbish

[__English__] [[German](README_DE.md)]

Rubbish is a project to test and benchmark an ArrayStack against a LinkedStack based on the interface provided by the Qualitäts- und UnterstützungsAgentur – Landesinstitut für Schule in NRW, Germany

## Backstory
In school, we had to implement a linked stack based on the aforementioned interface that I found in [this](https://lehrplannavigator.nrw.de/system/files/media/document/file/dokumentation_za-if_gk-lk_ab_2018_2021_12_22.pdf) document

To me implementing a stack as a linked structure seemed slightly inefficient at the time; I did not realize how truly efficient linked data structures are at push and pop kind of operations, where random access is not required

I thought implementing it as an array backed structure wouldn't cause significant loss of performance while helping allocation rates and cache hits

So I transformed the Stack into an interface at [`src/main/java/stack/Stack.java`](src/main/java/stack/Stack.java), implemented it as an ArrayStack and a LinkedStack, wrote tests to ensure their behaviour matches and that they work correctly and started with the benchmarks

## Results
Initially, the ArrayStack implementation has shown to be slower in all regards:
1. [Pushing](src/jmh/java/benchmarks/macro/SpecializedStackPushBenchmarks.java)
2. [Popping](src/jmh/java/benchmarks/macro/SpecializedStackPopBenchmarks.java)
3. [Retrieving top element](src/jmh/java/benchmarks/macro/SpecializedStackTopBenchmarks.java)
4. [Combined benchmark that tests all of those a somewhat realistic scenario](src/jmh/java/benchmarks/macro/CommonStackBenchmarks.java)

After careful profiling and benchmarking, I have managed to optimize the implementation using Unsafe, reducing the margin by which the two implementations differ in performance and making the combined benchmark (number 4) perform better on the array backed implementation

This is likely related to ArrayStack having to allocate significantly fewer objects, as well as storing references in contiguous memory, leading to fewer L1 cache misses

Verdict: for long-lasting operations in which the stack is not a hot spot, the linked implementation is better; for short bursts or memory constrained scenarios the array-backed implementation may perform better, especially if preallocated with sufficient capacity

## Environment
All the benchmarks were performed on my desktop PC with:
- CPU: AMD Ryzen 9 7900 (12 cores, 24 threads)
- RAM: 32GB DDR5 (running at 4800 MT/s, 2x16GB)
- OS: Linux archlinux 6.18.68-2-lts #1 SMP PREEMPT_DYNAMIC Mon, 14 Dec 2026 17:35:46 +0000 x86_64 GNU/Linux
- JDK: openjdk version "25.0.5.1" 2026-11-17<br>
  OpenJDK Runtime Environment (build 25.0.5.1)<br>
  OpenJDK 64-Bit Server VM (build 25.0.5.1, mixed mode, sharing)