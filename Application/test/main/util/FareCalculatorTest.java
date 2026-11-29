package main.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import main.util.FareCalculator.FareValidityLength;

public class FareCalculatorTest {
	@Test
	void testEndCalculationTwoWeeks() {
		LocalDate expected = LocalDate.of(2026, 11, 15);
		LocalDate start = LocalDate.of(2026, 11, 1);
		LocalDate actual = FareCalculator.calculate(start, FareValidityLength.TWOWEEKS);
		assertEquals(expected, actual);
	}
	
	@Test
	void testEndCalculationTwoWeeksOverflow() {
		LocalDate expected = LocalDate.of(2026, 12, 4);
		LocalDate start = LocalDate.of(2026, 11, 20);
		LocalDate actual = FareCalculator.calculate(start, FareValidityLength.TWOWEEKS);
		assertEquals(expected, actual);
	}
	
	@Test
	void testEndCalculationOneMonthOverflow() {
		LocalDate expected = LocalDate.of(2026, 12, 1);
		LocalDate start = LocalDate.of(2026, 11, 1);
		LocalDate actual = FareCalculator.calculate(start, FareValidityLength.ONEMONTH);
		assertEquals(expected, actual);
	}
	
	@Test
	void testEndCalculationOneMonth() {
		LocalDate expected = LocalDate.of(2026, 12, 31);
		LocalDate start = LocalDate.of(2026, 12, 1);
		LocalDate actual = FareCalculator.calculate(start, FareValidityLength.ONEMONTH);
		assertEquals(expected, actual);
	}
	
	@Test
	void testEndCalculationOneYear() {
		LocalDate expected = LocalDate.of(2026, 12, 1).plusDays(365);
		LocalDate start = LocalDate.of(2026, 12, 1);
		LocalDate actual = FareCalculator.calculate(start, FareValidityLength.ONEYEAR);
		assertEquals(expected, actual);
	}
	
	@Test
	void testPriceTwoWeeks() {
		assertEquals(7500, FareCalculator.priceCalculator(FareValidityLength.TWOWEEKS));
	}
	
	@Test
	void testPriceOneMonth() {
		assertEquals(9850, FareCalculator.priceCalculator(FareValidityLength.ONEMONTH));
	}
	
	@Test
	void testPriceOneYear() {
		assertEquals(75000, FareCalculator.priceCalculator(FareValidityLength.ONEYEAR));
	}
}
