# 🛒 Hibernate JPA - Gestion de Produits

Projet Java démontrant l'utilisation de **Hibernate / JPA** pour la persistance d'entités avec relations, opérations CRUD et requêtes JPQL.

---

## 📋 Prérequis

- Java JDK 17
- Maven 3.6+
- Base de données H2 (embarquée) ou MySQL/PostgreSQL

---

## 🚀 Lancement


## ✅ Fonctionnalités

- Insertion de produits avec catégories
- Lecture de tous les produits
- Mise à jour du prix d'un produit
- Suppression d'un produit
- Recherche par plage de prix
- Relation `ManyToOne` entre `Produit` et `Categorie`

## 📸 Résultats d'exécution

### 1. 🏗️ Création des tables (DDL auto-généré par Hibernate)

Hibernate génère et exécute automatiquement le schéma de base de données au démarrage :

<img width="801" height="708" alt="Capture d&#39;écran 2026-02-17 233429" src="https://github.com/user-attachments/assets/9d0dd98b-37e5-4af1-b61a-2e314b2ea264" />


### 2. ➕ Insertion des produits

Insertion de 2 catégories et 3 produits en base :

<img width="938" height="801" alt="Capture d&#39;écran 2026-02-17 233512" src="https://github.com/user-attachments/assets/4e3bed05-ad72-447e-96f2-e2ec02a9fa5c" />


### 3. 📋 Liste de tous les produits

<img width="587" height="102" alt="Capture d&#39;écran 2026-02-17 233639" src="https://github.com/user-attachments/assets/b05f9a4e-1965-4d0f-bea2-1af221fa1b73" />


### 4. ✏️ Mise à jour du prix
<img width="712" height="652" alt="Capture d&#39;écran 2026-02-17 233711" src="https://github.com/user-attachments/assets/0ce72866-4665-4077-a6d9-07220ba809d6" />

<img width="785" height="228" alt="Capture d&#39;écran 2026-02-17 235525" src="https://github.com/user-attachments/assets/84b7ac1e-4547-4f85-a639-c1f69adc4c73" />


### 5. 🔍 Recherche par plage de prix (200 € - 600 €)

```sql
select * from Produit where prix between ? and ? order by prix
```
<img width="1088" height="862" alt="Capture d&#39;écran 2026-02-18 000232" src="https://github.com/user-attachments/assets/8626c274-3765-4fc3-85c6-44a47d988528" />


### 6. 🗑️ Suppression d'un produit

Suppression de la **Tablette** (id=3) :

<img width="777" height="195" alt="Capture d&#39;écran 2026-02-18 000342" src="https://github.com/user-attachments/assets/33542832-0999-434f-9362-5fa44db68d70" />


### 7. 📋 Liste finale après suppression

<img width="662" height="214" alt="Capture d&#39;écran 2026-02-18 000356" src="https://github.com/user-attachments/assets/22590682-9b87-4896-bf06-c90599ba6f41" />


## 🧩 Modèle de données

```
┌─────────────────────┐         ┌─────────────────────┐
│      Categorie      │         │       Produit       │
├─────────────────────┤         ├─────────────────────┤
│ id       BIGINT  PK │◄────────│ id        INT    PK │
│ nom      VARCHAR    │  1───N  │ nom       VARCHAR   │
└─────────────────────┘         │ prix      NUMERIC   │
                                │ categorie_id  FK    │
                                └─────────────────────┘
