package com.hr.service;

import com.hr.entity.CreatePost;
import com.hr.entity.Employee;
import com.hr.repository.CreatePostRepo;
import com.hr.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service
public class HrServiceImpl implements HrService{
    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private CreatePostRepo createPostRepo;

    @Override
    public Employee addEmployee(Employee employee){
      return   employeeRepo.save(employee);
    }

    @Override
    public List<Employee> getAllEmployee(){
       return employeeRepo.findAll();
    }

    @Override
    public CreatePost addPost(CreatePost createPost){
        CreatePost save = createPostRepo.save(createPost);
        return save;
    }
}
