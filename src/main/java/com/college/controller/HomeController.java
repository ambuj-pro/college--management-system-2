package com.college.controller;

import com.college.model.Admin;
import com.college.service.CourseService;
import com.college.service.NoticeService;
import com.college.service.GalleryService;
import com.college.service.ResultService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.List;

@Controller
public class HomeController {
    private final CourseService courseService;
    private final NoticeService noticeService;
    private final GalleryService galleryService;
    private final ResultService resultService;

    public HomeController(CourseService courseService, NoticeService noticeService, GalleryService galleryService, ResultService resultService) {
        this.courseService = courseService; this.noticeService = noticeService; this.galleryService = galleryService; this.resultService = resultService;
    }

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("courses", courseService.listAll());
        model.addAttribute("notices", noticeService.listAll());
        model.addAttribute("gallery", galleryService.listAll());
        return "home";
    }

    @GetMapping("/about")
    public String about() { return "about"; }

    @GetMapping("/courses")
    public String courses(Model model){ model.addAttribute("courses", courseService.listAll()); return "courses"; }

    @GetMapping({"/noticeboard", "/notices"})
    public String notices(Model model){ model.addAttribute("notices", noticeService.listAll()); return "noticeboard"; }

    @GetMapping("/gallery")
    public String gallery(Model model){ model.addAttribute("items", galleryService.listAll()); return "gallery"; }

    @GetMapping("/faculty")
    public String faculty() { return "faculty"; }

    @GetMapping({"/events", "/event"})
    public String events() { return "event"; }

    @GetMapping({"/placements", "/placementcell"})
    public String placements() { return "placementcell"; }

    @GetMapping({"/results", "/result"})
    public String results(@RequestParam(required = false) Long studentId,
                          @RequestParam(required = false) String course,
                          @RequestParam(required = false) LocalDate dob,
                          Model model) {
        boolean searchSubmitted = studentId != null || StringUtils.hasText(course) || dob != null;
        boolean validSearch = studentId != null && StringUtils.hasText(course) && dob != null;
        model.addAttribute("results", validSearch ? resultService.findByStudentIdAndCourseAndDob(studentId, course.trim(), dob) : List.of());
        model.addAttribute("searchSubmitted", searchSubmitted);
        model.addAttribute("studentId", studentId);
        model.addAttribute("course", course);
        model.addAttribute("dob", dob);
        return "result";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("admin", new Admin());
        return "admin/login";
    }

    @GetMapping("/admin/login")
    public String adminLogin() {
        return "redirect:/login";
    }

    @GetMapping({"/index.html", "/home.html"})
    public String homeHtml() { return "redirect:/"; }

    @GetMapping("/about.html")
    public String aboutHtml() { return "redirect:/about"; }

    @GetMapping("/courses.html")
    public String coursesHtml() { return "redirect:/courses"; }

    @GetMapping({"/admission.html", "/admissions.html"})
    public String admissionsHtml() { return "redirect:/admissions"; }

    @GetMapping({"/result.html", "/results.html"})
    public String resultsHtml() { return "redirect:/results"; }

    @GetMapping("/faculty.html")
    public String facultyHtml() { return "redirect:/faculty"; }

    @GetMapping("/gallery.html")
    public String galleryHtml() { return "redirect:/gallery"; }

    @GetMapping({"/noticeboard.html", "/notices.html"})
    public String noticesHtml() { return "redirect:/noticeboard"; }

    @GetMapping({"/event.html", "/events.html"})
    public String eventsHtml() { return "redirect:/events"; }

    @GetMapping({"/placementcell.html", "/placements.html"})
    public String placementsHtml() { return "redirect:/placements"; }

    @GetMapping("/contact.html")
    public String contactHtml() { return "redirect:/contact"; }
}
