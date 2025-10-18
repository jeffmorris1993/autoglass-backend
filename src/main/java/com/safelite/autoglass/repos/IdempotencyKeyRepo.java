package com.safelite.autoglass.repos;
import com.safelite.autoglass.repos.entities.IdempotencyKeyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IdempotencyKeyRepo extends JpaRepository<IdempotencyKeyEntity, Long> {}
