package com.lumina.repository;

import com.lumina.entity.College;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CollegeRepository extends JpaRepository<College, Long> {
    List<College> findByNameContainingIgnoreCase(String name);
}
