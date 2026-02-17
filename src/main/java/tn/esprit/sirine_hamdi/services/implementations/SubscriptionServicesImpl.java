package tn.esprit.sirine_hamdi.services.implementations;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import tn.esprit.sirine_hamdi.entities.Subscription;
import tn.esprit.sirine_hamdi.repositories.SubscriptionRepository;
import tn.esprit.sirine_hamdi.services.Interfaces.ISubscriptionServices;


@AllArgsConstructor
@Service
public class SubscriptionServicesImpl implements ISubscriptionServices {

    private final SubscriptionRepository subscriptionRepository;

    @Override
    public List<Subscription> retrieveAllSubscriptions() {
        return subscriptionRepository.findAll();
    }

    @Override
    public Subscription addSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }

    @Override
    public Subscription updateSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }

    @Override
    public Subscription retrieveSubscription(Long idSubscription) {
        return subscriptionRepository.findById(idSubscription).orElse(null);
    }

    @Override
    public void deleteSubscription(Long idSubscription) {
        subscriptionRepository.deleteById(idSubscription);
    }
}
