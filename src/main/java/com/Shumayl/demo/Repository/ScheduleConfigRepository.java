package com.Shumayl.demo.Repository;

import com.Shumayl.demo.Entity.ScheduleConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScheduleConfigRepository extends JpaRepository<ScheduleConfig,Integer> {

    Optional<ScheduleConfig> findByTaskName(String taskName);
}
