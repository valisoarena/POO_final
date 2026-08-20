1. Base de données (PostgreSQL)

    Création des tables cash_flow et "user", avec la gestion du type personnalisé expense_frequency.

2. Backend (Spring Boot & JdbcTemplate)

    Modèle & Repository : Requêtes SQL natives pour lire les flux, calculer le solde et enregistrer les dépenses avec l'ID utilisateur.

    Controller : Création des endpoints REST (GET pour lire/filtrer et POST /expenses pour ajouter).

3. Sécurité & Versionning

    Masquage du mot de passe : Utilisation de la variable ${DB_PASSWORD} dans application.properties.

    GitHub : Configuration de .gitignore, ajout d'un README.md complet et push du code sur le dépôt distant.
