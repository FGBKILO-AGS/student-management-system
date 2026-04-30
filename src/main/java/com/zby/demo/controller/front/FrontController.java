package com.zby.demo.controller.front;

import com.zby.demo.dao.CourseDao;
import com.zby.demo.dao.NoticeDao;
import com.zby.demo.dao.StudentDao;
import com.zby.demo.entity.Course;
import com.zby.demo.entity.Notice;
import com.zby.demo.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Author ChrisPhantom
 * @CreateDate 2020/12/13 18:15
 */

@Controller
public class FrontController {
    @Autowired
    StudentDao studentDao;
    @Autowired
    NoticeDao noticeDao;
    @Autowired
    CourseDao courseDao;



    @GetMapping("/front/selectcourse/{courseId}")
    public String selectCourse(@PathVariable("courseId") String courseId, HttpSession session) {
        String loginUser = (String) session.getAttribute("LoginUser");
        List<Course> selectCourses = studentDao.querySelectCourseByStudentID(loginUser);
        for (Course course : selectCourses) {
            if (course.getCourseId().equals(courseId)) {
                session.setAttribute("msg", "选课失败，您已选报此课程，请勿重复选报");
                return "redirect:/front/selectcourse";
            }
        }
        studentDao.setSelectCourse(loginUser, courseId);
        session.setAttribute("msg", "选课成功，请注意课程安排");
        return "redirect:/front/selectcourse";
    }

    @GetMapping("/front/selectcourse/delete/{courseId}")
    public String deleteSelectCourse(@PathVariable("courseId") String courseId, HttpSession session) {
        String loginUser = (String) session.getAttribute("LoginUser");
        studentDao.deleteSelectCourse(loginUser, courseId);
        session.setAttribute("msg", "退选成功，请注意查看");
        return "redirect:/front/selectcourse";
    }

    //更新课程状态
    List<Course> newList(List<Course> courses) {
        List<Course> list = new ArrayList<>();
        long time = new Date().getTime();
        for (Course course : courses) {
            if (time - course.getBeginDate().getTime() >= 0) {
                if (course.getEndDate().getTime() + 1000 * 60 * 60 * 24 > time) {
                    course.setStatus("进行中");
                    list.add(0, course);
                } else {
                    course.setStatus("已结束");
                    list.add(course);
                }
            } else {
                course.setStatus("未开始");
                list.add(course);
            }
        }
        return list;
    }

    @RequestMapping("/front/info")
    public String toInfo(HttpSession session, Model model) {
        String loginUser = (String) session.getAttribute("LoginUser");
        Student student = studentDao.queryStudentByUsername(loginUser);
        model.addAttribute("stu", student);
        return "front/info";
    }

    @PostMapping("/front/info")
    public String updateInfo(Student student) {
        studentDao.updateStudentInfo(student);
        return "redirect:/front/info";
    }

    @PostMapping("/front/info/{studentId}")
    public String updatePassword(@PathVariable("studentId") String studentId, @RequestParam("current_password") String currentPassword, @RequestParam("password") String newPassword) {
        Student student = studentDao.queryStudentByUsername(studentId);
        if (student == null || !student.getPassword().equals(currentPassword)) {
            return "redirect:/front/student/info";
        }
        studentDao.updateStudentPassword(studentId, newPassword);
        return "redirect:/logout";
    }
}
