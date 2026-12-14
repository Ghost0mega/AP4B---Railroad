# Projet AP4B — Les Aventuriers du Rail (Adaptation UTBM)

Projet Java orienté objet (UTBM — AP4B, Automne 2026) : adaptation thématique du jeu *Les Aventuriers du Rail* autour de l'univers UTBM.

## Prérequis

- **JDK** (Java 21 ou plus)
- **Maven** (`mvn`)

Vérifier l'installation dans un terminal :

```bash
java -version
javac -version
mvn -version

```

## Compiler et lancer le projet


```bash
mvn clean package
java -jar target/aventuriers-utbm-0.1.0-SNAPSHOT.jar

```

## Organisation du dépôt

* `pom.xml` : configuration Maven et génération du `.jar` exécutable
* `src/main/java/fr/utbm/ap4b/` : code source Java
* `docs/` : notes de conception, diagrammes UML et rapport
* `target/` : contient le `.jar` exécutable (crée automatiquement par maven)

