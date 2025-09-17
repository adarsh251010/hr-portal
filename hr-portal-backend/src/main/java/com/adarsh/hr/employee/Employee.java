package com.adarsh.hr.employee;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Employee {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String email;
  private String designation;
  private LocalDate dateOfJoining;
  private Boolean active = true;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getDesignation() { return designation; }
  public void setDesignation(String designation) { this.designation = designation; }
  public LocalDate getDateOfJoining() { return dateOfJoining; }
  public void setDateOfJoining(LocalDate dateOfJoining) { this.dateOfJoining = dateOfJoining; }
  public Boolean getActive() { return active; }
  public void setActive(Boolean active) { this.active = active; }
}
