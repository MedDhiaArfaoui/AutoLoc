package tn.autoloc.services.impl;

import org.springframework.stereotype.Service;
import tn.autoloc.entities.Employe;
import tn.autoloc.repositories.EmployeRepository;
import tn.autoloc.services.EmployeService;

import java.util.List;
import java.util.Optional;
import tn.autoloc.entities.Agence;
import tn.autoloc.repositories.AgenceRepository;

@Service
public class EmployeServiceImpl implements EmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    public EmployeServiceImpl(
            EmployeRepository employeRepository,
            AgenceRepository agenceRepository) {

        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
    }

    @Override
    public Employe ajouter(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public List<Employe> lister() {
        return employeRepository.findAll();
    }

    @Override
    public Optional<Employe> chercherParId(Long id) {
        return employeRepository.findById(id);
    }

    @Override
    public Employe modifier(Long id, Employe employe) {
        if (!employeRepository.existsById(id)) {
            throw new RuntimeException("Employé introuvable : " + id);
        }

        employe.setIdEmploye(id);
        return employeRepository.save(employe);
    }

    @Override
    public void supprimer(Long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public Employe desaffecterEmploye(Long idEmploye) {

        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() ->
                        new RuntimeException("Employé introuvable : " + idEmploye));

        employe.setAgence(null);

        return employeRepository.save(employe);
    }

    @Override
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {

        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() ->
                        new RuntimeException("Employé introuvable : " + idEmploye));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() ->
                        new RuntimeException("Agence introuvable : " + idAgence));

        employe.setAgence(agence);

        return employeRepository.save(employe);
    }

}

