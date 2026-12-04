package com.hr.service;

import com.hr.entity.CreatePost;
import com.hr.entity.Employee;
import com.hr.repository.CreatePostRepo;
import com.hr.repository.EmployeeRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class HrServiceTest {
    @Mock
    private EmployeeRepo employeeRepo;

    @Mock
    private CreatePostRepo createPostRepo;

    @InjectMocks
    private HrServiceImpl hrServiceImpl;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }
    @Test
    void testAddEmployee(){
        Employee employee = new Employee();

        employee.setId(1);
        employee.setEmpName("Krushna Dongare");
        employee.setEmail("krushnadngr@gmail.com");

        when(employeeRepo.save(employee)).thenReturn(employee);

        Employee saveEmployee = hrServiceImpl.addEmployee(employee);

        verify(employeeRepo).save(employee);

        assertEquals(employee,saveEmployee);
    }
    @Test
    void testGetAllEmployee(){
        List<Employee> employeeList = new ArrayList<>();

        Employee employee = new Employee();
        employee.setId(1);
        employee.setEmpName("Krushna Dongare");
        employee.setEmail("krushnadngr@gmail.com");

        Employee employee2 = new Employee();
        employee2.setId(2);
        employee2.setEmpName("Ramesh Pawar");
        employee2.setEmail("rama555@gmail.com");

        employeeList.add(employee);
        employeeList.add(employee2);

        when(employeeRepo.findAll()).thenReturn(employeeList);
        List<Employee> result = hrServiceImpl.getAllEmployee();
      assertEquals(employeeList,result);
    }
    @Test
    void testAddPost(){
        CreatePost createPost = new CreatePost();

        createPost.setId(1);
        createPost.setAddedDate("11-26-2020");
        createPost.setComment("My Cooment");
        createPost.setTitle("My Title");

        when(createPostRepo.save(createPost)).thenReturn(createPost);

        CreatePost saveCreatePost = hrServiceImpl.addPost(createPost);

        verify(createPostRepo).save(createPost);

        assertEquals(createPost,saveCreatePost);
    }
}
