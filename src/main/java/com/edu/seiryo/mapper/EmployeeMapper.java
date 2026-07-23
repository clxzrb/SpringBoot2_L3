package com.edu.seiryo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.edu.seiryo.entity.Employee;

@Mapper
@Repository
public interface EmployeeMapper {
	//获取所有员工信息
	List<Employee> getEmployees();
	//新增一个员工
	int addEmployee(Employee employee);
	//通过id获得员工信息
	Employee getEmployee(Integer id);
	//通过id删除员工
	int deleteEmployee(Integer id);
	//通过id修改员工姓名
	int updateEmployee(@Param("id") Integer id,@Param("lastName") String lastName);
	//更新员工
	int updateEmployeeFull(Employee employee);
}
