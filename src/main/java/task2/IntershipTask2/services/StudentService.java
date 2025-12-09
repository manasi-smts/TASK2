package task2.IntershipTask2.services;

import org.springframework.stereotype.Service;
import task2.IntershipTask2.dto.StudentDTO;
import task2.IntershipTask2.entity.Student;
import task2.IntershipTask2.mapper.StudentMapper;
import task2.IntershipTask2.repo.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;
    private final StudentMapper mapper;

    public StudentService(StudentRepository repo, StudentMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public StudentDTO save(StudentDTO dto) {
        Student s = mapper.toEntity(dto);
        return mapper.toDto(repo.save(s));
    }

    public List<StudentDTO> getAll() {
        return repo.findAll().stream().map(mapper::toDto).toList();
    }

    public StudentDTO getById(Long id) {
        return mapper.toDto(repo.findById(id).orElseThrow());
    }

    public StudentDTO update(Long id, StudentDTO dto) {
        Student old = repo.findById(id).orElseThrow();
        old.setName(dto.getName());
        old.setEmail(dto.getEmail());
        old.setDepartment(dto.getDepartment());
        old.setYear(dto.getYear());
        return mapper.toDto(repo.save(old));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<StudentDTO> filter(String department, Integer year) {
        return repo.findAll().stream()
                .filter(s -> department == null ||
                        (s.getDepartment() != null && s.getDepartment().equalsIgnoreCase(department)))
                .filter(s -> year == null ||
                        (s.getYear() != null && s.getYear().equals(year)))
                .map(mapper::toDto)
                .toList();
    }
}
