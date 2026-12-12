package com.example.studentmanagement.controller;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/students")
public class StudentController {
 private final StudentService service;
 public StudentController(StudentService service){this.service=service;}
 @PostMapping public ResponseEntity<?> add(@Valid @RequestBody Student s){
  try{return ResponseEntity.status(HttpStatus.CREATED).body(service.add(s));}
  catch(IllegalArgumentException e){return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error",e.getMessage()));}
 }
 @GetMapping public ResponseEntity<List<Student>> all(){return ResponseEntity.ok(service.findAll());}
 @GetMapping("/{id}") public ResponseEntity<?> one(@PathVariable Long id){
  return service.findById(id).<ResponseEntity<?>>map(ResponseEntity::ok)
   .orElseGet(()->ResponseEntity.status(404).body(Map.of("error","Student not found: "+id)));
 }
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@Valid @RequestBody Student s){
  return service.update(id,s).<ResponseEntity<?>>map(ResponseEntity::ok)
   .orElseGet(()->ResponseEntity.status(404).body(Map.of("error","Student not found: "+id)));
 }
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){
  if(service.delete(id)) return ResponseEntity.noContent().build();
  return ResponseEntity.status(404).body(Map.of("error","Student not found: "+id));
 }
}
