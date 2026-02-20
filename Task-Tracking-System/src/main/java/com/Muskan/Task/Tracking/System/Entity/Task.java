package com.Muskan.Task.Tracking.System.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Primary;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   private String title;
   private String description;
   private String taskStatus ;
   private String taskPriority;

   @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-mm-yyyy")
   private Date dueDate;

}
