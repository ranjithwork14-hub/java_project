package com.example.sample_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.sample_project.model.Student;
import com.example.sample_project.service.StudService;
import org.springframework.web.bind.annotation.RequestBody;




@Controller
public class SampleController{
    @Autowired
    StudService stdserv;

    SampleController(StudService stdServ){
        this.stdserv = stdServ;
    }
    
    @GetMapping("/home")
    public String homepage(){
        return "home";
    }
    @GetMapping("/signup")
    public String signupPage(Model m){
        m.addAttribute("stud",new Student());
        return "signup";
    }
    @PostMapping("/signup")
    public String getSignup(@ModelAttribute Student stud){
        stdserv.saveData(stud);
        return "signup";
    }
    @GetMapping("/users")
    public String fetchallUsers(Model m) {
        m.addAttribute("users",stdserv.fetch());
        // m.addAttribute("msg","Hello");
        return "users";
    }
    @GetMapping("/edit/{id}")
    public String editData(@PathVariable Long id, Model m) {
        Student stud = stdserv.getUser(id);
        m.addAttribute("user",stud);
        m.addAttribute("id", stud.getId());
        return "edit";
    }
    @PostMapping("/edit/{id}")
    public String changeData(@PathVariable Long id, @ModelAttribute Student editedStud) {
        Student stud = stdserv.getUser(id);
        stud.setUsr(editedStud.getUsr());
        stud.setPwd(editedStud.getPwd());
        stud.setEml(editedStud.getEml());
        stud.setPhno(editedStud.getPhno());
        stud.setAge(editedStud.getAge());
        stdserv.saveData(stud);
        return "redirect:/users";
    }
    
    
    
}