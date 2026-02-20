package com.Muskan.Task.Tracking.System.Service;


import com.Muskan.Task.Tracking.System.Entity.Task;
import com.Muskan.Task.Tracking.System.Repository.Repository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service
@Transactional
public class Service {

    @Autowired
    private Repository rr;

    public List<Task> getAllTask(){
        return rr.findAll();
    }
    public Task addTask(Task task){
      return rr.save(task);
    }
    public void deleteTask(int id){
        rr.deleteById(id);
    }


}
