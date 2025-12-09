package task2.IntershipTask2.controller;

import org.springframework.web.bind.annotation.*;
import task2.IntershipTask2.dto.StudentDTO;
import task2.IntershipTask2.services.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public StudentDTO create(@RequestBody StudentDTO dto) {
        return service.save(dto);
    }

    @GetMapping
    public List<StudentDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StudentDTO getOne(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public StudentDTO update(@PathVariable Long id, @RequestBody StudentDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted: " + id;
    }

    @GetMapping("/filter")
    public List<StudentDTO> filter(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Integer year) {
        return service.filter(department, year);
    }
}
