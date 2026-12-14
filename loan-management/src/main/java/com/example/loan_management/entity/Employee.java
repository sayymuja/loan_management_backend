package com.example.loan_management.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "employee")
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "emp_salary")
    private Double salary;

    @Column(name = "emp_name")
    private String name;

    @OneToOne
    @JoinColumn(name = "woman_id", nullable = false)
    private Women women;


    private void setSalary() {
       this.salary = salary;
    }

    private  double getSalary(double salary) {
        return salary;
    }
}
