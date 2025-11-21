package com.sahil.department_service.service;

import com.sahil.department_service.dto.DepartmentDto;

public interface DepartmentService {
DepartmentDto saveDepartment(DepartmentDto departmentdto);
DepartmentDto getDepartmentByCode(String DepartmentCode);
DepartmentDto getDepartmentById(int Id);

}
