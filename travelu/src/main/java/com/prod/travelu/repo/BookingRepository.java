package com.prod.travelu.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prod.travelu.entity.Booking;
import com.prod.travelu.entity.Destination;
import com.prod.travelu.entity.User;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {
	List<Booking> findByUser(User user);
	Optional<Booking> findById(Long id);
	List<Booking> findByDestination(Destination destination);
}
