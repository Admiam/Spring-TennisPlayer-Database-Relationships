package io.datajek.database_relationships;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    RegistrationRepository repo;

    //get all registrations
    public List<Registration> allRegistrations() {
        return repo.findAll();
    }
    //get registration by ID
    public Registration getRegistration(int id){
        return repo.findById(id).get();
    }
    //add registration
    public Registration addRegistration(Registration registration) {
        registration.setId(0);
        return repo.save(registration);
    }
    //delete registration
    public void deleteRegistration(int id) {
        repo.deleteById(id);
    }
}