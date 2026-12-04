package com.hr.service;


import com.hr.entity.CreatePost;
import com.hr.entity.Employee;

import java.util.List;

public interface HrService {
    public Employee addEmployee(Employee employee);
    public List<Employee> getAllEmployee();
    public CreatePost addPost(CreatePost createPost);
}
