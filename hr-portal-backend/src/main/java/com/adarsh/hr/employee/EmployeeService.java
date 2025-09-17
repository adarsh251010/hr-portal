package com.adarsh.hr.employee;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
  private final EmployeeRepository repo;
  public EmployeeService(EmployeeRepository repo){ this.repo = repo; }

  public List<Employee> findAll(){ return repo.findAll(); }
  public Optional<Employee> findById(Long id){ return repo.findById(id); }
  public Employee save(Employee e){ return repo.save(e); }
  public Employee update(Long id, Employee e){
    return repo.findById(id).map(existing -> {
      existing.setName(e.getName());
      existing.setEmail(e.getEmail());
      existing.setDesignation(e.getDesignation());
      existing.setDateOfJoining(e.getDateOfJoining());
      existing.setActive(e.getActive());
      return repo.save(existing);
    }).orElseThrow();
  }
  public void delete(Long id){ repo.deleteById(id); }
}
