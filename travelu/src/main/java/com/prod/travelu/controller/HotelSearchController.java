package com.prod.travelu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.prod.travelu.service.HotelService;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin(origins = "http://localhost:5173")
public class HotelSearchController {

    private final HotelService hotelService;

    public HotelSearchController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    // Step 1: Search destination id by city name
    // GET /api/hotels/location?city=Goa
    @GetMapping("/location")
    public ResponseEntity<String> searchLocation(@RequestParam String query) {
        String result = hotelService.searchLocation(query);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/search")
    public ResponseEntity<String> searchHotels(
            @RequestParam String destId,
            @RequestParam String destType,
            @RequestParam String checkIn,
            @RequestParam String checkOut) {
        return ResponseEntity.ok(hotelService.searchHotels(destId, destType, checkIn, checkOut));
    }

    // Step 3: GET /api/hotels/details?id=in/some-hotel&checkIn=2026-08-01&checkOut=2026-08-05&adults=2&rooms=0
    @GetMapping("/details")
    public ResponseEntity<String> getHotelDetails(
            @RequestParam String id,
            @RequestParam String checkIn,
            @RequestParam String checkOut,
            @RequestParam(defaultValue = "2") int adults,
            @RequestParam(defaultValue = "0") int rooms) {
        return ResponseEntity.ok(hotelService.getHotelDetails(id, checkIn, checkOut, adults, rooms));
    }
   

}
