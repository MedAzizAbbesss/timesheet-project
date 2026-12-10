
package tn.esprit.spring.services;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import tn.esprit.spring.entities.User;
import tn.esprit.spring.repository.UserRepository;

@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;

    private static final Logger l =
            LogManager.getLogger(UserServiceImpl.class);

    // Injection par constructeur
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> retrieveAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User addUser(User u) {

        User utilisateur = null;

        try {
            l.info("Début de addUser()");
            utilisateur = userRepository.save(u);
            l.info("Utilisateur ajouté avec succès");

        } catch (Exception e) {
            l.error("Error in addUser(): ", e);
        }

        return utilisateur;
    }

    @Override
    public User updateUser(User u) {

        User userUpdated = null;

        try {
            l.info("Début de updateUser()");
            userUpdated = userRepository.save(u);
            l.info("Utilisateur modifié avec succès");

        } catch (Exception e) {
            l.error("Error in updateUser(): ", e);
        }

        return userUpdated;
    }

    @Override
    public void deleteUser(String id) {

        try {
            l.info("Début de deleteUser()");
            userRepository.deleteById(Long.parseLong(id));
            l.info("Utilisateur supprimé avec succès");

        } catch (Exception e) {
            l.error("Error in deleteUser(): ", e);
        }
    }

    @Override
    public User retrieveUser(String id) {

        User u = null;

        try {
            u = userRepository.findById(Long.parseLong(id)).orElse(null);

        } catch (Exception e) {
            l.error("Error in retrieveUser(): ", e);
        }

        return u;
    }
}
