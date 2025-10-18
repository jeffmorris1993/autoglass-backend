package com.safelite.autoglass.repos;
import com.safelite.autoglass.repos.entities.EventLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventLogRepo extends JpaRepository<EventLogEntity, Long> {}
