# Array Put Benchmarks
This shows a multitude of runs of SpecializedStackTopBenchmarks with different implementations of `ArrayStack#top`

## unsafe
### Code
```java
public ContentType top()
{
    return this.index < 0 ? null : UnsafeUtils.getArrayEl(this.stack, this.index);
}
```

### Result
Shows about 3.6 billion ops/s on average, resulting in the most inoptimal implementation of `top()`

This happens due to the IUnsafeUtils indirection introducing a significant overhead, as well as having to manually calculate the index with multiple field reads, leading to it being less optimal 

## standard
### Code
```java
public ContentType top()
{
    return this.index < 0 ? null : this.stack[this.index];
}
```

### Result
Shows about 4.6 billion ops/s on average, which is a significant improvement over `unsafe`

This is due to it avoiding a lot of overhead coming from the aforementioned indirection and calculation overhead, causing it to be more optimal

## opt
### Code
```java
public ContentType top()
{
    ContentType[] stack = this.stack;
    int i = this.index;
    return i < 0 || i >= stack.length ? null : stack[i];
}
```

### Result
Shows about 4.7 billion ops/s on average, which is an insignificant improvement over `standard`

The reason it performs a tiny bit better is most likely due to caching the field reads, meaning the value of index or stack cannot change now, and due to an additional upper bounds check, which most likely allows the JIT to lighten the bounds check.

### optfinal
### Code
```java
public ContentType top()
{
    final ContentType[] stack = this.stack;
    final int i = this.index;
    return i < 0 || i >= stack.length ? null : stack[i];
}
```

### Result
Shows about 4.7 billions ops/s on average, which is essentially no improvement over `opt`