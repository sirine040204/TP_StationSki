package tn.esprit.sirine_hamdi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.sirine_hamdi.entities.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}