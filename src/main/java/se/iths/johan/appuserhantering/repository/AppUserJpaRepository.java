package se.iths.johan.appuserhantering.repository;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import se.iths.johan.appuserhantering.entity.AppUser;

import java.util.List;

@ApplicationScoped
public class AppUserJpaRepository implements AppUserRepository {

    @PersistenceContext(unitName = "neon_database")
    private EntityManager entityManager;


    @Override
    public AppUser save(AppUser appUser) {
       entityManager.persist(appUser);
       return appUser;
    }

    @Override
    public List<AppUser> findAll() {
        return entityManager.createQuery("select u from AppUser u", AppUser.class).getResultList();
    }

    @Override
    public AppUser findByUsernameAndPassword(String username, String password) {
        try{
            return entityManager.createQuery("SELECT u from  AppUser u where u.username = :username and u.password = :password",
                AppUser.class)
                .setParameter("username", username)
                .setParameter("password", password)
                .getSingleResult();

        }catch(Exception e){
            return null;
        }

    }


}
