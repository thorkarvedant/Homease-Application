package com.exam.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Optional (add later if needed)
    // Optional<Customer> findByUserId(Long userId);
	Optional<Customer> findByUser_Id(Long userId);

	void deleteByUser_Id(Long userId);
}
