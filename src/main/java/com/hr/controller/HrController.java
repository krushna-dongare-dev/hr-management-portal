package com.hr.controller;

import com.hr.entity.Compose;
import com.hr.entity.CreatePost;
import com.hr.entity.Employee;
import com.hr.repository.ComposeRepo;
import com.hr.repository.CreatePostRepo;
import com.hr.repository.EmployeeRepo;
import com.hr.service.HrService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Date;
import java.util.List;


@Controller
public class HrController {

    @Autowired
    private HrService hrService;
    @Autowired
    private CreatePostRepo createPostRepo;
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private ComposeRepo composeRepo;
    @GetMapping("/login")
    //@ResponseBody
    public String login(){
        //return "<h1>Welcome to Hr Management portal</h1>";
        return "/login.html";
    }

    @GetMapping("/forgot-password")
    public String forgotPassword(){

        return "forgot-password";
    }


    @GetMapping("/home")
    public String home(@RequestParam("username") String username, @RequestParam("password") String password, Model model, HttpSession httpSession) {
        System.out.println("USername and Password" + username + " " + password);
        try {
            String empId = username.substring(3);
            System.out.println(empId);
            Employee employee = employeeRepo.findByIdAndPassword(Integer.parseInt(empId), password);

            if(employee!=null){
                model.addAttribute("error",false);
                httpSession.setAttribute("userId",Integer.parseInt(empId));
                httpSession.setAttribute("name",employee.getEmpName());
                httpSession.setAttribute("desg",employee.getDesignation());

                if(employee.getRole().equals("USER")){
                    System.out.println("Enter in user:- "+empId);
                    return "redirect:/user-dashboard";
                } else if (employee.getRole().equals("ADMIN")) {
                    List<Compose> findAll = composeRepo.findAll();
                    findAll.stream()
                            .forEach(k->{int id=k.getParentUkId();
                                String designation = employeeRepo.findById(id).get().getDesignation();
                                k.setPosition(designation);
                            });

                    model.addAttribute("statusList",findAll);
                    return "dash-board";
                }else{
                    return "redirect:/login";
                }

            }else{
                model.addAttribute("error",true);

                return "login";
            }
        } catch (NumberFormatException e) {

            System.err.println(e.getMessage());
           return "redirect:/login";
        }
    }
    @GetMapping("/dash-board")
     public String dashBoard(){

        return "dash-board";
     }
     @GetMapping("/add-employee")

     public String addEmpoyee(Model model)
     {
         model.addAttribute("employee", new Employee());
        return "add-employee";
     }

     @GetMapping("/all-employee")
     public String allEmpoyee(Model model){
        // get all record
        List<Employee> allEmployee = hrService.getAllEmployee();
        model.addAttribute("allEmployee",allEmployee);

        return "all-employee";
    }
    @GetMapping("/create-post")
    public String createPost(Model model){

        List<CreatePost> findAll = createPostRepo.findAll();
        model.addAttribute("post",findAll);
        return "create-post";
    }

    @GetMapping("/status")
    public String status(Model model){
        List<Compose> findAll = composeRepo.findAll();
        findAll.stream()
                .forEach(k->{int id=k.getParentUkId();
                    String designation = employeeRepo.findById(id).get().getDesignation();
                 k.setPosition(designation);
                });

        model.addAttribute("statusList",findAll);

        return "status";
    }

    @GetMapping("/my-profile")
    public String myProfile(HttpSession httpSession, Model model)
    {
        Object attribute = httpSession.getAttribute("userId");
        int userId = Integer.parseInt(attribute.toString());
        Employee employee = employeeRepo.findById(userId).get();
        model.addAttribute("employee", employee);
        System.out.println("Object:-"+attribute);

        return "my-profile";
    }

    @GetMapping("/setting")
    public String setting(){

        return "setting";
    }

    @PostMapping("/save-employee")
    public String saveEmployee(@Valid @ModelAttribute Employee employee, BindingResult bindingResult, Model model){

        if(bindingResult.hasErrors()){
            model.addAttribute("employee",employee);
            return "add-employee";
        }

        employee.setPassword(employee.getDateOfBirth());
         hrService.addEmployee(employee);
        return "redirect:/dash-board";
    }

    @PostMapping("/save-post")
    public String savePost(@ModelAttribute CreatePost createPost)
    {
        createPost.setAddedDate(new Date().toString());
        CreatePost addPost = hrService.addPost(createPost);
        return "redirect:/create-post";
    }
    @PostMapping("/update-password")
    public String updatePassword(@RequestParam("password")String password, @RequestParam("newPassword1") String newPassword1, @RequestParam("newPassword2") String newPassword2, HttpSession httpSession, Model model){
        System.out.println(password+" "+newPassword1+" "+newPassword2) ;
        Object attribute = httpSession.getAttribute("userId");
        int userId = Integer.parseInt(attribute.toString());
        Employee employee = employeeRepo.findByIdAndPassword(userId,password);

        if(employee!=null && newPassword1.equals(newPassword2)){
             employee.setPassword(newPassword2);
             employeeRepo.save(employee);
             model.addAttribute("error",false);
        }else {
            model.addAttribute("error",true);
            return "setting";
        }
        return "redirect:/login";
    }
    @GetMapping("/edit-record")
    public String editRecord(@RequestParam("id") int id, Model model){
        System.out.println("ID:"+id);
        Employee employee = employeeRepo.findById(id).get();
        model.addAttribute("employee", employee);

        return "edit-record";
    }
    @PostMapping("/edit-employee")
         public String updateRecord(@ModelAttribute Employee employee){
        int id = employee.getId();
        Employee getEmp = employeeRepo.findById(id).get();
        if(getEmp!=null){
            employeeRepo.save(employee);
        }
        return "redirect:/all-employee";
         }

         @GetMapping("/deleteRecordById")
         public String deleteRecordById(@RequestParam("id") int id, RedirectAttributes redirectAttributes){
         employeeRepo.deleteById(id);
             redirectAttributes.addFlashAttribute("successMessage",
                     "Employee deleted successfully!");
           return "redirect:/all-employee";
         }
         @GetMapping("/user-dashboard")
         public String userDashboard(Model model, HttpSession httpSession){
             Object attribute = httpSession.getAttribute("userId");
             int userId = Integer.parseInt(attribute.toString());
             List<Compose> findAll = composeRepo.findByparentUkId(userId);
             findAll.stream()
                     .forEach(k->{int id=k.getParentUkId();
                         String designation = employeeRepo.findById(id).get().getDesignation();
                         k.setPosition(designation);
                     });

             model.addAttribute("statusList",findAll);
           return "user-dash-board";
         }


    @GetMapping("/user-profile")
    public String userProfile(HttpSession httpSession, Model model)
    {
        Object attribute = httpSession.getAttribute("userId");
        int userId = Integer.parseInt(attribute.toString());
        Employee employee = employeeRepo.findById(userId).get();
        model.addAttribute("employee", employee);
        System.out.println("Object:-"+attribute);

        return "user-profile";
    }

    @GetMapping("/user-setting")
    public String userSetting(){

        return "user-setting";
    }
    @GetMapping("/user-compose")
    public String compose(){

        return "user-compose";
    }
    @PostMapping("/compose")
   public String addCompose(@RequestParam("subject") String subject, @RequestParam("text") String text, HttpSession httpSession){
       try{
           Object attribute = httpSession.getAttribute("userId");
           int userId = Integer.parseInt(attribute.toString());
           Employee employee = employeeRepo.findById(userId).get();
           Compose compose= new Compose();
           compose.setEmpName(employee.getEmpName());
           compose.setSubject(subject);
           compose.setText(text);
           compose.setParentUkId(userId);
           compose.setAddedDate(new Date().toString());
           compose.setStatus("PENDING");

           Compose save = composeRepo.save(compose);
       } catch (NumberFormatException e) {
         e.printStackTrace();
       }
        return "redirect:/user-compose";
   }
   @GetMapping("/approveById")
   public  String approve(@RequestParam("id") int id, @RequestParam("type") String type){

        Compose compose = composeRepo.findById(id).get();
        compose.setStatus(type);
        composeRepo.save(compose);
        return "redirect:/status";
   }
}
