package triangle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static triangle.Triangle.Type;
import static triangle.Triangle.Type.*;

import org.junit.jupiter.api.Test;

import triangle.Triangle.Type;

/** Test class for the Triangle implementation. */
public class TriangleTest {

  /** Wrapper to avoid code duplication in test methods. */
  private void testTriangle(Type expected, int a, int b, int c) {
    assertEquals(expected, Triangle.classify(a, b, c));
  }

  @Test
  public void testDummy() {
    // Cover the default constructor.
    Triangle a = new Triangle();
  }

  @Test
  public void testTable() {

    // bad triangle
    testTriangle(INVALID, 0, 0, 0);
    testTriangle(INVALID, 1, 0, 0);
    testTriangle(INVALID, 1, 1, 0);

    // equilateral
    testTriangle(EQUILATERAL, 1, 1, 1);

    // scalene
    testTriangle(SCALENE, 5, 7, 11);

    // bad scalene
    testTriangle(INVALID, 1, 2, 6);
    testTriangle(INVALID, 6, 2, 1);
    testTriangle(INVALID, 1, 6, 2);

    // isosceles
    testTriangle(ISOSCELES, 2, 2, 1);
    testTriangle(ISOSCELES, 2, 1, 2);
    testTriangle(ISOSCELES, 1, 2, 2);

    // bad isosceles
    testTriangle(INVALID, 3, 1, 1);
    testTriangle(INVALID, 1, 3, 1);
    testTriangle(INVALID, 1, 1, 3);

  }
}
