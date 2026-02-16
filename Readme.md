# 📋 Royal Events - Plateforme de Réservation de Salles de Fête

Plateforme web complète développée avec Spring Boot, MySQL et Thymeleaf pour la gestion et la réservation de salles de fête.

## Contributeurs

Ce projet a été développé dans le cadre académique par :

**IFRI Master 1 - Promotion 2026**
- Encadrement : Mr KOUKPAKI Jean-Pierre
- Cours : Java

### Développeurs
- KOUTON Clément - Développeur Principal
- [Je n'ai pas trouvé de binôme]

## Table des Matières
- [Description du Projet](#description-du-projet)
- [Fonctionnalités](#fonctionnalités)
- [Technologies Utilisées](#technologies-utilisées)
- [Architecture du Projet](#architecture-du-projet)
- [Prérequis](#prérequis)
- [Installation et Configuration](#installation-et-configuration)
- [Démarrage de l'Application](#démarrage-de-lapplication)
- [Comptes de Test](#comptes-de-test)
- [Structure de la Base de Données](#structure-de-la-base-de-données)
- [API et Routes](#api-et-routes)
- [Guide d'Utilisation](#guide-dutilisation)
- [Déploiement en Production](#déploiement-en-production)
- [Résolution des Problèmes](#résolution-des-problèmes)
- [Licence](#licence)

## Description du Projet

Royal Events est une application web moderne permettant la gestion complète de réservations de salles de fête. La plateforme offre deux interfaces distinctes : une pour les clients qui souhaitent réserver des salles, et une pour les administrateurs qui gèrent les salles et valident les réservations.

### Objectifs Principaux
- Simplifier le processus de réservation de salles de fête
- Offrir une interface intuitive et responsive
- Automatiser la gestion des réservations
- Fournir un système de validation efficace pour les administrateurs
- Garantir la sécurité des données et des transactions

## Fonctionnalités

### Espace Client

#### Gestion de Compte
- Inscription avec validation des données
- Connexion sécurisée
- Modification du profil personnel
- Gestion du mot de passe

#### Réservations
- Consultation du catalogue de salles disponibles
- Filtrage des salles par critères (capacité, prix, localisation)
- Création de réservation avec sélection de dates et horaires
- Calcul automatique du montant en fonction de la durée
- Suivi du statut des réservations (en attente, approuvée, rejetée)
- Annulation de réservation (sous conditions)
- Historique complet des réservations

#### Interface Utilisateur
- Dashboard personnalisé avec statistiques
- Notifications de statut de réservation
- Design responsive adapté aux mobiles et tablettes
- Navigation intuitive

### Espace Administrateur

#### Gestion des Salles
- Création de nouvelles salles avec upload d'images
- Modification des informations des salles existantes
- Activation/désactivation de la disponibilité
- Gestion des tarifs et capacités
- Suppression de salles

#### Gestion des Réservations
- Visualisation de toutes les réservations
- Filtrage par statut (en attente, approuvée, rejetée)
- Approbation ou rejet des demandes
- Ajout de commentaires pour les clients
- Suppression de réservations

#### Gestion des Utilisateurs
- Liste complète des clients inscrits
- Consultation des profils utilisateurs
- Historique des réservations par utilisateur
- Suppression de comptes utilisateurs

#### Tableau de Bord
- Statistiques en temps réel
- Nombre total de salles, clients et réservations
- Réservations en attente de validation
- Graphiques et indicateurs de performance

## Technologies Utilisées

### Backend
- Java 17 (JDK)
- Spring Boot 3.2.2
- Spring Security (Authentification et autorisation)
- Spring Data JPA (ORM)
- Hibernate (Gestion des entités)
- Spring Validation (Validation des données)
- Lombok (Réduction du code boilerplate)

### Frontend
- Thymeleaf (Moteur de templates)
- Bootstrap 5.3.0 (Framework CSS)
- Font Awesome 6.4.0 (Icônes)
- JavaScript ES6 (Interactivité)
- CSS3 personnalisé (Design)
- Google Fonts (Typographie)

### Base de Données
- MySQL 8.0+
- MySQL Connector/J

### Outils de Build et Développement
- Maven 3.8+ (Gestion des dépendances)
- Spring Boot DevTools (Rechargement automatique)
- Git (Contrôle de version)

## Architecture du Projet

### Structure MVC (Model-View-Controller)

```
src/main/
├── java/com/reservation/sallefete/
│   ├── SalleFeteApplication.java          # Point d'entrée de l'application
│   │
│   ├── config/                            # Configuration
│   │   ├── SecurityConfig.java            # Configuration Spring Security
│   │   └── WebConfig.java                 # Configuration Web
│   │
│   ├── model/                             # Entités JPA
│   │   ├── Utilisateur.java               # Entité Utilisateur
│   │   ├── Salle.java                     # Entité Salle
│   │   └── Reservation.java               # Entité Réservation
│   │
│   ├── repository/                        # Couche d'accès aux données
│   │   ├── UtilisateurRepository.java
│   │   ├── SalleRepository.java
│   │   └── ReservationRepository.java
│   │
│   ├── service/                           # Logique métier
│   │   ├── UtilisateurService.java
│   │   ├── SalleService.java
│   │   ├── ReservationService.java
│   │   ├── CustomUserDetailsService.java
│   │   └── FileStorageService.java        # Gestion des uploads
│   │
│   └── controller/                        # Contrôleurs
│       ├── HomeController.java            # Page d'accueil
│       ├── AuthController.java            # Authentification
│       ├── ClientController.java          # Espace client
│       └── AdminController.java           # Espace admin
│
└── resources/
    ├── application.properties             # Configuration de l'application
    ├── static/                            # Ressources statiques
    │   ├── css/style.css                  # Styles personnalisés
    │   ├── js/main.js                     # Scripts JavaScript
    │   └── images/                        # Images
    │
    ├── templates/                         # Templates Thymeleaf
    │   ├── layout/
    │   │   ├── header.html                # En-tête commun
    │   │   └── footer.html                # Pied de page commun
    │   │
    │   ├── index.html                     # Page d'accueil
    │   ├── login.html                     # Page de connexion
    │   ├── register.html                  # Page d'inscription
    │   │
    │   ├── client/                        # Templates client
    │   │   ├── dashboard.html
    │   │   ├── reservation-form.html
    │   │   ├── reservation-details.html
    │   │   ├── profil.html
    │   │   └── salles.html
    │   │
    │   └── admin/                         # Templates admin
    │       ├── dashboard.html
    │       ├── salles.html
    │       ├── salle-form.html
    │       ├── reservations.html
    │       ├── reservation-details.html
    │       ├── utilisateurs.html
    │       └── utilisateur-details.html
    │
    └── sql/
        └── schema.sql                     # Script de création de la base
```

## Prérequis

Avant de commencer l'installation, assurez-vous d'avoir les éléments suivants installés sur votre machine :

### Logiciels Requis

1. **Java Development Kit (JDK) 17 ou supérieur**
    - Téléchargement : https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
    - Vérification : `java -version`

2. **MySQL Server 8.0 ou supérieur**
    - Téléchargement : https://dev.mysql.com/downloads/mysql/
    - Vérification : `mysql --version`

3. **Maven 3.8+** (optionnel, le wrapper Maven est inclus)
    - Téléchargement : https://maven.apache.org/download.cgi
    - Vérification : `mvn -version`

4. **Git** (pour cloner le projet)
    - Téléchargement : https://git-scm.com/downloads
    - Vérification : `git --version`

### Outils Recommandés (IDE)
- IntelliJ IDEA (Community ou Ultimate)
- Eclipse IDE for Enterprise Java Developers
- Visual Studio Code avec extensions Java

## Installation et Configuration

### 1. Clonage du Projet

```bash
# Cloner le dépôt Git
git clone https://github.com/votre-username/royal-events.git

# Accéder au dossier du projet
cd royal-events
```

### 2. Configuration de la Base de Données

#### Création de la base de données

```sql
# Se connecter à MySQL
mysql -u root -p

# Créer la base de données
CREATE DATABASE salle_fete_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# Vérifier la création
SHOW DATABASES;

# Quitter MySQL
exit;
```

#### Exécution du script SQL

```bash
# Méthode 1 : Via ligne de commande
mysql -u root -p salle_fete_db < src/main/resources/sql/schema.sql

# Méthode 2 : Via un client MySQL (MySQL Workbench, phpMyAdmin, etc.)
# Ouvrir le fichier schema.sql et l'exécuter
```

### 3. Configuration de l'Application

Ouvrez le fichier `src/main/resources/application.properties` et modifiez les paramètres suivants :

```properties
# Configuration MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/salle_fete_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=VOTRE_USERNAME_MYSQL
spring.datasource.password=VOTRE_MOT_DE_PASSE_MYSQL

# Configuration du serveur (optionnel)
server.port=8080

# Configuration JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Configuration Thymeleaf
spring.thymeleaf.cache=false

# Configuration Upload
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB
upload.path=uploads/images/salles/
```

### 4. Création du Dossier d'Upload

```bash
# Linux/Mac
mkdir -p uploads/images/salles

# Windows
mkdir uploads\images\salles
```

### 5. Installation des Dépendances

```bash
# Avec Maven installé
mvn clean install

# Avec le Maven Wrapper (inclus dans le projet)
# Linux/Mac
./mvnw clean install

# Windows
mvnw.cmd clean install
```

## Démarrage de l'Application

### Méthode 1 : Via Maven

```bash
# Démarrer l'application
mvn spring-boot:run

# Ou avec le wrapper Maven
./mvnw spring-boot:run    # Linux/Mac
mvnw.cmd spring-boot:run  # Windows
```

### Méthode 2 : Via IDE

1. Ouvrir le projet dans votre IDE
2. Localiser la classe `SalleFeteApplication.java`
3. Cliquer droit sur la classe et sélectionner "Run"

### Méthode 3 : Via JAR Exécutable

```bash
# Créer le JAR
mvn clean package

# Exécuter le JAR
java -jar target/salle-fete-1.0.0.jar
```

### Vérification du Démarrage

L'application démarre sur le port 8080 par défaut.

- **Accès** : http://localhost:8080
- Vous devriez voir dans la console : `Started SalleFeteApplication in X.XXX seconds`

## Comptes de Test

### Compte Administrateur

- **Email** : admin@gmail.com
- **Mot de passe** : admin
- **Rôle** : ADMIN
- **Accès** : http://localhost:8080/login

**Permissions :**
- Accès au dashboard administrateur
- Gestion complète des salles
- Validation des réservations
- Gestion des utilisateurs

### Compte Client

Créez votre propre compte client via :

- **URL** : http://localhost:8080/register
- Remplissez le formulaire avec :
    - Nom complet
    - Adresse email valide
    - Mot de passe (minimum 4 caractères)
    - Téléphone (optionnel)
    - Adresse (optionnel)

**Permissions :**
- Consultation des salles disponibles
- Création de réservations
- Suivi des réservations
- Gestion du profil personnel

## Structure de la Base de Données

### Table : utilisateurs

| Colonne | Type | Description |
|---------|------|-------------|
| id | BIGINT | Identifiant unique (PK) |
| nom | VARCHAR(255) | Nom complet de l'utilisateur |
| email | VARCHAR(255) | Email (unique) |
| password | VARCHAR(255) | Mot de passe hashé (BCrypt) |
| role | VARCHAR(50) | ADMIN ou CLIENT |
| telephone | VARCHAR(20) | Numéro de téléphone |
| adresse | TEXT | Adresse complète |
| actif | BOOLEAN | Statut du compte |
| date_creation | TIMESTAMP | Date de création |
| date_modification | TIMESTAMP | Date de dernière modification |

### Table : salles

| Colonne | Type | Description |
|---------|------|-------------|
| id | BIGINT | Identifiant unique (PK) |
| nom | VARCHAR(255) | Nom de la salle |
| description | TEXT | Description détaillée |
| capacite | INT | Nombre maximum de personnes |
| localisation | VARCHAR(255) | Adresse de la salle |
| prix_par_jour | DECIMAL(10,2) | Prix de location par jour (FCFA) |
| disponible | BOOLEAN | Disponibilité |
| image_url | VARCHAR(500) | URL de l'image |
| equipements | TEXT | Liste des équipements |
| date_creation | TIMESTAMP | Date de création |
| date_modification | TIMESTAMP | Date de dernière modification |

### Table : reservations

| Colonne | Type | Description |
|---------|------|-------------|
| id | BIGINT | Identifiant unique (PK) |
| date_reservation | TIMESTAMP | Date de la demande |
| date_debut | DATE | Date de début de réservation |
| date_fin | DATE | Date de fin de réservation |
| heure_debut | TIME | Heure de début |
| heure_fin | TIME | Heure de fin |
| utilisateur_id | BIGINT | Référence utilisateur (FK) |
| salle_id | BIGINT | Référence salle (FK) |
| statut | VARCHAR(50) | EN_ATTENTE, APPROUVEE, REJETEE |
| montant_total | DECIMAL(10,2) | Montant total calculé |
| nombre_invites | INT | Nombre d'invités |
| type_evenement | VARCHAR(100) | Type d'événement |
| besoins_speciaux | TEXT | Besoins spéciaux du client |
| commentaire_admin | TEXT | Commentaire de l'administrateur |
| date_validation | TIMESTAMP | Date de validation/rejet |
| date_modification | TIMESTAMP | Date de dernière modification |

### Relations
- Un utilisateur peut avoir plusieurs réservations (1:N)
- Une salle peut avoir plusieurs réservations (1:N)
- Une réservation appartient à un utilisateur (N:1)
- Une réservation concerne une salle (N:1)

## API et Routes

### Routes Publiques

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | / | Page d'accueil |
| GET | /home | Page d'accueil (alias) |
| GET | /login | Page de connexion |
| POST | /login | Traitement de la connexion |
| GET | /register | Page d'inscription |
| POST | /register | Traitement de l'inscription |
| POST | /logout | Déconnexion |

### Routes Client (Authentification Requise)

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /client/dashboard | Dashboard client |
| GET | /client/salles | Liste des salles disponibles |
| GET | /client/reservations/nouvelle | Formulaire de nouvelle réservation |
| POST | /client/reservations/nouvelle | Créer une réservation |
| GET | /client/reservations/{id} | Détails d'une réservation |
| POST | /client/reservations/{id}/annuler | Annuler une réservation |
| GET | /client/profil | Page de profil |
| POST | /client/profil | Modifier le profil |

### Routes Admin (Authentification Requise)

#### Dashboard
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /admin/dashboard | Dashboard admin |

#### Gestion des Salles
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /admin/salles | Liste des salles |
| GET | /admin/salles/nouvelle | Formulaire nouvelle salle |
| GET | /admin/salles/{id}/edit | Formulaire modification salle |
| POST | /admin/salles/save | Sauvegarder une salle |
| POST | /admin/salles/{id}/delete | Supprimer une salle |
| POST | /admin/salles/{id}/toggle-disponibilite | Changer disponibilité |

#### Gestion des Réservations
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /admin/reservations | Liste des réservations |
| GET | /admin/reservations/{id} | Détails d'une réservation |
| POST | /admin/reservations/{id}/approuver | Approuver une réservation |
| POST | /admin/reservations/{id}/rejeter | Rejeter une réservation |
| POST | /admin/reservations/{id}/delete | Supprimer une réservation |

#### Gestion des Utilisateurs
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /admin/utilisateurs | Liste des utilisateurs |
| GET | /admin/utilisateurs/{id} | Détails d'un utilisateur |
| POST | /admin/utilisateurs/{id}/delete | Supprimer un utilisateur |

## Guide d'Utilisation

### Pour les Clients

#### 1. Inscription
1. Accédez à http://localhost:8080/register
2. Remplissez le formulaire avec vos informations
3. Cliquez sur "Créer mon compte"
4. Vous serez redirigé vers la page de connexion

#### 2. Connexion
1. Accédez à http://localhost:8080/login
2. Entrez votre email et mot de passe
3. Cliquez sur "Se connecter"
4. Vous serez redirigé vers votre dashboard

#### 3. Consultation des Salles
1. Dans le menu, cliquez sur "Nos Salles"
2. Parcourez le catalogue des salles disponibles
3. Consultez les détails (capacité, prix, localisation, équipements)

#### 4. Création d'une Réservation
1. Cliquez sur "Réserver" ou "Nouvelle Réservation"
2. Sélectionnez une salle dans la liste déroulante
3. Choisissez les dates de début et fin
4. Indiquez les horaires souhaités
5. Renseignez le type d'événement et le nombre d'invités
6. Ajoutez des commentaires si nécessaire
7. Vérifiez le montant calculé automatiquement
8. Cliquez sur "Soumettre la Réservation"

#### 5. Suivi des Réservations
1. Accédez à votre dashboard
2. Consultez la liste de vos réservations
3. Vérifiez le statut (en attente, approuvée, rejetée)
4. Cliquez sur "Voir détails" pour plus d'informations

#### 6. Modification du Profil
1. Cliquez sur l'icône utilisateur en haut à droite
2. Sélectionnez "Mon Profil"
3. Modifiez les informations souhaitées
4. Cliquez sur "Enregistrer les modifications"

### Pour les Administrateurs

#### 1. Connexion Admin
1. Accédez à http://localhost:8080/login
2. Utilisez les identifiants admin
3. Vous serez redirigé vers le dashboard admin

#### 2. Gestion des Salles

**Créer une nouvelle salle :**
1. Allez dans "Gestion Salles"
2. Cliquez sur "Nouvelle Salle"
3. Remplissez tous les champs requis
4. Téléchargez une image de la salle
5. Cliquez sur "Créer la Salle"

**Modifier une salle :**
1. Dans la liste des salles, cliquez sur "Modifier"
2. Modifiez les informations
3. Cliquez sur "Enregistrer les modifications"

**Activer/Désactiver une salle :**
1. Dans la liste des salles, utilisez le bouton "Activer/Désactiver"

#### 3. Validation des Réservations

**Voir les réservations en attente :**
1. Accédez à "Réservations"
2. Consultez l'onglet "En Attente"
3. Cliquez sur "Voir détails" pour une réservation

**Approuver une réservation :**
1. Cliquez sur le bouton "Approuver"
2. Ajoutez un commentaire (optionnel)
3. Confirmez l'approbation

**Rejeter une réservation :**
1. Cliquez sur le bouton "Rejeter"
2. Indiquez le motif du rejet
3. Confirmez le rejet

#### 4. Gestion des Utilisateurs
1. Accédez à "Utilisateurs"
2. Consultez la liste complète des clients
3. Cliquez sur "Profil" pour voir les détails
4. Consultez l'historique des réservations de chaque client

## Déploiement en Production

### Préparation du Déploiement

#### 1. Création du fichier de configuration de production

Créez `src/main/resources/application-prod.properties` :

```properties
# Configuration Production
spring.datasource.url=jdbc:mysql://IP_SERVEUR:3306/salle_fete_db?useSSL=true&serverTimezone=UTC
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

# Hibernate
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false

# Thymeleaf (cache activé)
spring.thymeleaf.cache=true

# Logging
logging.level.root=WARN
logging.level.com.reservation.sallefete=INFO

# Upload
upload.path=/var/www/royal-events/uploads/images/salles/

# Server
server.port=8080
server.compression.enabled=true
```

#### 2. Configuration des variables d'environnement

```bash
# Linux/Mac
export DB_USERNAME=votre_username
export DB_PASSWORD=votre_password
export SPRING_PROFILES_ACTIVE=prod

# Windows
set DB_USERNAME=votre_username
set DB_PASSWORD=votre_password
set SPRING_PROFILES_ACTIVE=prod
```

### Création du JAR de Production

```bash
# Nettoyer et compiler
mvn clean package -DskipTests

# Le JAR sera dans target/
ls target/*.jar
```

### Déploiement sur Serveur Linux

#### 1. Prérequis serveur

```bash
# Installer Java
sudo apt update
sudo apt install openjdk-17-jdk

# Installer MySQL
sudo apt install mysql-server

# Vérifier les installations
java -version
mysql --version
```

#### 2. Transfert des fichiers

```bash
# Depuis votre machine locale
scp target/salle-fete-1.0.0.jar user@serveur:/home/user/
```

#### 3. Création de l'utilisateur et service systemd

```bash
# Créer un utilisateur dédié
sudo useradd -r -s /bin/false royal-events

# Créer le répertoire de l'application
sudo mkdir -p /opt/royal-events
sudo mkdir -p /var/www/royal-events/uploads/images/salles

# Copier le JAR
sudo cp salle-fete-1.0.0.jar /opt/royal-events/

# Définir les permissions
sudo chown -R royal-events:royal-events /opt/royal-events
sudo chown -R royal-events:royal-events /var/www/royal-events
```

#### 4. Créer le service systemd

Créez `/etc/systemd/system/royal-events.service` :

```ini
[Unit]
Description=Royal Events Application
After=syslog.target network.target

[Service]
User=royal-events
Type=simple
WorkingDirectory=/opt/royal-events
ExecStart=/usr/bin/java -jar /opt/royal-events/salle-fete-1.0.0.jar --spring.profiles.active=prod
Restart=always
Environment="DB_USERNAME=votre_username"
Environment="DB_PASSWORD=votre_password"

[Install]
WantedBy=multi-user.target
```

#### 5. Démarrer le service

```bash
# Recharger systemd
sudo systemctl daemon-reload

# Activer le service au démarrage
sudo systemctl enable royal-events

# Démarrer le service
sudo systemctl start royal-events

# Vérifier le statut
sudo systemctl status royal-events

# Voir les logs
sudo journalctl -u royal-events -f
```

### Configuration Nginx (Optionnel)

Si vous souhaitez utiliser un nom de domaine et HTTPS :

```nginx
server {
    listen 80;
    server_name votre-domaine.com;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }

    location /uploads/ {
        alias /var/www/royal-events/uploads/;
    }
}
```

### Sécurité en Production

1. **Changez le mot de passe admin :**
```sql
UPDATE utilisateurs SET password='$2a$10$NOUVEAU_HASH' WHERE email='admin@gmail.com';
```

2. **Configurez HTTPS avec Let's Encrypt :**
```bash
sudo apt install certbot python3-certbot-nginx
sudo certbot --nginx -d votre-domaine.com
```

3. **Configurez un firewall :**
```bash
sudo ufw allow 22/tcp
sudo ufw allow 80/tcp
sudo ufw allow 443/tcp
sudo ufw enable
```

4. **Sauvegardez régulièrement la base de données :**
```bash
# Créer un script de backup
mysqldump -u root -p salle_fete_db > backup-$(date +%Y%m%d).sql
```

## Résolution des Problèmes

### Erreur : Communications link failure

**Problème :** L'application ne peut pas se connecter à MySQL.

**Solutions :**
```bash
# Vérifier que MySQL est démarré
sudo systemctl status mysql

# Démarrer MySQL
sudo systemctl start mysql

# Vérifier les identifiants dans application.properties
# Tester la connexion
mysql -u root -p -e "USE salle_fete_db; SHOW TABLES;"
```

### Erreur : Port 8080 déjà utilisé

**Problème :** Le port 8080 est occupé par une autre application.

**Solutions :**
```bash
# Méthode 1 : Arrêter le processus sur le port 8080
# Linux/Mac
lsof -ti:8080 | xargs kill -9

# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Méthode 2 : Changer le port dans application.properties
server.port=8081
```

### Erreur : Failed to convert value of type 'java.lang.String' to required type 'java.lang.Long'

**Problème :** Conflit de routes dans le contrôleur.

**Solution :** Assurez-vous que les routes spécifiques sont déclarées avant les routes avec variables.

```java
// Correct
@GetMapping("/reservations/nouvelle")  // Route spécifique d'abord
@GetMapping("/reservations/{id}")      // Route avec variable après
```

### Erreur : Menu mobile ne s'affiche pas

**Problème :** Bootstrap JavaScript n'est pas chargé correctement.

**Solution :** Vérifiez que le script Bootstrap est présent avant la fermeture du `</body>` :

```html
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
```

### Erreur : Images non chargées

**Problème :** Le dossier d'upload n'existe pas ou les permissions sont incorrectes.

**Solutions :**
```bash
# Créer le dossier
mkdir -p uploads/images/salles

# Définir les permissions (Linux)
chmod -R 755 uploads

# Vérifier la configuration
echo "upload.path=uploads/images/salles/" >> application.properties
```

### Base de données vide après démarrage

**Problème :** Les tables sont créées mais ne contiennent pas de données.

**Solution :** Exécuter le script SQL manuellement :
```bash
mysql -u root -p salle_fete_db < src/main/resources/sql/schema.sql
```

### Erreur 403 Forbidden après connexion

**Problème :** Configuration de Spring Security incorrecte.

**Solution :** Vérifiez que le CSRF est bien configuré dans les formulaires :

```html
<form th:action="@{/login}" method="post">
    <!-- Thymeleaf ajoute automatiquement le token CSRF -->
</form>
```





