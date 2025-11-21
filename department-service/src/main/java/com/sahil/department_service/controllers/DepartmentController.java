package com.sahil.department_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sahil.department_service.dto.DepartmentDto;
import com.sahil.department_service.service.DepartmentService;
@RestController
@RequestMapping("api/departments")
public class DepartmentController {
	@Autowired
	DepartmentService departmentService;
	
	@GetMapping
	public void getDepartments() {
		System.out.println("get department method is called");
	}
	@GetMapping("/code/{department-code}")
	public ResponseEntity<DepartmentDto> getDepartmentByCode(@PathVariable("department-code") String DepCode){
		DepartmentDto departmentDtp = departmentService.getDepartmentByCode(DepCode);
		return new ResponseEntity<DepartmentDto>(departmentDtp, HttpStatus.FOUND);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable("id") int DepId){
		DepartmentDto departmentById = departmentService.getDepartmentById(DepId);
		return new ResponseEntity<DepartmentDto>(departmentById, HttpStatus.FOUND);
	}
	
	@PostMapping()
	public ResponseEntity<DepartmentDto> saveDepartment(@RequestBody DepartmentDto departmentdto){
		DepartmentDto savedDepartment = departmentService.saveDepartment(departmentdto);
		return new ResponseEntity<>(savedDepartment, HttpStatus.CREATED);
	}
}
