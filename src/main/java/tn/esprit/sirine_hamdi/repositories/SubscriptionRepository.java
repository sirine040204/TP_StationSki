package tn.esprit.sirine_hamdi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.sirine_hamdi.entities.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
}
