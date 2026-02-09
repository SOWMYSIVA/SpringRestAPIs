package com.Stest.SpringApp;

import com.Stest.SpringApp.Students.ClassStudent;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentsController {

    private final String API_Url="https://698591e86964f10bf2539ac8.mockapi.io/samplemock/api/Students";

    @GetMapping("")
    public List<ClassStudent> getStudentDetails(){
        RestTemplate restTemp=new RestTemplate();
        ClassStudent[] students=restTemp.getForObject(API_Url,ClassStudent[].class);
        return Arrays.asList(students);
    }

    @PostMapping("/addStudent")
    public ClassStudent addStudent(@RequestBody ClassStudent students){
        RestTemplate rest=new RestTemplate();
        ClassStudent student=rest.postForObject(API_Url,students,ClassStudent.class);
        return student;

    }

    @PutMapping("/updateStudent/{id}")
    public void updateStudent(@PathVariable int id,@RequestBody ClassStudent students){
        RestTemplate rest=new RestTemplate();
        rest.put(API_Url+"/"+id,students);
    }

@DeleteMapping("/deleteStudent/{id}")
    public void deleteStudent(@PathVariable int id){
        RestTemplate rest=new RestTemplate();
        rest.delete(API_Url+"/"+id);
    }

}
