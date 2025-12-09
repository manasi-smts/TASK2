package task2.IntershipTask2.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import task2.IntershipTask2.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
