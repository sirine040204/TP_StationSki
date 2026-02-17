package tn.esprit.sirine_hamdi.services.Interfaces;

import tn.esprit.sirine_hamdi.entities.Instructor;
import java.util.List;


public interface IInstructorServices {

    List<Instructor> retrieveAllInstructors();

    Instructor addInstructor(Instructor instructor);

    Instructor updateInstructor(Instructor instructor);

    Instructor retrieveInstructor(Long idInstructor);

    void deleteInstructor(Long idInstructor);
}
