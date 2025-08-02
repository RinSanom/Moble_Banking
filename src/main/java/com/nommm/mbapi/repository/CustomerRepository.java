package com.nommm.mbapi.repository;

import com.nommm.mbapi.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    // SELECT * FROM customers WHERE phone_number = phoneNumber;
    Optional<Customer> findByPhoneNumber(String phoneNumber);
    boolean existsByFullName(String fullName);

    boolean existsByEmail(String email);

    @Modifying
    @Query(value = """
        update Customer c set c.isDeleted = true 
        where c.phoneNumber = :phoneNumber
""")
    void disableByPhoneNumber(String phoneNumber);
    @Query(value = """
        SELECT EXISTS (SELECT c.id
                FROM Customer c
                        WHERE c.phoneNumber = ?1)
        """)
    boolean existsByPhoneNumber(String phoneNumber);

}
