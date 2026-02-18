package com.example;

import com.example.model.Categorie;
import com.example.model.Produit;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;

public class App {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-demo");

        insererProduits(emf);
        lireProduits(emf);
        mettreAJourPrix(emf, 1L, new BigDecimal("849.99"));
        rechercherParPlageDePrix(emf, new BigDecimal("200.00"), new BigDecimal("600.00"));
        supprimerProduit(emf, 3L);
        lireProduits(emf);

        emf.close();
    }

    private static void insererProduits(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            // Création des catégories
            Categorie informatique = new Categorie("Informatique");
            Categorie telephonie  = new Categorie("Téléphonie");
            em.persist(informatique);
            em.persist(telephonie);

            // Création des produits liés aux catégories
            em.persist(new Produit("Laptop",      new BigDecimal("999.99"), informatique));
            em.persist(new Produit("Smartphone",  new BigDecimal("499.99"), telephonie));
            em.persist(new Produit("Tablette",    new BigDecimal("299.99"), telephonie));

            em.getTransaction().commit();
            System.out.println("Produits insérés avec succès !");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }



    private static void mettreAJourPrix(EntityManagerFactory emf, Long id, BigDecimal nouveauPrix) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Produit produit = em.find(Produit.class, id);
            if (produit != null) {
                produit.setPrix(nouveauPrix);          // JPA détecte le changement (dirty checking)
                System.out.println("\nPrix mis à jour : " + produit);
            } else {
                System.out.println("Produit introuvable (id=" + id + ")");
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    private static void supprimerProduit(EntityManagerFactory emf, Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Produit produit = em.find(Produit.class, id);
            if (produit != null) {
                em.remove(produit);
                System.out.println("\nProduit supprimé : " + produit);
            } else {
                System.out.println("Produit introuvable (id=" + id + ")");
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    private static void rechercherParPlageDePrix(EntityManagerFactory emf,
                                                 BigDecimal prixMin,
                                                 BigDecimal prixMax) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Produit> produits = em
                    .createQuery(
                            "SELECT p FROM Produit p WHERE p.prix BETWEEN :prixMin AND :prixMax ORDER BY p.prix",
                            Produit.class)
                    .setParameter("prixMin", prixMin)
                    .setParameter("prixMax", prixMax)
                    .getResultList();

            System.out.println("\nProduits entre " + prixMin + " € et " + prixMax + " € :");
            produits.forEach(System.out::println);
        } finally {
            em.close();
        }
    }


    private static void lireProduits(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Produit> produits = em
                    .createQuery("SELECT p FROM Produit p", Produit.class)
                    .getResultList();

            System.out.println("\nListe des produits :");
            produits.forEach(System.out::println);
        } finally {
            em.close();
        }
    }
}