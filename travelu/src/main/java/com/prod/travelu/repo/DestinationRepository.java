package com.prod.travelu.repo;

import com.prod.travelu.entity.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DestinationRepository extends JpaRepository<Destination,Long>{

	boolean existsByName(String name);

	
}
