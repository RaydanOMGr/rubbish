package algorithm;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import stack.ArrayStack;
import stack.Stack;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class FloodFillTest {
    @Test
    @Order(1)
    void verifyMazeResources() {
        assertNotNull(Stack.class.getResourceAsStream("/test_maze.png"));
        // result template made using GIMP flood fill tool
        assertNotNull(Stack.class.getResourceAsStream("/test_maze_result.png"));

        //noinspection DataFlowIssue
        BufferedImage maze = assertDoesNotThrow(() -> ImageIO.read(Stack.class.getResourceAsStream("/test_maze.png")));
        //noinspection DataFlowIssue
        BufferedImage result = assertDoesNotThrow(() -> ImageIO.read(Stack.class.getResourceAsStream("/test_maze_result.png")));

        assertEquals(maze.getWidth(), result.getWidth());
        assertEquals(maze.getHeight(), result.getHeight());
    }

    @Test
    @Order(2)
    void tryFloodFill() {
        //noinspection DataFlowIssue
        BufferedImage image = assertDoesNotThrow(() -> ImageIO.read(Stack.class.getResourceAsStream("/test_maze.png")));
        //noinspection DataFlowIssue
        BufferedImage expected = assertDoesNotThrow(() -> ImageIO.read(Stack.class.getResourceAsStream("/test_maze_result.png")));
        Point start = new Point((short) (image.getWidth() / 2 + 1), (short) (image.getHeight() / 2 - 2));

        FloodFill algo = assertDoesNotThrow(() -> new FloodFill(image, start)); // can throw if image too big
        int expectedColor = 0xFFFFFFFF;
        algo.setup(expectedColor, ArrayStack::new);

        int[] pixels = new int[image.getWidth() * image.getHeight()];
        algo.runWithConsumer((p) -> {
            pixels[p.y() * image.getWidth() + p.x()] = expectedColor;
        });

        for(int y = 0; y < image.getHeight(); ++y) {
            for(int x = 0; x < image.getWidth(); ++x) {
                assertEquals(expected.getRGB(x, y), pixels[y * image.getWidth() + x], "Pixel: " + x + ", " + y + " not equal");
            }
        }
    }
}
