package tn.esprit.sirine_hamdi.services.implementations;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import tn.esprit.sirine_hamdi.entities.Skier;
import tn.esprit.sirine_hamdi.repositories.SkierRepository;
import tn.esprit.sirine_hamdi.services.Interfaces.ISkierServices;


@AllArgsConstructor
@Service
public class SkierServicesImpl implements ISkierServices {

    private final SkierRepository skierRepository;

    @Override
    public List<Skier> retrieveAllSkiers() {
        return skierRepository.findAll();
    }

    @Override
    public Skier addSkier(Skier skier) {
        return skierRepository.save(skier);
    }

    @Override
    public Skier updateSkier(Skier skier) {
        return skierRepository.save(skier);
    }

    @Override
    public Skier retrieveSkier(Long idSkier) {
        return skierRepository.findById(idSkier).orElse(null);
    }

    @Override
    public void deleteSkier(Long idSkier) {
        skierRepository.deleteById(idSkier);
    }
}
