package tn.esprit.sirine_hamdi.services.Interfaces;
import tn.esprit.sirine_hamdi.entities.Course;

import java.util.List;




public interface ICourseServices {

    List<Course> retrieveAllCourses();

    Course addCourse(Course course);

    Course updateCourse(Course course);

    Course retrieveCourse(Long numCourse);

    void deleteCourse(Long numCourse);
}