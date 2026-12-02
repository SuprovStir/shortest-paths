package triangle;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestTriangle {

	@Test
	public void testScalene() {
		assertEquals(Triangle.SCALENE, Triangle.classifyTriangle(2, 6, 7));
	}

	@Test
	public void testEquilateral() {
		assertEquals(Triangle.EQUALATERAL, Triangle.classifyTriangle(2, 2, 2));
	}

	@Test
	public void testInvalidBoundary() {
		// a + b == c, so the <= matters
		assertEquals(Triangle.INVALID, Triangle.classifyTriangle(1, 2, 3));
	}

	@Test
	public void testIsoscelesFirstTwoEqual() {
		// a == b true (and b == c false, so not equilateral)
		assertEquals(Triangle.ISOCELES, Triangle.classifyTriangle(2, 2, 3));
	}

	@Test
	public void testIsoscelesLastTwoEqual() {
		// a == b false, b == c true
		assertEquals(Triangle.ISOCELES, Triangle.classifyTriangle(2, 3, 3));
	}

	@Test
	public void testSwapAllThree() {
		// a > b, a > c and b > c are all true
		assertEquals(Triangle.SCALENE, Triangle.classifyTriangle(7, 6, 2));
	}

	@Test
	public void testSwapFirstOnly() {
		// only a > b is true
		assertEquals(Triangle.SCALENE, Triangle.classifyTriangle(6, 2, 7));
	}

	@Test
	public void testSwapSecondOnly() {
		// only a > c is true (needs a == b for b > c to stay false)
		assertEquals(Triangle.ISOCELES, Triangle.classifyTriangle(3, 3, 2));
	}

	@Test
	public void testSwapThirdOnly() {
		// only b > c is true
		assertEquals(Triangle.SCALENE, Triangle.classifyTriangle(2, 7, 6));
	}
}