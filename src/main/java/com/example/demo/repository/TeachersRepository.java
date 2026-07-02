package com.example.demo.repository;

import com.example.demo.entity.Teachers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeachersRepository extends JpaRepository<Teachers, Integer> {
}
