package org.example.rest;

import org.example.mbp.StudentEntity;
import org.example.mbp.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class LoginController {
    private final JwtUtils jwtUtils;
    private final StudentService studentService;
    public LoginController(final JwtUtils jwtUtils, final StudentService studentService) {
        this.jwtUtils = jwtUtils;
        this.studentService = studentService;
    }
    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        StudentEntity student = studentService.lambdaQuery().eq(StudentEntity::getName, username).one();
        if (student == null || !student.getPassword().equals(password)) {
            return Result.error(401, "用户名或密码错误");
        }else {
            String token = jwtUtils.generateToken(student.getId(),student.getRole());
            return Result.success(Map.of("token", token));
        }
    }

}
