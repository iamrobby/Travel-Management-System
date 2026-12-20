package com.prod.travelu.repo;

import java.util.Optional;
import com.prod.travelu.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	  Optional<User> findByEmail(String email);
	  boolean existsByEmail(String email);
}
