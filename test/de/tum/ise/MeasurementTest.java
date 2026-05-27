package de.tum.ise;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MeasurementTest {

	// TODO: Implement testSimpleAdd()
	@Test
	void testSimpleAdd() {
		assertEquals(new Measurement(2, Units.M), new Measurement(1, Units.M).add(new Measurement(1, Units.M)));
        fail("Test is not implemented yet");
	}

	// TODO: Implement testSimpleSubtract()
	@Test
	void testSimpleSubtract() {
    assertEquals(new Measurement(1, Units.M), new Measurement(2, Units.M).subtract(new Measurement(1, Units.M)));
        fail("Test is not implemented yet");
	}

	// TODO: Implement testInvalidAdd()
	@Test
	void testInvalidAdd() {
		assertThrows(IllegalArgumentException.class,()->new Measurement(1, Units.M).add(new Measurement(1, Units.CM)));
        fail("Test is not implemented yet");
	}
}
