package se.iths.johan.appuserhantering.web;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import se.iths.johan.appuserhantering.entity.AppUser;
import se.iths.johan.appuserhantering.service.AppUserService;

import java.io.Serializable;

@Named
@ViewScoped
public class LoginBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String username;
    private String password;



    private String errorMessage;


    @Inject
    private AppUserService appUserService;

    @Inject
    private SessionBean sessionBean;


    public String login() {
        errorMessage = "Failed to login";

        AppUser user = appUserService.login(username, password);

        if (user != null) {
            sessionBean.setLoggedInUser(user);
            return "chat?faces-redirect=true";
        }

        errorMessage = "Failed to login";

        return null;
    }




    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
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
