package com.edu.seiryo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.edu.seiryo.entity.Department;

@Mapper
@Repository
public interface DepartmentMapper {
	//获取所有部门信息
	List<Department> getDepartments();
	//通过id获得部门
	Department getDepartment(Integer id);
}
