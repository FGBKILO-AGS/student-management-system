package com.zby.demo.controller.front;

import com.zby.demo.dao.CourseDao;
import com.zby.demo.dao.NoticeDao;
import com.zby.demo.dao.StudentDao;
import com.zby.demo.dao.TeacherDao;
import com.zby.demo.entity.Course;
import com.zby.demo.entity.Notice;
import com.zby.demo.entity.Student;
import com.zby.demo.entity.Teacher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;

@Controller
public class TeaController {

    @Autowired
    TeacherDao teacherDao;
    @Autowired
    NoticeDao noticeDao;
    @Autowired
    CourseDao courseDao;
    @Autowired
    StudentDao studentDao;

    @RequestMapping("/front/teacher")
    public String toFrontIndex(HttpSession session, Model model) {
        String loginUser = (String) session.getAttribute("LoginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        List<Notice> notices = noticeDao.queryAllNotice();
        model.addAttribute("notices", notices);
        model.addAttribute("teacher", loginUser);
        return "front/teacher/index";
    }

    @RequestMapping("/front/teacher/courseinfo")
    public String toCourseInfo(HttpSession session, Model model) {
        String loginUser = (String) session.getAttribute("LoginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        Course course = teacherDao.queryTeachCourseByID(loginUser);
        if (course == null) {
            model.addAttribute("course", null);
            model.addAttribute("students", null);
            model.addAttribute("msg", "您当前没有授课课程");
            return "front/teacher/courseinfo";
        }
        long time = new Date().getTime();
        long beginTime = course.getBeginDate().getTime();
        long endTime = course.getEndDate().getTime() + 1000 * 60 * 60 * 24;
        if (time > endTime) {
            course.setStatus("已结束");
        } else if (time >= beginTime) {
            course.setStatus("进行中");
        } else {
            course.setStatus("未开始");
        }
        model.addAttribute("course", course);
        List<Student> students = courseDao.queryCourseStudentsByID(course.getCourseId());
        model.addAttribute("students", students);
        return "front/teacher/courseinfo";
    }

    @RequestMapping("/front/teacher/enterscore")
    public String toEnterScore(HttpSession session, Model model) {
        String loginUser = (String) session.getAttribute("LoginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        Course course = teacherDao.queryTeachCourseByID(loginUser);
        if (course == null) {
            model.addAttribute("course", null);
            model.addAttribute("students", null);
            model.addAttribute("msg", "您当前没有授课课程，无法录入成绩，请联系管理员分配课程");
            return "front/teacher/enterscore";
        }
        model.addAttribute("course", course);
        List<Student> students = courseDao.queryCourseStudentsByID(course.getCourseId());
        model.addAttribute("students", students);
        List<Double> score1s = courseDao.queryCourseStudentScore1s(course.getCourseId());
        model.addAttribute("score1s", score1s);
        List<Double> score2s = courseDao.queryCourseStudentScore2s(course.getCourseId());
        model.addAttribute("score2s", score2s);
        return "front/teacher/enterscore";
    }

    @PostMapping("/front/teacher/enterscore")
    public String updateStudentSumScore(@RequestParam("courseId") String courseId,
                                        @RequestParam("studentIds") String[] studentIds,
                                        @RequestParam("score1s") String[] score1s,
                                        @RequestParam("score2s") String[] score2s) {
        if (courseId == null || studentIds == null) {
            return "redirect:/front/teacher/enterscore";
        }
        for (int i = 0; i < studentIds.length; i++) {
            String score1 = (score1s != null && i < score1s.length) ? score1s[i] : "";
            String score2 = (score2s != null && i < score2s.length) ? score2s[i] : "";
            courseDao.updateStudentScore(courseId, studentIds[i], score1, score2);
        }
        return "redirect:/front/teacher/enterscore";
    }

    @RequestMapping("/front/teacher/info")
    public String toInfo(HttpSession session, Model model) {
        String loginUser = (String) session.getAttribute("LoginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        Teacher tea = teacherDao.queryTeacherByID(loginUser);
        if (tea == null) {
            return "redirect:/login";
        }
        Course course = teacherDao.queryTeachCourseByID(loginUser);
        model.addAttribute("tea", tea);
        model.addAttribute("course", course);
        return "front/teacher/info";
    }

    @PostMapping("/front/teacher/info")
    public String updateInfo(@RequestParam("teacherId") String teacherId,
                             @RequestParam("teacherName") String teacherName,
                             @RequestParam("sex") String sex,
                             @RequestParam("teacherTitle") String teacherTitle,
                             Model model) {
        Teacher tea = new Teacher();
        tea.setTeacherId(teacherId);
        tea.setTeacherName(teacherName);
        tea.setSex(sex);
        tea.setTeacherTitle(teacherTitle);
        teacherDao.updateTeacherInfo(tea);
        return "redirect:/front/teacher/info";
    }

    @PostMapping("/front/teacher/info/{teacherId}")
    public String updatePassword(HttpSession session, @RequestParam("current_password") String currentPassword, @RequestParam("password") String newPassword) {
        String loginUser = (String) session.getAttribute("LoginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        Teacher tea = teacherDao.queryTeacherByID(loginUser);
        if (tea == null || !tea.getPassword().equals(currentPassword)) {
            return "redirect:/front/teacher/info";
        }
        teacherDao.updateTeacherPassword(loginUser, newPassword);
        return "redirect:/logout";
    }
}
