package com.prod.travelu.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.prod.travelu.entity.Booking;
import com.prod.travelu.entity.Destination;
import com.prod.travelu.entity.User;
import com.prod.travelu.repo.BookingRepository;

@Service
public class BookingService {
	private final BookingRepository bookingRepository;
	public  BookingService(BookingRepository bookingRepository)
	{
		this.bookingRepository=bookingRepository;
		
	}
	public Booking createBooking(User user, Destination destination, LocalDate checkInDate, LocalDate checkOutDate,String bookingType,String status,Double totalPrice,String hotelId, String hotelName)
	{

	    // Build the User object with the hashed password, not the raw one
	    Booking newBook = new Booking( destination, user, checkInDate, checkOutDate, bookingType, "PENDING", totalPrice,hotelId, hotelName);

	    return bookingRepository.save(newBook);
	}
	 public List<Booking> getUserBookings(User user) {
	        return bookingRepository.findByUser(user);
	    }
	 public Booking getBookingById(Long id) {
	        return bookingRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
	    }

	    // CANCEL A BOOKING
	    public Booking cancelBooking(Long id) {
	        Booking booking = getBookingById(id);

	        // Check if already cancelled
	        if (booking.getStatus().equals("CANCELLED")) {
	            throw new RuntimeException("Booking is already cancelled");
	        }
	        booking.setStatus("CANCELLED");
	        return bookingRepository.save(booking);
	
}
}
