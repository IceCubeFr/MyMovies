# MyMovies

## Project progression
### Vendredi 15 mai
Matin : Analyse de l'API, premières idées d'approche pour répondre au besoin et initialisation du projet
Après-midi : Création de la structure du projet et des premiers endpoints appelant l'API (genres, personnes et mots clés)

### Lundi 18 mai
Matin : Création des endpoints de recherche de film par id et par critères, création de la base de données pour la gestion des utilisateurs, gestion de la connexion par BASIC AUTH HTTP, ajout de certaines exceptions où l'accès ne nécessite pas de connexion
Après-midi : Finalisation du travail matinal, configuration du CORS pour préparer le front, ajout d'une 30aine de tests sur le code existant pour un coverage de 72.4% 

### Mardi 19 mai
Matin : Dockerisation du back pour préparer au déploiement, ajout de tests et correction de bugs
Après-midi : Début du travail sur le front, création de la page d'accueil

### Mercredi 19 mai
Matin : 
* Back : Stockage des préférences dans une table (lié hiérarchiquement à la table Account)
* Front : Implémentation du login et du stockage du compte actuel
Après-midi : Implémentation des pages d'inscription et de modification de profil et correction de bugs

### Jeudi 19 mai
Matin : .  
Après-midi :
* Back : création de tests et de l'endpoint pour récupérer les meilleurs films par année, implémentation de Swagger pour la documentation
* Front : Implémentation des meilleurs films à l'année et amélioration du style global

### Vendredi 20 mai
Matin : 


## Project details
### Choix des technos

Back : SpringBoot  
Front : VueJS avec Tailwind et DaisyUI pour la gestion du thème et du style  

### Sécurité

La sécurité BASIC AUTH HTTP est suffisante pour les données stockées. En production, le protocole HTTPS fournit la sécurité nécessaire et aucune permission administrateur n'est accessible.  

### Direction Artistique

La couleur dominante est un rouge très foncé pour retrouver le style des théatres et cinémas typiques. Le fond est sombre sans être totalement noir, amenant de la douceur dans le visuel. Finalement, le style des éléments HTML est basé sur DaisyUI et Tailwind, permettant une gestion sans CSS et une cohérence du style dans l'ensemble du site.  

### Endpoints


http://localhost:8080/swagger-ui/index.html
