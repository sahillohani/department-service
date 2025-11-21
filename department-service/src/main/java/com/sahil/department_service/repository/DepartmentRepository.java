package com.sahil.department_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sahil.department_service.entity.Department;
@Repository

public interface DepartmentRepository extends JpaRepository<Department, Integer>{

	Department findByDepartmentCode(String depCode);
//
//	Department getDepartmentByCode(String departmentCode);
//
//	Department getDepartmentById(Long id);

}
