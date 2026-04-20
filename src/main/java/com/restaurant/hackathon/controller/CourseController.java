package com.restaurant.hackathon.controller;

import com.restaurant.hackathon.model.entity.Course;
import com.restaurant.hackathon.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String listCourses(Model model) {
        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        model.addAttribute("isEmpty", courses.isEmpty());
        return "courses/list";
    }

    @GetMapping("/search")
    public String searchCourses(@RequestParam(value = "keyword", defaultValue = "") String keyword, Model model) {
        List<Course> courses = keyword.trim().isEmpty()
                ? courseService.getAllCourses()
                : courseService.searchCourses(keyword);

        model.addAttribute("courses", courses);
        model.addAttribute("isEmpty", courses.isEmpty());
        model.addAttribute("keyword", keyword);
        return "courses/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("isEdit", false);
        return "courses/form";
    }

    @PostMapping("/save")
    public String saveCourse(
            @Valid @ModelAttribute("course") Course course,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        boolean isEdit = course.getId() != null;
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", isEdit);
            return "courses/form";
        }

        courseService.saveCourse(course);
        redirectAttributes.addFlashAttribute(
                "successMessage",
                isEdit ? "Cap nhat khoa hoc thanh cong." : "Them moi khoa hoc thanh cong."
        );
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Course> course = courseService.getCourseById(id);
        if (course.isEmpty()) {
            redirectAttributes.addFlashAttribute("successMessage", "Khong tim thay khoa hoc can sua.");
            return "redirect:/courses";
        }

        model.addAttribute("course", course.get());
        model.addAttribute("isEdit", true);
        return "courses/form";
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        if (courseService.deleteCourse(id)) {
            redirectAttributes.addFlashAttribute("successMessage", "Xoa khoa hoc thanh cong.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Khong tim thay khoa hoc can xoa.");
        }
        return "redirect:/courses";
    }
}
