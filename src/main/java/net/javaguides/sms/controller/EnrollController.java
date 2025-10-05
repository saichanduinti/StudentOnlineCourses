package net.javaguides.sms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EnrollController {

    // Show enroll page
    @GetMapping("/enroll")
    public String showEnrollPage(Model model) {
        // You can add attributes if needed, e.g. available courses
        // model.addAttribute("courses", courseService.getAllCourses());
        return "enroll";  // matches enroll.html
    }
}
