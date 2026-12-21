package algorithm;

import stack.Stack;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class FloodFill implements Runnable {
    private int[] colors;
    private int expectedColor;
    private Stack<Integer> intStack;

    private final BufferedImage image;
    private final Point start;

    private final short width;
    private final short height;
    private final int max;
    public FloodFill(BufferedImage image, Point start) {
        this.image = image;
        this.start = start;
        if(image.getWidth() > Short.MAX_VALUE || image.getHeight() > Short.MAX_VALUE) {
            throw new IllegalArgumentException("Image dimensions too big! FloodFill does not support images beyond " +
                    Short.MAX_VALUE + "x" + Short.MAX_VALUE);
        }
        this.width = (short) image.getWidth();
        this.height = (short) image.getHeight();
        this.max = this.width * this.height;
    }

    public void setup(int expectedColor, Supplier<Stack<Integer>> intStack) {
        this.expectedColor = expectedColor;
        this.colors = new int[this.max];
        for(short y = 0; y < this.height; ++y) {
            for(short x = 0; x < this.width; ++x) {
                this.colors[y * this.width + x] = image.getRGB(x, y);
            }
        }
        if (this.intStack == null || intStack != null) {
            if(intStack != null) {
                this.intStack = intStack.get();
            }
        }
        if(this.intStack == null) {
            throw new IllegalArgumentException("Stack constructor needs to be passed on initial setup!");
        }
    }

    @Override
    public void run() {
        runWithConsumer(null);
    }

    public void runWithConsumer(Consumer<Point> pointConsumer) {
        final Point start = this.start;
        final Stack<Integer> stack = this.intStack;
        final int[] colors = this.colors;

        final short width = this.width;
        final short height = this.height;

        final boolean[] checked = new boolean[this.max];

        stack.push(fromXY(start.x(), start.y()));

        while(!stack.isEmpty()) {
            int p = stack.top();
            stack.pop();

            short x = x(p);
            short y = y(p);

            int index = (int)y * (int)width + (int)x;
            checked[index] = true;

            int rgbValue = colors[index];
            if(rgbValue == expectedColor) {
                if(pointConsumer != null) {
                    pointConsumer.accept(new Point(x, y));
                }

                if(x - 1 >= 0 && !checked[index - 1]) {
                    stack.push(fromXY((short)(x - 1), y));
                }

                if(x + 1 < width && !checked[index + 1]) {
                    stack.push(fromXY((short)(x + 1), y));
                }

                if(y - 1 >= 0 && !checked[index - width]) {
                    stack.push(fromXY(x, (short)(y - 1)));
                }

                if(y + 1 < height && !checked[index + width]) {
                    stack.push(fromXY(x, (short)(y + 1)));
                }
            }
        }
    }

    private static int fromXY(short x, short y) {
        return ((int) x << 16) | (y & 0xFFFF);
    }

    private static short x(int xy) {
        return (short) (xy >> 16);
    }

    private static short y(int xy) {
        return (short) xy;
    }
}
