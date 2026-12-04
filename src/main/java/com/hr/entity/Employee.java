package com.hr.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name="Employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Employee_Name",length = 100)
    @NotNull
    @Size(min = 3, max=100, message = "Employee name must be between 3 to 100 character")
    private String empName;

    @Column
    @Email(message = "Please provide the valid email id")
    @NotNull
    @NotBlank
    private String email;

    @Column
    @Pattern(regexp = "^(M|F)$", message = "Gender is required")
    @NotBlank(message = "Gender is required")
    private String gender;

    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Date of birth is required in this format")
    @Column
    @NotNull(message = "Date of Birth is required")
    private String dateOfBirth;

    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Join date is required in this format")
    @Column
    @NotNull(message = "Join date is required")
    private String joinDate;

    @Column
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must start with 6 to 9 and  length should be 10")
    private String mobileNumber;

    @Column
    @Pattern(regexp = "^\\d{12}$", message = "Aadhar no must be 12 digit ")
    private String aadharNumber;

    @Pattern(regexp = "^\\d{9,18}$", message = "Account no must be 9 to 18 digit")
    @Column
    private String accountNumber;

    @Column
    @NotNull(message = "Department should name is required")
    @Size(min=2, max=100, message = "Department name must be between 2 to 100")
    @NotBlank(message = "Department should not be blank")
    private String department;

    @Column
    @Size(min=2, max=100, message = "Previous company name must be between 2 to 100")
    private String previousCompany;

    @Column
    @Pattern(regexp = "^\\d{22}$", message = "PF number must be exactly 22 digits")
    private String pfNumber;

    @Column
    private String designation;

    @Column
    private Double salary ;

    @Column
    @Size(min=10, max=1000, message = "Current address must be between 10 to 1000")
    private String currentAddress;

    @Column
    @Size(min=10, max=1000, message = "Permanent address must be between 10 to 1000")
    private String permanentAddress;

    @Column
    private boolean active=true;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createDate;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedDate;

    private String password;

    @NotNull(message = "Role is required")
    @Size(min=3, max=20,message = "Role must be between 3 to 20")
    private String role;

    public Employee() {
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(String joinDate) {
        this.joinDate = joinDate;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPreviousCompany() {
        return previousCompany;
    }

    public void setPreviousCompany(String previousCompany) {
        this.previousCompany = previousCompany;
    }

    public String getPfNumber() {
        return pfNumber;
    }

    public void setPfNumber(String pfNumber) {
        this.pfNumber = pfNumber;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getCurrentAddress() {
        return currentAddress;
    }

    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public String getPermanentAddress() {
        return permanentAddress;
    }

    public void setPermanentAddress(String permanentAddress) {
        this.permanentAddress = permanentAddress;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", empName='" + empName + '\'' +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", joinDate='" + joinDate + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", aadharNumber='" + aadharNumber + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", department='" + department + '\'' +
                ", previousCompany='" + previousCompany + '\'' +
                ", pfNumber='" + pfNumber + '\'' +
                ", designation='" + designation + '\'' +
                ", salary=" + salary +
                ", currentAddress='" + currentAddress + '\'' +
                ", permanentAddress='" + permanentAddress + '\'' +
                ", active=" + active +
                '}';
    }
}
