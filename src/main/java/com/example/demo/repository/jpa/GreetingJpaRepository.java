package com.example.demo.repository.jpa;

import com.example.demo.model.entity.GreetingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GreetingJpaRepository extends JpaRepository<GreetingEntity, Long> {
}
