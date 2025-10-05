package net.javaguides.sms.controller;

import net.javaguides.sms.Course;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class CourseController {

	
    @GetMapping("/courses")
    public String browseCourses(Model model) {
        List<Course> courses = Arrays.asList(
                new Course(1L, "Java Full Stack", "Spring Boot, React/Angular, MySQL"),
                new Course(2L, "Python with Django", "Django, REST APIs, ORM"),
                new Course(3L, "AWS Cloud Basics", "EC2, S3, Lambda, IAM")
        );

        model.addAttribute("courses", courses);
        return "courses"; // loads courses.html
    }
}
