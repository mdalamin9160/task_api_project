
package com.deloitte.taskapi.repository;

import com.deloitte.taskapi.model.Task;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TaskRepository {

private Map<Long,Task> database=new HashMap<>();
private Long idCounter=1L;

public List<Task> findAll(){
return new ArrayList<>(database.values());
}

public Task save(Task task){
task.setId(idCounter++);
database.put(task.getId(),task);
return task;
}

public Optional<Task> findById(Long id){
return Optional.ofNullable(database.get(id));
}

public void delete(Long id){
database.remove(id);
}
}
