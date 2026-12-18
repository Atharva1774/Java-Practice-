package com.example.project3;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface EmployeeRepository extends JpaRepository<Employee,Long>{Optional<Employee> findByEmail(String email);boolean existsByEmail(String email);boolean existsByEmployeeCode(String code);}
