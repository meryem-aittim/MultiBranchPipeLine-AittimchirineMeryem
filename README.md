# MultiBranchPipeLine-AittimchirineMeryem

## Description
Projet Java/Maven avec un pipeline Jenkins **Multibranch**. Jenkins détecte
automatiquement les branches du dépôt (`main`, `dev`, `feature-division`) et
construit chacune avec son `Jenkinsfile`.

## Structure du projet
- `Jenkinsfile` : définition du pipeline
- `pom.xml` : configuration Maven
- `src/main/java/com/tp/Calculatrice.java` : code source
- `src/test/java/com/tp/CalculatriceTest.java` : tests JUnit
- `images/` : captures d'exécution
- `Rapport-MultiBranchPipeLine-AittimchirineMeryem.docx` : rapport

## Branches
| Branche | Contenu |
|---|---|
| `main` | Version de base (addition, soustraction) |
| `dev` | Ajout de la méthode `multiplication` |
| `feature-division` | Ajout de la méthode `division` |

## Pipeline (Jenkinsfile)
| Étape | Rôle |
|---|---|
| Info | Affiche le nom de la branche en cours |
| Build | `mvn clean compile` |
| Test | `mvn test` + publication des résultats JUnit |
| Package | `mvn package -DskipTests` + archivage du `.jar` |
| Deploy | Déploiement simulé, **uniquement sur `main`** |



## Rapport

### Objectif
Mettre en place un pipeline Multibranch avec Jenkins : une branche Git
correspond à un pipeline, créé automatiquement à partir de son Jenkinsfile.

### Outils utilisés
Jenkins (Docker), GitHub, Maven 3.9, JDK 17, JUnit 5.

### Résultats
- Le scan a détecté 3 branches et trouvé le Jenkinsfile dans chacune.
- Les 3 branches sont construites avec succès.
- `main` exécute 2 tests, `dev` en exécute 3 : chaque branche est construite
  avec son propre code.
- Un fichier `tp-pipeline-1.0.jar` est généré et archivé pour chaque branche.

### Conclusion
Le Multibranch Pipeline permet de tester automatiquement chaque branche de
développement avant sa fusion, sans créer de job manuellement pour chacune.