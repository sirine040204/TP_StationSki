package tn.esprit.sirine_hamdi.services.Interfaces;

import java.util.List;
import tn.esprit.sirine_hamdi.entities.Skier;

public interface ISkierServices {

    List<Skier> retrieveAllSkiers();

    Skier addSkier(Skier skier);

    Skier updateSkier(Skier skier);

    Skier retrieveSkier(Long idSkier);

    void deleteSkier(Long idSkier);
}
