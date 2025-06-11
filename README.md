# 💼 Projet O-de-France – Application de Gestion

## 📌 Présentation

Ce projet a été réalisé dans le cadre de la SAÉ 1.02 du BUT Informatique. Il s’agit d’une application de gestion pour une entreprise fictive nommée **O-de-France**. L’application permet de gérer les employés, les clients, les contrats et les services proposés.

## 👥 Équipe de développement

- **Noa Peru**
- **Flavio Cappello** 
- **Léo Regniez** 
- **Théo Strobbe** 


## 📋 Tickets de développement

Chaque fonctionnalité du projet a été planifiée sous forme de **tickets**. Chaque ticket a été attribué à un membre de l’équipe et validé par un commit identifié.

| Ticket | Description                              | Membre responsable | Commit de référence                                 |
|--------|------------------------------------------|--------------------|-----------------------------------------------------|
| #1     | Initialisation du projet JavaFX          | Flavio Cappello    | [`e23a1f7`](https://gitlab.com/mon-projet/commit/e23a1f7) |
| #2     | Création des classes métier `Client`     | Léo Regniez        | [`a92bc32`](https://gitlab.com/mon-projet/commit/a92bc32) |
| #3     | Interface utilisateur : page d'accueil   | Théo Strobbe       | [`bc173de`](https://gitlab.com/mon-projet/commit/bc173de) |
| #4     | Gestion des erreurs et logs              | Flavio Cappello    | [`f5c3a01`](https://gitlab.com/mon-projet/commit/f5c3a01) |
| #5     | Connexion à la base de données           | Léo Regniez        | [`c1e9d88`](https://gitlab.com/mon-projet/commit/c1e9d88) |

> Tous les commits respectent le format `feat(#num): description` ou `fix(#num): correction`, permettant de retracer facilement les évolutions.

## ⚙️ Technologies utilisées

- **Java 21**
- **JavaFX** pour l’interface graphique
- **SceneBuilder** pour la création des vues
- **Git / GitLab** pour la gestion de versions
- **Gradle** pour la gestion des dépendances et la compilation
- **JUnit** pour les tests unitaires
- **markdown**

## Pour lancer la campagne de tests
    ./gradlew :base:test --info
    xdg-open base/build/reports/tests/test/index.html


## 🚀 Lancer le projet

1. Cloner le dépôt :
   ```bash
   git clone https://gitlab.com/mon-projet.git
   
