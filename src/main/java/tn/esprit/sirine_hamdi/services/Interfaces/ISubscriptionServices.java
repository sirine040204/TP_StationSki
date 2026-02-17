package tn.esprit.sirine_hamdi.services.Interfaces;

import java.util.List;
import tn.esprit.sirine_hamdi.entities.Subscription;

public interface ISubscriptionServices {

    List<Subscription> retrieveAllSubscriptions();

    Subscription addSubscription(Subscription subscription);

    Subscription updateSubscription(Subscription subscription);

    Subscription retrieveSubscription(Long idSubscription);

    void deleteSubscription(Long idSubscription);
}
