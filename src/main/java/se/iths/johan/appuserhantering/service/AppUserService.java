package se.iths.johan.appuserhantering.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import se.iths.johan.appuserhantering.entity.AppUser;
import se.iths.johan.appuserhantering.repository.AppUserJpaRepository;
import se.iths.johan.appuserhantering.repository.AppUserRepository;

import java.util.List;

@ApplicationScoped
public class AppUserService {

    @Inject
    private AppUserRepository appUserRepository;


    @Transactional
    public void saveUser(AppUser user) {
        appUserRepository.save(user);
    }

    @Transactional
    public List<AppUser> getAllUsers() {
        return appUserRepository.findAll();

    }


    @Transactional
    public AppUser login (String username, String password) {
        return appUserRepository.findByUsernameAndPassword(username,password);
    }
}
