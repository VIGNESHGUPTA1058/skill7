package com.klu.service;

import com.klu.model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    List<Course> courseList = new ArrayList<>();

    // Add Course
    public Course addCourse(Course course) {
        courseList.add(course);
        return course;
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return courseList;
    }

    // Get course by id
    public Course getCourseById(int id) {
        for(Course c : courseList){
            if(c.getCourseId() == id){
                return c;
            }
        }
        return null;
    }

    // Update course
    public Course updateCourse(int id, Course course) {
        for(int i=0;i<courseList.size();i++){
            if(courseList.get(i).getCourseId() == id){
                courseList.set(i, course);
                return course;
            }
        }
        return null;
    }

    // Delete course
    public boolean deleteCourse(int id){
        return courseList.removeIf(c -> c.getCourseId()==id);
    }

    // Search by title
    public List<Course> searchByTitle(String title){
        List<Course> result = new ArrayList<>();

        for(Course c : courseList){
            if(c.getTitle().equalsIgnoreCase(title)){
                result.add(c);
            }
        }
        return result;
    }
}