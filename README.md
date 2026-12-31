# TP2 JSP — Le nombre mystérieux

Le joueur doit deviner un entier aléatoire compris entre 1 et 100 en dix tentatives valides au maximum. Un essai incorrect avant la limite donne un indice. Un dixième essai correct donne la victoire ; un dixième essai incorrect termine la partie. Une saisie invalide ne compte pas.

## Architecture

[Schémas MVC et arborescence du projet (PDF)](docs/architecture-mvc.pdf)

- `Partie` porte le secret, le compteur et le résultat. La servlet conserve une instance par session HTTP.
- `JeuServlet` reçoit les requêtes sur `/jeu`, contrôle la saisie et choisit la vue selon le résultat.
- Sous `WEB-INF/vues`, `jeu.jsp` affiche le formulaire, `felicitations.jsp` annonce la victoire et `defaite.jsp` affiche la fin de partie à la limite.

## Exécution

Avec Java 17 ou plus récent, Maven et Tomcat 11 :

```sh
mvn clean package
```

Déposer `target/nombre-mysterieux.war` dans le dossier `webapps` de Tomcat, puis ouvrir [http://localhost:8080/nombre-mysterieux/jeu](http://localhost:8080/nombre-mysterieux/jeu). Chaque session a sa propre partie ; ouvrir une fenêtre privée permet de jouer une autre partie.
