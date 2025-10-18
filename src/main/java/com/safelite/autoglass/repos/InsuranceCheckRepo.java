package com.safelite.autoglass.repos;
import com.safelite.autoglass.repos.entities.InsuranceCheckEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceCheckRepo extends JpaRepository<InsuranceCheckEntity, String> {}
