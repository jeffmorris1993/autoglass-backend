package com.safelite.autoglass.repos;
import com.safelite.autoglass.repos.entities.HoldEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HoldRepo extends JpaRepository<HoldEntity, String> {}
