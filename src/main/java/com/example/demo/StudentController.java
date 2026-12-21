package com.example.demo;


import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    public StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<StudentDTO>>> getAll(){
        List<EntityModel<StudentDTO>> students = studentService.findAll().stream()
                .map(student -> EntityModel.of(student,
                        linkTo(methodOn(StudentController.class).getByRef(student.studentRef())).withSelfRel()))
                .toList();

        return ResponseEntity.ok(CollectionModel.of(students,
                linkTo(methodOn(StudentController.class).getAll()).withSelfRel()));
    }

    @GetMapping("/{ref}")
    public ResponseEntity<EntityModel<StudentDTO>> getByRef(@PathVariable String ref){
        return studentService.findByRef(ref)
                .map(student -> EntityModel.of(student,
                        linkTo(methodOn(StudentController.class).getByRef(ref)).withSelfRel(),
                        linkTo(methodOn(StudentController.class).getAll()).withRel("students")))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
