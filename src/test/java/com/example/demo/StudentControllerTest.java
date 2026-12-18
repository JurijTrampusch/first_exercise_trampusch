package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(StudentController.class)


public class StudentControllerTest {

@Autowired
    private MockMvc mockMvc;

@MockitoBean
    private StudentService studentService;


@Test
    void getAll_returnsUsers(){


}

@Test
    void getById_returns_User(){


}

}
