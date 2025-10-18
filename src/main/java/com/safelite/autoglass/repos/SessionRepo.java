package com.safelite.autoglass.repos;
import com.safelite.autoglass.repos.entities.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepo extends JpaRepository<SessionEntity, String> {}
