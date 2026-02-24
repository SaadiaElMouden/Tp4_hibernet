### README — TP Héritage JPA/Hibernate

## Description du projet

Ce projet a été réalisé dans le cadre d’un travail pratique visant à comprendre et expérimenter les différentes stratégies d’héritage proposées par JPA/Hibernate.

L’application met en œuvre un projet Maven utilisant Hibernate avec une base de données H2 en mémoire afin de tester les stratégies suivantes :

- SINGLE_TABLE

- JOINED

- TABLE_PER_CLASS

Le projet inclut des opérations CRUD ainsi que des requêtes polymorphiques pour observer le comportement de chaque stratégie.

## Technologies utilisées

- Java 8+

- Maven

- Hibernate ORM

- JPA (javax.persistence)

- H2 Database

- Hibernate Validator

- Eclipse IDE

## Structure du projet
![strecture de projet](screenshots/strecture_de_projet.jpeg)

## Stratégies d’héritage implémentées
- SINGLE_TABLE

Toutes les entités sont stockées dans une seule table avec une colonne discriminante.

- JOINED

Chaque classe possède sa table avec une relation via clé étrangère.

- TABLE_PER_CLASS

Chaque classe concrète possède sa propre table indépendante.


## Exécution du projet

# Lancement de l’application
![Lancement de l'application](screenshots/Lancement%20de%20l’application.jpeg)

# Résultat SINGLE_TABLE
![Resultat SINGLE_TABLE](screenshots/Résultat%20SINGLE_TABLE.jpeg)

# Résultat JOINED
![Resultat JOINED](screenshots/Résultat%20JOINED.jpeg)