package com.example.hw2.controller;

import com.example.hw2.db.DBManager;
import com.example.hw2.entity.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {


    @GetMapping("/")
    public String getStudentList(Model model,
                                 @RequestParam(required = false) String search) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("students", DBManager.searchStudents(search));
            model.addAttribute("searchQuery", search);
        } else {
            model.addAttribute("students", DBManager.getAllStudents());
            model.addAttribute("searchQuery", "");
        }
        return "main";
    }


    @GetMapping("/add-student")
    public String showAddStudentForm(Model model) {
        model.addAttribute("student", new Student(null, "", "", null, null));
        return "add-student-page";
    }

    @PostMapping("/add-student")
    public String addStudent(@ModelAttribute Student student) {
        DBManager.addStudent(student);
        return "redirect:/";
    }


    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        DBManager.deleteStudent(id);
        return "redirect:/";
    }


    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = DBManager.getStudentById(id);
        if (student != null) {
            model.addAttribute("student", student);
            return "edit-student";
        }
        return "redirect:/";
    }

    @PostMapping("/update")
    public String updateStudent(@ModelAttribute Student student) {
        DBManager.updateStudent(student);
        return "redirect:/";
    }
}