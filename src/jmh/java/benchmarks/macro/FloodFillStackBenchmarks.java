package benchmarks.macro;

import algorithm.FloodFill;
import algorithm.Point;
import org.openjdk.jmh.annotations.*;
import stack.Stack;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
public class FloodFillStackBenchmarks extends StackBenchmarks {
    private FloodFill floodFill;

    @Setup
    public void setup() throws IOException {
        BufferedImage image = ImageIO.read(Stack.class.getResourceAsStream("/maze.png"));
    	Point start = new Point((short) (image.getWidth() / 2 + 1), (short) (image.getHeight() / 2 - 2));
        this.floodFill = new FloodFill(image, start);
    }

    @Setup(Level.Invocation)
    public void setupStack() {
        this.floodFill.setup(0xFFFFFFFF, INT_STACK_FACTORIES.get(implementation));
    }

    @Benchmark
    public void floodFill() {
        this.floodFill.run();
    }
}
