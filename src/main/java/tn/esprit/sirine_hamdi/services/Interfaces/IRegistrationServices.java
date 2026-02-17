package tn.esprit.sirine_hamdi.services.Interfaces;

import java.util.List;
import tn.esprit.sirine_hamdi.entities.Registration;

public interface IRegistrationServices {

    List<Registration> retrieveAllRegistrations();

    Registration addRegistration(Registration registration);

    Registration updateRegistration(Registration registration);

    Registration retrieveRegistration(Long idRegistration);

    void deleteRegistration(Long idRegistration);
}