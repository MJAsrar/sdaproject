package com.campuscraves.repository;

import com.campuscraves.model.Refund;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RefundRepository extends JpaRepository<Refund, Integer> {
    Optional<Refund> findByPaymentID(Integer paymentID);
}

