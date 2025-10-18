package com.safelite.autoglass.repos;
import com.safelite.autoglass.repos.entities.OfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OfferRepo extends JpaRepository<OfferEntity, String> {}
