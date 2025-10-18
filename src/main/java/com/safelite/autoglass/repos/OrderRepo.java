package com.safelite.autoglass.repos;
import com.safelite.autoglass.repos.entities.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OrderRepo extends JpaRepository<OrderEntity, String> {
    Optional<OrderEntity> findByHoldId(String holdId);
}
