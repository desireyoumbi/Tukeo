# Tukeo

# Tikéo — Votre tour, sans la cohue

**Tikéo** est une application mobile Android conçue pour simplifier la gestion des files d'attente liées au retrait des documents administratifs à l'Université de Douala.

Elle permet aux étudiants de réserver leur passage, de suivre leur position dans une file d'attente et de recevoir une notification lorsque leur tour arrive.

L'objectif est de réduire les longues attentes physiques, d'améliorer l'organisation du service administratif et de rendre le retrait des documents plus fluide.

## 1. Problématique

Le retrait de documents administratifs, tels que les cartes d'étudiant et les relevés de notes, peut entraîner de longues files d'attente et une perte de temps pour les étudiants.

Tikéo propose une solution numérique permettant de mieux organiser ces passages grâce à un système de réservation et de suivi des files d'attente.

## 2. Objectifs du projet

- Réduire les files d'attente physiques.
- Faciliter la réservation des passages.
- Permettre aux étudiants de suivre leur position dans la file.
- Informer les étudiants lorsque leur tour arrive.
- Faciliter le contrôle et la gestion des files par les responsables administratifs.
- Conserver un historique des passages et des retraits.

## 3. Fonctionnalités prévues

### Espace étudiant

- Création de compte et connexion.
- Consultation des sessions de retrait disponibles.
- Réservation et annulation d'un passage selon les règles définies.
- Obtention d'un ticket de passage.
- Suivi de sa position dans la file d'attente.
- Notifications lorsque le tour approche.
- Validation du retrait par QR code et signature électronique.
- Consultation de l'historique des passages.
- Gestion du profil utilisateur.

### Espace administrateur

- Création et configuration des sessions de retrait.
- Importation des listes d'étudiants.
- Organisation des étudiants en lots.
- Gestion de la file d'attente.
- Appel du prochain étudiant.
- Gestion des absences et des validations.
- Consultation des statistiques et de l'historique.

## 4. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Kotlin | Langage de programmation |
| Jetpack Compose | Création des interfaces utilisateur |
| Material 3 | Composants et design de l'interface |
| Navigation Compose | Navigation entre les écrans |
| Android Studio | Environnement de développement |
| Git / GitHub | Gestion du code source et collaboration |

## 5. Architecture du projet

Le projet adopte une organisation séparant les interfaces, la navigation et les éléments liés aux données.

```text
com.example.tikeo/
│
├── MainActivity.kt
├── TikeoApp.kt
│
├── data/
│   ├── model/
│   └── repository/
│
└── ui/
    ├── components/
    ├── navigation/
    ├── screens/
    │   ├── welcome/
    │   ├── auth/
    │   ├── student/
    │   └── admin/
    │
    ├── theme/
    └── utils/
```

- `data/` : organisation des modèles et de l'accès aux données.
- `ui/components/` : composants d'interface réutilisables.
- `ui/navigation/` : gestion des destinations et de la navigation.
- `ui/screens/` : interfaces des différents espaces de l'application.
- `ui/theme/` : couleurs, typographie et styles de l'application.
- `ui/utils/` : fonctions et utilitaires partagés.

## 6. Installation et exécution

### Prérequis

- Android Studio.
- JDK compatible avec la configuration du projet.
- Git.
- Un appareil Android ou un émulateur Android.

### Récupérer le projet

```bash
git clone URL_DU_DEPOT
```

Se déplacer dans le dossier du projet :

```bash
cd tikeo
```

Ouvrir le projet dans Android Studio, attendre la synchronisation Gradle, puis sélectionner un appareil Android.

Cliquer sur **Run ▶** pour compiler et exécuter l'application.

## 7. État actuel du développement

Le projet est actuellement dans sa phase de développement frontend.

Les travaux déjà réalisés comprennent :

- Mise en place du projet Android avec Kotlin et Jetpack Compose.
- Organisation initiale des dossiers et des fichiers.
- Configuration du thème graphique.
- Mise en place de la navigation entre les écrans Welcome, Login et Register.
- Première exécution de l'application sur un appareil Android physique.

Les fonctionnalités métier, la gestion réelle des données et le backend restent à développer.

## Organisation du travail avec Git et GitHub

Chaque fonctionnalité doit être développée sur une branche dédiée.

Convention de nommage

Toutes les branches de développement utilisent le préfixe feature/, suivi du nom de la fonctionnalité.

```Exemples :

feature/login
feature/register
feature/home
feature/navigation
```
Déroulement du travail

Créer une branche pour la fonctionnalité à développer.

Développer et tester la fonctionnalité.

Envoyer la branche sur GitHub.

Ouvrir une Pull Request vers main.

Après examen et accord de l'équipe, fusionner la Pull Request dans main.

Important : aucune fonctionnalité ne doit être fusionnée dans main sans l'accord de l'équipe.



## 8. Équipe

Projet réalisé dans le cadre d'un travail collaboratif par une équipe de cinq étudiants.

## 9. Licence

Projet académique. Les conditions de réutilisation et de distribution seront précisées ultérieurement.

