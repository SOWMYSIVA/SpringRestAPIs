package com.Stest.SpringApp.Students;

public class ClassStudent {
    public ClassStudent(String student_name, String student_class, int student_age) {
        this.student_name = student_name;
        this.student_class = student_class;
        this.student_age = student_age;
    }

    private String student_name;

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public String getStudent_class() {
        return student_class;
    }

    public void setStudent_class(String student_class) {
        this.student_class = student_class;
    }

    public int getStudent_age() {
        return student_age;
    }

    public void setStudent_age(int student_age) {
        this.student_age = student_age;
    }

    private String student_class;
    private int student_age;
}
