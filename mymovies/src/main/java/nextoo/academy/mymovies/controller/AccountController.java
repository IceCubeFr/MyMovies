package nextoo.academy.mymovies.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
public class AccountController {
    @GetMapping("/login")
    public ResponseEntity<String> loginExistingAccount() {
        return ResponseEntity.ok("Cet endpoint prendra en paramètre un login et un mot de passe et renverra un token si les identifiants sont corrects, une erreur 400 sinon");
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerNewAccount() {
        return ResponseEntity.ok("Cet endpoint prendra en body un login et un mot de passe et renverra un code 200 si l'ajout a bien été effectué ou 409 si le username est déjà prit");
    }

    @GetMapping("/manage")
    public ResponseEntity<String> getAccountInformation() {
        return ResponseEntity.ok("Cet endpoint prendra en paramètre un nom d'utilisateur et renverra les informations du compte authentifié ou une erreur 401 si l'utilisateur n'est pas connecté (via bearer auth)");
    }

    @PutMapping("/manage")
    public ResponseEntity<String> updateAccountInformation() {
        return ResponseEntity.ok("Cet endpoint prendra en body un Compte et renverra l'entité modifiée si la mise à jour a bien été effectuée, une erreur 400 si les informations fournies ne correspondent pas au compte connecté ou sont incorrectes et une erreur 401 si l'utilisateur n'est pas connecté");
    }

    @GetMapping("/profiles")
    public ResponseEntity<String> getAccountProfiles() {
        return ResponseEntity.ok("Cet endpoint ne prendra pas de paramètres et reverra la liste des profils associés au compte connecté ou une erreur 401 si la personne n'est pas connectée");
    }

    @GetMapping("/profile/{id}")
    public ResponseEntity<String> getAccountProfile(@PathVariable String id) {
        return ResponseEntity.ok("Cet endpoint prendra en variable l'id du profil et renverra les détails du profil si le profil correspond bien à la personne connectée, une erreur 400 si la personne n'est pas propriétaire du profil ou si le profil n'existe pas et une erreur 401 si l'utilisateur n'est pas authentifié");
    }

    @PostMapping("/profile")
    public ResponseEntity<String> updateAccountProfile() {
        return ResponseEntity.ok("Cet endpoint prendra en body un profil et renverra l'entité créée si l'ajout a bien été effectué, une erreur 400 si certaines informations fournies sont incorrectes et une erreur 401 si l'utlisateur n'est pas connecté");
    }

    @PutMapping("/profile/{id}")
    public ResponseEntity<String> updateAccountProfile(@PathVariable String id) {
        return ResponseEntity.ok("Cet endpoint prendra en body un profil et renverra l'entité créée si la mise à jour a bien été effectuée, une erreur 400 si certaines informations fournies sont incorrectes, si le profil n'appartient pas au compte connecté ou si le profil n'existe pas et une erreur 401 si l'utlisateur n'est pas connecté");
    }

    @DeleteMapping("/profile/{id}")
    public ResponseEntity<String> deleteAccountProfile(@PathVariable String id) {
        return ResponseEntity.ok("Cet endpoint predra en variable l'id du profil et reverra un code 200 si la suppression a été effective, un code 400 si l'utilisateur connecté n'est pas propriétaire du profil (inclus un profil inexistant) et une erreur 401 si la personne n'est pas connectée");
    }
}
