package tn.esprit.sirine_hamdi.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.sirine_hamdi.entities.Instructor;


public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}