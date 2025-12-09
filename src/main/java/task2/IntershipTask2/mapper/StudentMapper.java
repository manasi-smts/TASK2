package task2.IntershipTask2.mapper;

import org.mapstruct.Mapper;
import task2.IntershipTask2.dto.StudentDTO;
import task2.IntershipTask2.entity.Student;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentDTO toDto(Student student);

    Student toEntity(StudentDTO dto);
}
