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

### Récupérer le projet (une seule fois)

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

### Comprendre avant de taper

| Notion | Définition | Image |
|---|---|---|
| Dépôt distant (`origin`) | La copie du projet sur GitHub | Le cahier commun de l'équipe |
| Dépôt local | La copie sur votre ordinateur | Votre photocopie du cahier |
| Branche | Une ligne de travail séparée | Votre brouillon personnel |
| `main` | La branche stable du projet | La version au propre : on n'écrit pas dessus directement |
| Commit | Une sauvegarde datée de vos changements | Une photo de votre travail |
| `pull` | Récupérer les nouveautés de GitHub | Mettre à jour votre photocopie |
| `push` | Envoyer vos commits sur GitHub | Remettre vos pages à l'équipe |
| Pull Request | Une demande de fusion vers `main` | Faire relire avant de recopier au propre |

**Règle d'or : on ne travaille jamais directement sur `main`.** Aucune fonctionnalité n'y est fusionnée sans l'accord de l'équipe.

Les branches utilisent le préfixe `feature/` suivi du nom de la fonctionnalité : `feature/login`, `feature/register`, `feature/home`, `feature/navigation`.

Toutes les commandes se tapent dans le terminal d'Android Studio, à la racine du projet.

### Étape 1 — Vérifier où l'on se trouve

```bash
git status
```

La première ligne indique la branche actuelle (`On branch main`). La suite indique les fichiers modifiés et non sauvegardés.

Pour voir toutes vos branches locales (l'étoile `*` marque la branche actuelle) :

```bash
git branch
```

### Étape 2 — Récupérer les dernières modifications

Avant de commencer à travailler, revenir sur `main` et le mettre à jour :

```bash
git switch main
git pull origin main
```

### Étape 3 — Créer sa branche et se placer dessus

```bash
git switch -c feature/login
```

`-c` signifie « créer » : la branche est créée à partir de l'endroit où vous êtes (ici `main` à jour) et vous êtes placé dessus.

Si la branche existe déjà, on s'y place sans `-c` :

```bash
git switch feature/login
```

### Étape 4 — Sauvegarder son travail

```bash
git status
git add .
git commit -m "Ajoute l'écran de connexion"
```

- `git add .` choisit les changements du dossier à mettre dans la sauvegarde.
- `git commit` enregistre la sauvegarde sur votre ordinateur. Rien n'est encore sur GitHub.

### Étape 5 — Envoyer sa branche sur GitHub

La première fois :

```bash
git push -u origin feature/login
```

Les fois suivantes :

```bash
git push
```

### Étape 6 — Demander la fusion

1. Ouvrir le dépôt sur GitHub.
2. Cliquer sur **Compare & pull request** (ou onglet **Pull requests** → **New pull request**).
3. Vérifier : `base: main` ← `compare: feature/login`.
4. Décrire ce qui a été fait, puis cliquer sur **Create pull request**.
5. Attendre l'examen et l'accord de l'équipe avant de fusionner.

Une fois la fusion faite :

```bash
git switch main
git pull origin main
```

### Reprendre son travail un autre jour

Mettre à jour `main`, puis apporter ses nouveautés dans votre branche :

```bash
git switch main
git pull origin main
git switch feature/login
git merge main --no-edit
```

### Récupérer la branche d'un coéquipier

```bash
git fetch origin
git switch feature/register
git pull
```

### Situations fréquentes

**Changer de branche avec un travail non terminé** : le mettre de côté, puis le reprendre.

```bash
git stash -u
git switch main
# ... plus tard
git switch feature/login
git stash pop
```

**J'ai modifié des fichiers sur `main`, sans faire de commit** : créer la branche maintenant, les modifications vous suivent.

```bash
git switch -c feature/login
```

**J'ai déjà fait un commit sur `main`, sans faire de push** :

```bash
git switch -c feature/login
git branch -f main origin/main
```

Le commit reste sur la nouvelle branche et `main` revient à l'état de GitHub.

**Conflit** : deux personnes ont modifié les mêmes lignes. Git marque la zone avec `<<<<<<<`, `=======` et `>>>>>>>`.

1. Ouvrir le fichier et garder le bon code (parler au coéquipier en cas de doute).
2. Supprimer les trois marques.
3. Tester l'application.
4. Terminer :

```bash
git add .
git commit --no-edit
```

Pour annuler la fusion et revenir à l'état précédent : `git merge --abort`.

### Résumé d'une journée de travail

```bash
git status                      # Où suis-je ?
git switch main                 # Revenir sur main
git pull origin main            # Récupérer les nouveautés
git switch feature/login        # Aller sur ma branche (-c pour la créer)
git merge main --no-edit        # Y apporter les nouveautés
# ... coder et tester
git add .
git commit -m "Description claire"
git push -u origin feature/login
```

## 8. Équipe

Projet réalisé dans le cadre d'un travail collaboratif par une équipe de cinq étudiants.

## 9. Licence

Projet académique. Les conditions de réutilisation et de distribution seront précisées ultérieurement.
