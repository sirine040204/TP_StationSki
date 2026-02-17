package tn.esprit.sirine_hamdi.services.implementations;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import tn.esprit.sirine_hamdi.entities.Instructor;
import tn.esprit.sirine_hamdi.repositories.InstructorRepository;
import tn.esprit.sirine_hamdi.services.Interfaces.IInstructorServices;


@AllArgsConstructor
@Service
public class InstructorServicesImpl implements IInstructorServices {

    private final InstructorRepository instructorRepository;

    @Override
    public List<Instructor> retrieveAllInstructors() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor addInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor updateInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor retrieveInstructor(Long idInstructor) {
        return instructorRepository.findById(idInstructor).orElse(null);
    }

    @Override
    public void deleteInstructor(Long idInstructor) {
        instructorRepository.deleteById(idInstructor);
    }
}
