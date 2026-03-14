
package com.deloitte.taskapi.dto;

import jakarta.validation.constraints.NotBlank;

public class TaskRequest {

@NotBlank(message="Title is required")
private String title;

@NotBlank(message="Description is required")
private String description;

@NotBlank(message="Status is required")
private String status;

public String getTitle(){return title;}
public void setTitle(String title){this.title=title;}

public String getDescription(){return description;}
public void setDescription(String description){this.description=description;}

public String getStatus(){return status;}
public void setStatus(String status){this.status=status;}
}
