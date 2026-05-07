package com.Sandeep.StudentsManagementSystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Sandeep.StudentsManagementSystem.entity.Student;
import com.Sandeep.StudentsManagementSystem.repository.StudentRepository;
import com.Sandeep.StudentsManagementSystem.service.StudentService;

@Service
public class ServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository; // Instance variable - lowercase 's'

	@Override
	public List<Student> getAllStudents() {
		return studentRepository.findAll(); // ✅ Correct - using instance variable
	}

	@Override
	public Student saveStudent(Student student) {
		return studentRepository.save(student); // ✅ FIXED - now using instance variable
	}

	@Override
	public Student getById(int id) {
		// TODO Auto-generated method stub
		return studentRepository.findById(id).get();
	}

	@Override
	public void deleteById(int id) {
		// TODO Auto-generated method stub
		studentRepository.deleteById(id);
	}

}