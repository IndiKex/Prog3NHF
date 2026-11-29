package main.backend.maps.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.DayOfWeek;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ServiceTest {
	Service service;
	
	@BeforeEach
	void createServiceTrip() {
		service = new Service(true, true, false, true, true, false, false, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31));
	}
	
	@Test
	void testServiceWork() {
		assertTrue(service.isDayOfWeek(DayOfWeek.MONDAY));
	}
	
	@Test
	void testServiceNotWork() {
		assertFalse(service.isDayOfWeek(DayOfWeek.WEDNESDAY));
	}
}
