package com.homeenergyplanner.repository;

import com.homeenergyplanner.model.Home;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeRepository extends JpaRepository<Home, Long> {
}
