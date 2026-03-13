package com.lab.student.service;

import com.lab.student.dto.StudentCreateDTO;
import com.lab.student.dto.StudentPageResponseDTO;
import com.lab.student.dto.StudentResponseDTO;
import com.lab.student.dto.StudentUpdateDTO;
import com.lab.student.entity.Student;
import com.lab.student.exception.DuplicateEmailException;
import com.lab.student.exception.StudentNotFoundException;
import com.lab.student.mapper.StudentMapper;
import com.lab.student.repository.StudentRepository;
import com.lab.student.specification.StudentSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentResponseDTO createStudent(StudentCreateDTO dto) {
        if (repository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException("Email уже используется: " + dto.getEmail());
        }
        Student student = StudentMapper.toEntity(dto);
        Student saved = repository.save(student);
        return StudentMapper.toResponseDTO(saved);
    }

    public StudentResponseDTO updateStudent(Long id, StudentUpdateDTO dto) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        if (dto.getEmail() != null && !dto.getEmail().equals(student.getEmail())) {
            if (repository.existsByEmail(dto.getEmail())) {
                throw new DuplicateEmailException("Email уже используется: " + dto.getEmail());
            }
        }

        StudentMapper.updateEntity(student, dto);
        Student updated = repository.save(student);
        return StudentMapper.toResponseDTO(updated);
    }

    public StudentResponseDTO getStudentById(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return StudentMapper.toResponseDTO(student);
    }

    public List<StudentResponseDTO> getAllStudents() {
        return repository.findAll()
                .stream()
                .map(StudentMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public void deleteStudent(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        repository.delete(student);
    }

    public StudentPageResponseDTO getStudents(
            int page, int size, String sortBy, String sortDir,
            String firstName, String lastName, String email, Integer age,
            String search) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Student> spec = Specification
                .where(StudentSpecification.search(search))
                .and(StudentSpecification.hasFirstName(firstName))
                .and(StudentSpecification.hasLastName(lastName))
                .and(StudentSpecification.hasEmail(email))
                .and(StudentSpecification.hasAge(age));

        Page<Student> result = repository.findAll(spec, pageable);

        List<StudentResponseDTO> content = result.getContent()
                .stream()
                .map(StudentMapper::toResponseDTO)
                .collect(Collectors.toList());

        return new StudentPageResponseDTO(
                content,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }
}