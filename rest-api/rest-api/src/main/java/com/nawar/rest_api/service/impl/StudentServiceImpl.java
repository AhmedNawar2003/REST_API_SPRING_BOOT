package com.nawar.rest_api.service.impl;

import com.nawar.rest_api.dto.AddStudentRequestDto;
import com.nawar.rest_api.dto.StudentDto;
import com.nawar.rest_api.entity.Student;
import com.nawar.rest_api.repository.StudentRepository;
import com.nawar.rest_api.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = repository.findAll();
        return students.stream()
                .map(student -> modelMapper.map(student,StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student Not Found With ID: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student = repository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Student Not Found With ID: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student Not Found With ID: " + id));
        modelMapper.map(addStudentRequestDto, student);
        student = repository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String , Object> updates) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student Not Found With ID: " + id));
        updates.forEach((field,value) -> {
            switch (field){
                case "name": student.setName((String) value);
                break;
                case "email": student.setEmail((String) value);
                break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });
        Student savedStudent = repository.save(student);
        return modelMapper.map(savedStudent, StudentDto.class);
    }


}
