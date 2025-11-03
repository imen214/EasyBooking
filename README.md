# 🏨 EasyBooking

**EasyBooking** est une application Spring Boot de gestion de réservations d’hôtels.  
Elle permet de gérer les **hôtels**, **chambres**, **clients** et **réservations**.

---

## 👩‍💻 Équipe du projet
- Imen Salah
- Maram Hkimi

---

##  Contexte du projet

Ce projet a été développé dans le cadre du **DS1 de Développement Web** à ESPRIT.  
Objectif : Concevoir une API REST complète avec Spring Boot autour d’un contexte métier cohérent.

---

##  Entités principales

| Entité | Description |
|--------|--------------|
| **Hotel** | Gère les informations des hôtels (nom, adresse, ville). |
| **Room** | Représente les chambres d’un hôtel (numéro, prix, disponibilité). |
| **Client** | Contient les données des clients (nom, email, téléphone). |
| **Reservation** | Associe un client à une chambre pour une période donnée. |

---

## 🛠 Technologies utilisées

- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 Database
- Postman pour les tests

---

##  Endpoints REST

### 🔹 Hôtels
| Méthode | Endpoint | Description |
|----------|-----------|-------------|
| GET | `/api/hotels` | Liste de tous les hôtels |
| GET | `/api/hotels/{id}` | Obtenir un hôtel par ID |
| POST | `/api/hotels` | Ajouter un hôtel |
| PUT | `/api/hotels/{id}` | Modifier un hôtel |
| DELETE | `/api/hotels/{id}` | Supprimer un hôtel |

### 🔹 Chambres
| Méthode | Endpoint | Description |
|----------|-----------|-------------|
| GET | `/api/rooms` | Liste de toutes les chambres |
| POST | `/api/rooms` | Ajouter une chambre |
| PUT | `/api/rooms/{id}` | Modifier une chambre |
| DELETE | `/api/rooms/{id}` | Supprimer une chambre |

### 🔹 Clients
| Méthode | Endpoint | Description |
|----------|-----------|-------------|
| GET | `/api/clients` | Liste des clients |
| POST | `/api/clients` | Ajouter un client |

### 🔹 Réservations
| Méthode | Endpoint | Description |
|----------|-----------|-------------|
| GET | `/api/reservations` | Liste des réservations |
| POST | `/api/reservations` | Créer une réservation |

---

##  Instructions d’exécution

 Cloner le projet :
```bash
git clone https://github.com/imen214/EasyBooking.git
