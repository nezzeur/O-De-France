# 💼 Projet O-de-France – Application de Gestion

## 📌 Présentation

Ce projet a été réalisé dans le cadre de la **SAÉ 2.01 du BUT Informatique**.  
Il s’agit d’une application de gestion pour une entreprise fictive nommée **O-de-France**.  
L’application permet de gérer les employés, les clients, les contrats, les stocks et les services proposés.

---

## 👥 Équipe de développement

- **Noa Peru**
- **Flavio Cappello**
- **Léo Regniez**
- **Théo Strobbe**

---

## 📋 Tickets de développement

Chaque fonctionnalité du projet a été planifiée sous forme de **tickets**, attribués à un membre de l’équipe.  
Les tickets sont liés à des commits identifiés pour assurer le suivi des contributions.

| Ticket | Description                                      | Membre responsable        |
|--------|--------------------------------------------------|---------------------------|
| #1     | Initialisation du projet JavaFX                  | Noa Peru                  |
| #2     | Gestion des tests                                | Léo & Flavio & Noa & Théo |
| #3     | Création des classes pour la gestion des stocks  | Théo Strobbe              |
| #4     | Page d'accueil                                   | Flavio Cappello           |
| #5     | Création des classes de commande                 | Léo Regniez               |
| #6     | Création des classes client                      | Noa Peru                  |
| #7     | Gestion des erreurs et des logs                  | Noa Peru & Théo Strobbe   |

> Tous les commits respectent le format `feat(#num): description`, ce qui permet de retracer facilement les évolutions du projet.

> ℹ️ Remarque : lors du push de la version finale, l’historique Git a été réinitialisé.  
> Il ne reste que les commits de **Noa Peru** ; ceux des autres membres ont été supprimés.


---

## ⚙️ Technologies utilisées

- **Java 21**
- **JavaFX** — Interface graphique
- **SceneBuilder** — Création des vues
- **Gradle** — Compilation et dépendances
- **JUnit** — Tests unitaires
- **Git / GitLab** — Gestion de version
- **Markdown** — Documentation

---

## ✅ Lancer la campagne de tests

## Pour lancer la campagne de tests
    ./gradlew :base:test --info
    xdg-open base/build/reports/tests/test/index.html


## 🚀 Lancer le projet

1. Cloner le dépôt :
    ```bash
   git clone https://gitlab.univ-artois.fr/noa_peru/sae-ihm