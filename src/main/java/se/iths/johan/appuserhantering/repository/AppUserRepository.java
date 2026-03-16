package se.iths.johan.appuserhantering.repository;

import se.iths.johan.appuserhantering.entity.AppUser;

import java.util.List;

public interface AppUserRepository {

    AppUser save(AppUser appUser);

    public List<AppUser> findAll();

    public AppUser findByUsernameAndPassword(String username, String password);
}
