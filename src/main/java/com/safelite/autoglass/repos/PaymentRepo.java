package com.safelite.autoglass.repos;
import com.safelite.autoglass.repos.entities.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepo extends JpaRepository<PaymentEntity, String> {}
