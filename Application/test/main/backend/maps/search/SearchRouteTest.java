package main.backend.maps.search;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.backend.maps.model.Service;
import main.backend.maps.model.Stop;
import main.backend.maps.model.StopTime;
import main.backend.maps.model.TrainRoute;
import main.backend.maps.model.Trip;

public class SearchRouteTest {
	SearchRoute searchRoute;
	
	@BeforeEach
	void createSearchRoute() {
		List<StopTime> stop1StopTimes = new ArrayList<>();
		Stop stop1 = new Stop("first", null, stop1StopTimes);
		
		List<StopTime> stop2StopTimes = new ArrayList<>();
		Stop stop2 = new Stop("second", null, stop2StopTimes);
		
		List<Stop> stops = List.of(stop1, stop2);
		
		Service service = new Service(true, true, true, true, true, true, true, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31));
		List<Trip> trips = new ArrayList<>();
		TrainRoute trainRoute = new TrainRoute("", 0, null, trips);
		
		List<StopTime> stopTimes = new ArrayList<>();
		Trip trip = new Trip("", service, trainRoute, stopTimes);
		trips.add(trip);
		
		StopTime stopTime1 = new StopTime(stop1, trip, 1800, 0, 0);
		stopTimes.add(stopTime1);
		
		StopTime stopTime2 = new StopTime(stop2, trip, 3600, 1860, 0);
		stopTimes.add(stopTime2);
		
		SearchTrip searchTrip = new SearchTrip(trip, 0, 1);
		
		searchRoute = new SearchRoute(LocalDate.of(2026, 11, 25), stops, List.of(searchTrip));
	}
	
	@Test
	void testPriceCalculation() {
		assertEquals(200, searchRoute.calculatePrice());
	}
	
	@Test
	void testGetFirstStop() {
		assertEquals("first", searchRoute.getFirstStop().getName());
	}
	
	@Test
	void testGetLastStop() {
		assertEquals("second", searchRoute.getLastStop().getName());
	}
	
	@Test
	void testGetFirstTime() {
		assertEquals(LocalDateTime.of(2026, 11, 25, 0, 0, 0), searchRoute.getFirstTime());
	}
	
	@Test
	void testGetLastTime() {
		assertEquals(LocalDateTime.of(2026, 11, 25, 1, 0, 0), searchRoute.getLastTime());
	}
}
