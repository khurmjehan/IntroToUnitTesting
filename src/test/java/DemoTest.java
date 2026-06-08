import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.After;
import java.io.*;

public class DemoTest {

    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;

    @After
    public void restoreSystemInputOutput() {
        System.setIn(systemIn);
        System.setOut(systemOut);
    }

    // =========================
    // isTriangle TESTS
    // =========================

    @Test
    public void testValidTriangle1() {
        assertTrue(Demo.isTriangle(3, 4, 5));
    }

    @Test
    public void testValidTrianglePermutation() {
        assertTrue(Demo.isTriangle(5, 3, 4));
    }

    @Test
    public void testEquilateralTriangle() {
        assertTrue(Demo.isTriangle(10, 10, 10));
    }

    // ---- Boundary cases (VERY IMPORTANT) ----

    @Test
    public void testBoundaryEqualCase1() {
        assertFalse(Demo.isTriangle(1, 2, 3));
    }

    @Test
    public void testBoundaryEqualCase2() {
        assertFalse(Demo.isTriangle(5, 5, 10));
    }

    @Test
    public void testBoundaryEqualCase3() {
        assertFalse(Demo.isTriangle(2, 3, 5));
    }

    // ---- Invalid triangle cases ----

    @Test
    public void testInvalidSumTooSmall() {
        assertFalse(Demo.isTriangle(1, 1, 5));
    }

    @Test
    public void testInvalidLargeSide() {
        assertFalse(Demo.isTriangle(1, 2, 10));
    }

    // ---- Permutations (kills hidden mutants) ----

    @Test
    public void testPermutation1() {
        assertFalse(Demo.isTriangle(10, 1, 2));
    }

    @Test
    public void testPermutation2() {
        assertFalse(Demo.isTriangle(2, 10, 1));
    }

    @Test
    public void testPermutation3() {
        assertFalse(Demo.isTriangle(1, 10, 2));
    }

    // ---- Edge values ----

    @Test
    public void testZeroSide() {
        assertFalse(Demo.isTriangle(0, 4, 5));
    }

    @Test
    public void testNegativeSide() {
        assertFalse(Demo.isTriangle(-1, 4, 5));
    }

    // =========================
    // MAIN METHOD TESTS
    // =========================

    @Test
    public void testMainValidTriangleOutput() {
        String input = "3\n4\n5\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Demo.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("This is a triangle."));
    }

    @Test
    public void testMainInvalidTriangleOutput() {
        String input = "1\n2\n10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Demo.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("This is not a triangle."));
    }
}

