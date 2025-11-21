package com.sahil.department_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sahil.department_service.dto.DepartmentDto;
import com.sahil.department_service.entity.Department;
import com.sahil.department_service.repository.DepartmentRepository;
@Service
public class DepartmentServiceImpl implements DepartmentService{
	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Override
	public DepartmentDto saveDepartment(DepartmentDto departmentdto) {
		Department department = new Department(departmentdto.getId(),
				departmentdto.getDepartmentName(),departmentdto.getDepartmentDescription(),departmentdto.getDepartmentCode());
		departmentRepository.save(department);
		
		DepartmentDto savedDepartmentDto = new DepartmentDto(departmentdto.getId(),
				departmentdto.getDepartmentName(),departmentdto.getDepartmentDescription(),departmentdto.getDepartmentCode());
	return savedDepartmentDto;
	}

	

	@Override
	public DepartmentDto getDepartmentByCode(String depCode) {
		
		Department dep = departmentRepository.findByDepartmentCode(depCode);

//		Department dep = departmentRepository.findByDepartmentCode(DepartmentCode));
		DepartmentDto depDto = new DepartmentDto(dep.getId(),dep.getDepartmentName(),dep.getDepartmentDescription(),dep.getDepartmentCode() );
		return depDto;
		
	}

	@Override
	public DepartmentDto getDepartmentById(int Id) {
		Department dep = departmentRepository.getById(Id);
				DepartmentDto depDto = new DepartmentDto(dep.getId(),dep.getDepartmentName(),dep.getDepartmentDescription(),dep.getDepartmentCode() );
		return depDto;
	}

}
