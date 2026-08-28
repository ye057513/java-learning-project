package org.example.mbp;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("mbpStudentController")
@RequestMapping("/mbp")
public class StudentController {

    private final StudentService service;

    public StudentController(@Qualifier("studentServiceImpl") StudentService service) {
        this.service = service;
    }
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return service.list();
    }
    @GetMapping("/page")
    public IPage<StudentEntity> getPage(@RequestParam(defaultValue="1") int current,
                                        @RequestParam(defaultValue="5") int size) {
        Page<StudentEntity> page = new Page<>(current, size);
        return service.page(page);
    }
    @GetMapping("/{id}")
    public StudentEntity getByIdStudent(@PathVariable Long id) {
        return service.getById(id);
    }
    @PostMapping("/add")
    public void addStudent(@RequestBody StudentEntity student) {
        service.save(student);
    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        service.removeById(id);
    }
}
