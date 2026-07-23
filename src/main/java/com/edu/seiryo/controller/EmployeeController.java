package com.edu.seiryo.controller;

import com.edu.seiryo.entity.Department;
import com.edu.seiryo.entity.Employee;
import com.edu.seiryo.mapper.DepartmentMapper;
import com.edu.seiryo.mapper.EmployeeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class EmployeeController {
    @Autowired
    private EmployeeMapper employeeMapper;
    @Autowired
    private DepartmentMapper departmentMapper;

    //员工列表页面
    @GetMapping("/emps")
    public String empList(Model model) {
        List<Employee> empList = employeeMapper.getEmployees();
        model.addAttribute("emps", empList);
        return "list";
    }

    //跳转到新增员工页面
    @GetMapping("/emp")
    public String toAddEmp(Model model) {
        List<Department> deptList = departmentMapper.getDepartments();
        model.addAttribute("departments", deptList);
        return "add";
    }

    //执行新增员工
    @PostMapping("/emp")
    public String addEmp(Employee employee) {
        employeeMapper.addEmployee(employee);
        return "redirect:/emps";
    }

    //跳转到编辑页面，回显数据
    @GetMapping("/emp/{id}")
    public String toUpdateEmp(@PathVariable("id") Integer id, Model model) {
        Employee emp = employeeMapper.getEmployee(id);
        List<Department> deptList = departmentMapper.getDepartments();
        model.addAttribute("emp", emp);
        model.addAttribute("departments", deptList);
        return "update";
    }

    //提交修改员工
    @PostMapping("/updateEmp")
    public String updateEmp(Employee employee) {
        employeeMapper.updateEmployeeFull(employee);
        return "redirect:/emps";
    }

    //删除员工
    @GetMapping("/delEmp/{id}")
    public String deleteEmp(@PathVariable("id") Integer id) {
        employeeMapper.deleteEmployee(id);
        return "redirect:/emps";
    }
}