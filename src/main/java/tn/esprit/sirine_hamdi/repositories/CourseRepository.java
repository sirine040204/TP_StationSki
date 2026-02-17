package tn.esprit.sirine_hamdi.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.sirine_hamdi.entities.Course;


public interface CourseRepository extends JpaRepository<Course, Long> {
}