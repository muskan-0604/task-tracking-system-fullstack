package com.Muskan.Task.Tracking.System.Repository;

import com.Muskan.Task.Tracking.System.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;


@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Task,Long> {
    Task deleteById(int id);
}
