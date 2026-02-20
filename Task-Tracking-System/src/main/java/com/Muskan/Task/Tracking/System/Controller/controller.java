package com.Muskan.Task.Tracking.System.Controller;


import com.Muskan.Task.Tracking.System.Entity.Task;
import com.Muskan.Task.Tracking.System.Service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class controller {


    @Autowired
    private Service service;


    @GetMapping("/get")
    public ResponseEntity<List<Task>> getAllTask(){
        List<Task> tasks = service.getAllTask();
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Task> addTask(@RequestBody Task task){
       Task savedTask = service.addTask(task);
       return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable int id){
        service.deleteTask(id);
        return new ResponseEntity<>("Task Deleted Successfully",HttpStatus.OK);
    }

//    public ResponseEntity<Task> updateTask(@PathVariable int id, @RequestBody Task task){
//        Task update = service.updateTask(id,task);
//        return new ResponseEntity<>(update,HttpStatus.OK);
//    }


}
