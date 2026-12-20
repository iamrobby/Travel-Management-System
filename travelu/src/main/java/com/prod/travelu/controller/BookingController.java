package com.prod.travelu.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.prod.travelu.entity.*;
import com.prod.travelu.service.BookingService;
import com.prod.travelu.service.DestinationService;
import com.prod.travelu.service.UserService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;
    private final DestinationService destinationService;

   
    public BookingController(BookingService bookingService,
                              UserService userService,
                              DestinationService destinationService) {
        this.bookingService = bookingService;
        this.userService = userService;
        this.destinationService = destinationService;
    }

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Map<String, String> body, @AuthenticationPrincipal UserDetails userDetails) {
    	String email = userDetails.getUsername();
        User user = userService.getUserByEmail(email);
        LocalDate checkInDate = LocalDate.parse(body.get("checkInDate"));
        LocalDate checkOutDate = LocalDate.parse(body.get("checkOutDate"));
        String bookingType = body.get("bookingType");
        Double totalPrice = Double.parseDouble(body.get("totalPrice"));
        String hotelId = body.get("hotelId");
        String hotelName = body.get("hotelName");
        Booking booking = bookingService.createBooking(user, null,
                checkInDate, checkOutDate, bookingType, "PENDING" ,totalPrice,hotelId,hotelName);

        return ResponseEntity.ok(booking);
    }

    // GET /api/bookings/user/1  -> all bookings for user with id 1
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.ok(bookingService.getUserBookings(user));
    }

    // GET /api/bookings/5  -> get one booking by id
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    // PUT /api/bookings/5/cancel  -> cancel booking with id 5
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Booking> cancelBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }
}
