package org.example.rest;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.mbp.StudentEntity;
import org.example.mbp.StudentService;
import jakarta.validation.Valid;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.net.URLEncoder;
import com.alibaba.excel.EasyExcel;
import java.util.List;

@RestController("restStudentController")
@RequestMapping("/students")
public class StudentController {
    // TODO: 在这里实现以上清单
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping
    public Result<PageResult<StudentEntity>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name) {
        LambdaQueryWrapper<StudentEntity> queryWrapper = new LambdaQueryWrapper<>();
        if(name !=null && !name.isBlank()){
            queryWrapper.like(StudentEntity::getName,name);
        }
        Page<StudentEntity> pageResult =studentService.page(new Page<>(page,size),queryWrapper);
        PageResult<StudentEntity> result=new PageResult<>(
                pageResult.getRecords(),
                pageResult.getTotal(),
                page,
                size);
        return Result.success(result);
    }
    @GetMapping("/{id}")
    @Cacheable(value = "student",key = "#id")
    public Result<StudentEntity> getById(@PathVariable Long id) {
        StudentEntity entity=studentService.getById(id);
        if(entity == null){
            throw new BusinessException(404,"学生不存在");
        }
        return Result.success(entity);
    }
    @PostMapping
    @CacheEvict(value = "student", allEntries = true)
    public Result<Void> add(@Valid @RequestBody StudentVO vo){
        StudentEntity entity=new StudentEntity(null, vo.getName(), vo.getAge(), vo.getEmail(), vo.getPassword(),vo.getRole());
        studentService.save(entity);
        return Result.success(null);
    }
    @PutMapping("/{id}")
    @CacheEvict(value = "student", allEntries = true)
    public Result<Void> update(@PathVariable Long id,@Valid @RequestBody StudentVO vo){
        StudentEntity entity=studentService.getById(id);
        if (entity==null){
            throw new BusinessException(404,"学生不存在");
        }
        entity.setName(vo.getName());
        entity.setAge(vo.getAge());
        entity.setEmail(vo.getEmail());
        entity.setPassword(vo.getPassword());
        studentService.updateById(entity);
        return Result.success(null);
    }
    @DeleteMapping("/{id}")
    @CacheEvict(value = "student", allEntries = true)
    public Result<Void> delete(@PathVariable Long id, HttpServletRequest request){
        String role= (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)){
            return Result.error(403, "无权限删除，仅管理员可操作");
        }
        StudentEntity entity=studentService.getById(id);
        if (entity==null){
            throw new BusinessException(404,"学生不存在");
        }
        studentService.removeById(id);
        return Result.success(null);
    }
    @GetMapping("/export")
    public void export(HttpServletResponse response) throws IOException {
        List<StudentEntity> list = studentService.list();
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("学生列表", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), StudentEntity.class).sheet("学生列表").doWrite(list);
    }
}
