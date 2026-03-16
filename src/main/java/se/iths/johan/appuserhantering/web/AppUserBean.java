package se.iths.johan.appuserhantering.web;


import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import se.iths.johan.appuserhantering.entity.AppUser;
import se.iths.johan.appuserhantering.service.AppUserService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class AppUserBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private String username;
    private String password;



    @Inject
    private AppUserService appUserService;


    public List<AppUser> getAppUsers() {
        return appUserService.getAllUsers();
    }

    public void saveAppUser() {
        AppUser newAppUser = new AppUser();
        newAppUser.setUsername(username);
        newAppUser.setPassword(password);
        appUserService.saveUser(newAppUser);
    }



    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
