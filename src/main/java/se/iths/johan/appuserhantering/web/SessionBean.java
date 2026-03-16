package se.iths.johan.appuserhantering.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpSession;
import se.iths.johan.appuserhantering.entity.AppUser;

import java.io.Serializable;

@Named
@SessionScoped
public class SessionBean implements Serializable {

    private AppUser loggedInUser;

    public AppUser getLoggedInUser() {
        return loggedInUser;
    }

    public void setLoggedInUser(AppUser loggedInUser) {
        this.loggedInUser = loggedInUser;
    }

    public String logout(){


        //hämtar session som vi vill rensa vid utloggning
        HttpSession session = (HttpSession) FacesContext
                .getCurrentInstance()
                .getExternalContext()
                .getSession(false);


        //rensar session
        if (session != null) {
            session.invalidate();
        }
        //skickar tillbaka oss till login sidan
        return "login?faces-redirect=true";

    }
}
