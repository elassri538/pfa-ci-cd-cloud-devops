# Pipeline CI/CD réutilisable — démonstration PFA

Projet de fin d'année de L'Houcine El Assri (INSEA), réalisé dans le cadre du PFA chez OCP Group. Cette version publique contient une application Java de démonstration, ses tests, le workflow réutilisable et un environnement Docker Compose local. Elle permet d'examiner et de tester concrètement la partie CI/CD sans accès à une infrastructure AWS.

## Ce que l'on peut vérifier

- [Workflow Java/Maven réutilisable](.github/workflows/java-maven-ci.yml) : compilation, tests, recherche de secrets, construction Docker et analyse Trivy des vulnérabilités HIGH/CRITICAL.
- [Workflow appelant](.github/workflows/ci.yml) : exécution sur chaque push et pull request de ce dépôt.
- [Tasks API](app/src/) : application de référence et tests Java.
- [Docker Compose](deploy/compose.yaml) : API, PostgreSQL et Nginx ; seul Nginx expose le port local 8080.

Le pipeline a également été appliqué à Skill Exchange, une seconde application Java réalisée en équipe. [Voir la fiche de contribution](https://github.com/elassri538/elassri538/blob/main/projects/skill-exchange-devops.md).

## Exécuter les tests

Prérequis : Java 21 et Docker avec Compose.

```bash
(cd app && bash ./mvnw --batch-mode --no-transfer-progress verify)
cp .env.example .env
# Choisir un mot de passe PostgreSQL local dans .env
# Les conteneurs utilisent le JAR compilé par l'étape précédente.
docker compose --env-file .env -f deploy/compose.yaml up -d --build
curl -fsS http://127.0.0.1:8080/actuator/health
curl -fsS http://127.0.0.1:8080/api/tasks
```

Pour arrêter les conteneurs sans effacer les données : `docker compose --env-file .env -f deploy/compose.yaml down`. Ne pas publier le fichier `.env` ni exécuter `down -v` si les données locales doivent être conservées.

## Portée du cloud

Une architecture AWS avec Terraform, ECR, IAM/OIDC, EC2 et Systems Manager a été préparée dans le projet privé. La configuration liée à un compte AWS précis et les scripts de déploiement correspondants ne font pas partie de cette démonstration publique. Aucun déploiement AWS actif n'est revendiqué ici ; la restauration a été vérifiée en simulation.

Les tests et les contrôles du workflow sont une preuve consultable dans l'onglet [Actions](https://github.com/elassri538/pfa-ci-cd-cloud-devops/actions), sous réserve de l'état de l'exécution la plus récente.
