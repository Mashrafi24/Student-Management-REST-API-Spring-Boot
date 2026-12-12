package com.example.studentmanagement.service;
import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@Service
public class StudentService {
 private final Map<Long,Student> students = new ConcurrentHashMap<>();
 public Student add(Student s) {
  if(students.putIfAbsent(s.getId(),s)!=null) throw new IllegalArgumentException("Student ID already exists: "+s.getId());
  return s;
 }
 public List<Student> findAll() {
  List<Student> list=new ArrayList<>(students.values()); list.sort(Comparator.comparing(Student::getId)); return list;
 }
 public Optional<Student> findById(Long id){return Optional.ofNullable(students.get(id));}
 public Optional<Student> update(Long id,Student s){
  if(!students.containsKey(id)) return Optional.empty(); s.setId(id); students.put(id,s); return Optional.of(s);
 }
 public boolean delete(Long id){return students.remove(id)!=null;}
}
