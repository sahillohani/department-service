package com.sahil.department_service.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
@Table(name="departments")
public class Department {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String  departmentName;
private String departmentDescription;
private String departmentCode;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getDepartmentName() {
	return departmentName;
}
public void setDepartmentName(String departmentName) {
	this.departmentName = departmentName;
}
public String getDepartmentDescription() {
	return departmentDescription;
}
public void setDepartmentDescription(String departmentDescription) {
	this.departmentDescription = departmentDescription;
}
public String getDepartmentCode() {
	return departmentCode;
}
public void setDepartmentCode(String departmentCode) {
	this.departmentCode = departmentCode;
}
public Department(int id, String departmentName, String departmentDescription, String departmentCode) {
	super();
	this.id = id;
	this.departmentName = departmentName;
	this.departmentDescription = departmentDescription;
	this.departmentCode = departmentCode;
}
public Department() {
	super();
	// TODO Auto-generated constructor stub
}

}
