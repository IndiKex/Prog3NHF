package main.backend.maps.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StopTimeTest {
	
	Service service;
	Trip trip;
	
	@BeforeEach
	void createServiceTrip() {
		service = new Service(true, true, true, true, true, false, false, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31));
		trip = new Trip("", service, null, null);
	}
	
	@Test
	void testParseTime() {
		int actual = StopTime.parseTime("01:32:10");
		assertEquals(5530, actual);
	}
	
	@Test
	void testParseTimeOverflow() {
		int actual = StopTime.parseTime("25:32:10");
		assertEquals(91930, actual);
	}
	
	@Test
	void testCalculateDepartureTime() {
		StopTime stopTime = new StopTime(null, trip, 9130, 5530, 0);
		LocalDateTime actual = stopTime.calculateDepartureTime(LocalDate.of(2026, 11, 25)); // Wednesday
		assertEquals(LocalDateTime.of(2026, 11, 25, 1, 32, 10), actual);
	}
	
	@Test
	void testCalculateArrivalTime() {
		StopTime stopTime = new StopTime(null, trip, 9130, 5530, 0);
		LocalDateTime actual = stopTime.calculateArrivalTime(LocalDate.of(2026, 11, 25)); // Wednesday
		assertEquals(LocalDateTime.of(2026, 11, 25, 2, 32, 10), actual);
	}
	
	@Test
	void testCalculateDepartureTimeOverflow() {
		StopTime stopTime = new StopTime(null, trip, 95530, 91930, 0);
		LocalDateTime actual = stopTime.calculateDepartureTime(LocalDate.of(2026, 11, 25)); // Wednesday
		assertEquals(LocalDateTime.of(2026, 11, 25, 1, 32, 10), actual);
	}
	
	@Test
	void testCalculateArrivalTimeOverflow() {
		StopTime stopTime = new StopTime(null, trip, 95530, 91930, 0);
		LocalDateTime actual = stopTime.calculateArrivalTime(LocalDate.of(2026, 11, 25)); // Wednesday
		assertEquals(LocalDateTime.of(2026, 11, 25, 2, 32, 10), actual);
	}
	
	@Test
	void testCalculateDepartureTimeNonService() {
		StopTime stopTime = new StopTime(null, trip, 9130, 5530, 0);
		LocalDateTime actual = stopTime.calculateDepartureTime(LocalDate.of(2026, 11, 28)); // Saturday
		assertEquals(null, actual);
	}
	
	@Test
	void testCalculateArrivalTimeNonService() {
		StopTime stopTime = new StopTime(null, trip, 9130, 5530, 0);
		LocalDateTime actual = stopTime.calculateArrivalTime(LocalDate.of(2026, 11, 28)); // Saturday
		assertEquals(null, actual);
	}
	
	@Test
	void testCalculateDepartureTimeOverflowBeforeNonService() {
		StopTime stopTime = new StopTime(null, trip, 95530, 91930, 0);
		LocalDateTime actual = stopTime.calculateDepartureTime(LocalDate.of(2026, 11, 27)); // Friday
		assertEquals(LocalDateTime.of(2026, 11, 27, 1, 32, 10), actual);
	}
	
	@Test
	void testCalculateArrivalTimeOverflowBeforeNonService() {
		StopTime stopTime = new StopTime(null, trip, 95530, 91930, 0);
		LocalDateTime actual = stopTime.calculateArrivalTime(LocalDate.of(2026, 11, 27)); // Friday
		assertEquals(LocalDateTime.of(2026, 11, 27, 2, 32, 10), actual);
	}
	
	@Test
	void testCalculateDepartureTimeOutOfServiceTime() {
		StopTime stopTime = new StopTime(null, trip, 9130, 5530, 0);
		LocalDateTime actual = stopTime.calculateDepartureTime(LocalDate.of(2027, 11, 27)); // Friday
		assertEquals(null, actual);
	}
	
	@Test
	void testCalculateArrivalTimeOutOfServiceTime() {
		StopTime stopTime = new StopTime(null, trip, 9130, 5530, 0);
		LocalDateTime actual = stopTime.calculateArrivalTime(LocalDate.of(2027, 11, 27)); // Friday
		assertEquals(null, actual);
	}
}
