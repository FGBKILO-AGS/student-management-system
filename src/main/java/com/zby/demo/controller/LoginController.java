package com.zby.demo.controller;

import com.zby.demo.dao.ClassDao;
import com.zby.demo.dao.StudentDao;
import com.zby.demo.dao.TeacherDao;
import com.zby.demo.entity.Class;
import com.zby.demo.entity.Student;
import com.zby.demo.entity.Teacher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.List;

/**
 * @Author ChrisPhantom
 * @CreateDate 2020/12/13 18:15
 */

@Controller
public class LoginController {
    @Autowired
    StudentDao studentDao;
    @Autowired
    TeacherDao teacherDao;
    @Autowired
    ClassDao classDao;

    /*
     * @Param: []
     * @Return: java.lang.String
     * @Author: ChrisPhantom
     * @Date: 2020/12/18 18:21
     * @Description: 请求转发到系统首页（包含学生/教师和管理员两个登录入口）
     */
    @RequestMapping("/index.html")
    public String toIndex(HttpSession session) {
        if (session.getAttribute("LoginUser") != null) {
            String classify = (String) session.getAttribute("classify");
            if ("administrator".equals(classify)) {
                return "redirect:/back";
            } else if ("student".equals(classify)) {
                return "redirect:/front/student";
            } else if ("teacher".equals(classify)) {
                return "redirect:/front/teacher";
            }
        }
        return "index";
    }

    /*
     * @Param: []
     * @Return: java.lang.String
     * @Author: System
     * @Date: 2026/04/23
     * @Description: 跳转到管理员登录页面
     */
    @GetMapping("/admin/login")
    public String toAdminLogin() {
        return "admin-login";
    }

    /*
     * @Param: []
     * @Return: java.lang.String
     * @Author: System
     * @Date: 2026/04/23
     * @Description: 跳转到学生/教师登录页面
     */
    @GetMapping("/login")
    public String toLogin(HttpSession session) {
        return "login";
    }

    /*
     * @Param: [model]
     * @Return: java.lang.String
     * @Author: System
     * @Date: 2026/04/23
     * @Description: 跳转到学生注册页面
     */
    @GetMapping("/register")
    public String toRegister(Model model) {
        List<Class> classes = classDao.queryAllClass();
        model.addAttribute("classes", classes);
        return "register";
    }

    /*
     * @Param: [student, model]
     * @Return: java.lang.String
     * @Author: System
     * @Date: 2026/04/23
     * @Description: 处理学生注册请求，自动生成默认密码（zut+学号后6位）
     */
    @PostMapping("/register")
    public String registerStudent(Student student, Model model) {
        try {
            Student existingStudent = studentDao.queryStudentByUsername(student.getStudentId());
            if (existingStudent != null) {
                model.addAttribute("msg", "注册失败：该学号已存在！");
                model.addAttribute("success", false);
                List<Class> classes = classDao.queryAllClass();
                model.addAttribute("classes", classes);
                return "register";
            }

            int len = Math.min(6, student.getStudentId().length());
            String suffix = student.getStudentId().substring(student.getStudentId().length() - len);
            String password = "zut" + suffix;

            student.setPassword(password);

            if (student.getSex() == null || student.getSex().isEmpty()) {
                student.setSex("其他");
            }

            studentDao.addStudent(student);
            classDao.addStudentToClass(student.getStudentClassId());

            model.addAttribute("msg", "✅ 注册成功！您的学号：" + student.getStudentId() + "，默认密码：" + password + "，请使用学号和密码登录系统。");
            model.addAttribute("success", true);
            List<Class> classes = classDao.queryAllClass();
            model.addAttribute("classes", classes);
            return "register";

        } catch (Exception e) {
            model.addAttribute("msg", "❌ 注册失败：" + e.getMessage() + "，请联系管理员！");
            model.addAttribute("success", false);
            List<Class> classes = classDao.queryAllClass();
            model.addAttribute("classes", classes);
            return "register";
        }
    }

    @Value("${administrator.username}")
    String admin_username;
    @Value("${administrator.password}")
    String admin_password;

    /*
     * @Param: [username, password, model, session]
     * @Return: java.lang.String
     * @Author: System
     * @Date: 2026/04/23
     * @Description: 处理管理员登录请求（仅验证管理员账号密码）
     */
    @PostMapping("/admin/login")
    public String adminLogin(@RequestParam("username") String username, @RequestParam("password") String password, Model model, HttpSession session) {
        if (username.equals(admin_username) && password.equals(admin_password)) {
            session.setAttribute("LoginUser", username);
            session.setAttribute("classify", "administrator");
            return "redirect:/back/index.html";
        } else {
            model.addAttribute("msg", "管理员账号或密码错误！");
            model.addAttribute("username", username);
            model.addAttribute("password", password);
            return "admin-login";
        }
    }

    /*
     * @Param: [username, password, model, session]
     * @Return: java.lang.String
     * @Author: ChrisPhantom
     * @Date: 2020/12/18 18:22
     * @Description: 判断用户是否登录成功（仅处理学生和教师），若登录成功则重定向到对应的首页；否则请求转发回登录页面，将错误信息传回页面显示（并将账号密码回传用于回填）
     */
    @PostMapping("/login")
    public String checkLogin(@RequestParam("username") String username, @RequestParam("password") String password, Model model, HttpSession session) {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            model.addAttribute("msg", "账号和密码不能为空");
            model.addAttribute("username", username);
            model.addAttribute("password", password);
            return "login";
        }

        Student student = studentDao.queryStudentByUsername(username);
        Teacher teacher = teacherDao.queryTeacherByID(username);

        if (student == null && teacher == null) {
            model.addAttribute("msg", "账号不存在，如有问题请联系管理员");
            model.addAttribute("username", username);
            model.addAttribute("password", password);
            return "login";
        }

        String sp = "";
        String tp = "";

        if (student != null) {
            sp = student.getPassword();
        }
        if (teacher != null) {
            tp = teacher.getPassword();
        }

        if (student != null && password.equals(sp)) {
            session.setAttribute("LoginUser", username);
            session.setAttribute("classify", "student");
            session.setAttribute("name", student.getStudentName());
            return "redirect:/front/student";
        } else if (teacher != null && password.equals(tp)) {
            session.setAttribute("LoginUser", username);
            session.setAttribute("classify", "teacher");
            session.setAttribute("name", teacher.getTeacherName());
            return "redirect:/front/teacher";
        } else {
            model.addAttribute("msg", "账号或密码错误");
            model.addAttribute("username", username);
            model.addAttribute("password", password);
            return "login";
        }
    }

    /*
     * @Param: [session]
     * @Return: java.lang.String
     * @Author: ChrisPhantom
     * @Date: 2020/12/18 18:22
     * @Description: 登出功能，清除session内容吗，然后重定向到登录处理
     */
    @RequestMapping(value = "/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("LoginUser");
        session.removeAttribute("classify");
        session.removeAttribute("name");
        return "redirect:/index.html";
    }
}
