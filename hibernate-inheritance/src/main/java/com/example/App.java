package com.example;

import com.example.model.joined.Developpeur;
import com.example.model.joined.Employe;
import com.example.model.joined.Manager;
import com.example.model.singletable.Moto;
import com.example.model.singletable.Vehicule;
import com.example.model.singletable.Voiture;
import com.example.model.tableperclass.Electronique;
import com.example.model.tableperclass.Livre;
import com.example.model.tableperclass.Produit;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.List;

public class App {

    public static void main(String[] args) {

        // Initialisation de l'EntityManagerFactory à partir du persistence-unit
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-inheritance");

        try {

            // Démo héritage SINGLE_TABLE
            System.out.println("\n=== Démo stratégie SINGLE_TABLE ===");
            testSingleTable(emf);

            // Démo héritage JOINED
            System.out.println("\n=== Démo stratégie JOINED ===");
            testJoined(emf);

            // Démo héritage TABLE_PER_CLASS
            System.out.println("\n=== Démo stratégie TABLE_PER_CLASS ===");
            testTablePerClass(emf);

        } finally {
            // Libération des ressources JPA
            emf.close();
        }
    }

    private static void testSingleTable(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            // Ajout d'un petit lot de véhicules
            System.out.println("Insertion de véhicules...");

            Voiture voiture1 = new Voiture(
                    "Kia", "Rio", LocalDate.of(2021, 2, 12), 14500.0,
                    4, true, "Essence"
            );

            Voiture voiture2 = new Voiture(
                    "Seat", "Ibiza", LocalDate.of(2019, 10, 5), 13200.0,
                    5, false, "Diesel"
            );

            Moto moto1 = new Moto(
                    "Yamaha", "MT-07", LocalDate.of(2020, 6, 18), 9800.0,
                    689, "Manuelle"
            );

            em.persist(voiture1);
            em.persist(voiture2);
            em.persist(moto1);

            em.getTransaction().commit();
            System.out.println("Insertion terminée (SINGLE_TABLE).");

            // Nettoyer le contexte pour relire depuis la BD
            em.clear();

            System.out.println("\nTous les véhicules :");
            List<Vehicule> vehicules = em.createQuery("SELECT v FROM Vehicule v", Vehicule.class)
                    .getResultList();
            vehicules.forEach(System.out::println);

            System.out.println("\nUniquement les voitures :");
            List<Voiture> voitures = em.createQuery("SELECT v FROM Voiture v", Voiture.class)
                    .getResultList();
            voitures.forEach(System.out::println);

            System.out.println("\nUniquement les motos :");
            List<Moto> motos = em.createQuery("SELECT m FROM Moto m", Moto.class)
                    .getResultList();
            motos.forEach(System.out::println);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void testJoined(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            // Création de profils d'employés différents
            System.out.println("Insertion d'employés...");

            Developpeur dev1 = new Developpeur(
                    "El Idrissi", "Rania", "rania.elidrissi@devmail.com", LocalDate.of(2022, 3, 10),
                    "Java", "Backend", 3
            );

            Developpeur dev2 = new Developpeur(
                    "Amrani", "Youssef", "youssef.amrani@devmail.com", LocalDate.of(2021, 11, 2),
                    "Python", "Data", 4
            );

            Manager manager1 = new Manager(
                    "Bennani", "Salma", "salma.bennani@corpmail.com", LocalDate.of(2020, 6, 15),
                    "RH", 7, 18000.0
            );

            em.persist(dev1);
            em.persist(dev2);
            em.persist(manager1);

            em.getTransaction().commit();
            System.out.println("Insertion terminée (JOINED).");

            em.clear();

            System.out.println("\nTous les employés :");
            List<Employe> employes = em.createQuery("SELECT e FROM Employe e", Employe.class)
                    .getResultList();
            employes.forEach(System.out::println);

            System.out.println("\nTous les développeurs :");
            List<Developpeur> devs = em.createQuery("SELECT d FROM Developpeur d", Developpeur.class)
                    .getResultList();
            devs.forEach(System.out::println);

            System.out.println("\nTous les managers :");
            List<Manager> managers = em.createQuery("SELECT m FROM Manager m", Manager.class)
                    .getResultList();
            managers.forEach(System.out::println);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void testTablePerClass(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            // Insertion de produits variés (livres + électronique)
            System.out.println("Insertion de produits...");

            Livre livre1 = new Livre(
                    "Clean Architecture", 320.0, "Exemples + bonnes pratiques",
                    "Robert C. Martin", "978-0134494166", 432, "Pearson"
            );

            Livre livre2 = new Livre(
                    "Refactoring", 410.0, "Améliorer le code sans tout casser",
                    "Martin Fowler", "978-0134757599", 448, "Addison-Wesley"
            );

            Electronique elec1 = new Electronique(
                    "Casque Bluetooth", 180.0, "Réduction de bruit active",
                    "Sony", "WH-CH720N", 24, "ANC, USB-C, multipoint"
            );

            em.persist(livre1);
            em.persist(livre2);
            em.persist(elec1);

            em.getTransaction().commit();
            System.out.println("Insertion terminée (TABLE_PER_CLASS).");

            em.clear();

            System.out.println("\nTous les produits :");
            List<Produit> produits = em.createQuery("SELECT p FROM Produit p", Produit.class)
                    .getResultList();
            produits.forEach(System.out::println);

            System.out.println("\nTous les livres :");
            List<Livre> livres = em.createQuery("SELECT l FROM Livre l", Livre.class)
                    .getResultList();
            livres.forEach(System.out::println);

            System.out.println("\nTous les électroniques :");
            List<Electronique> elecs = em.createQuery("SELECT e FROM Electronique e", Electronique.class)
                    .getResultList();
            elecs.forEach(System.out::println);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}