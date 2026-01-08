CREATE DATABASE gestion_etudiants;
USE gestion_etudiants;

CREATE TABLE etudiant (
  id INT PRIMARY KEY AUTO_INCREMENT,
  nom VARCHAR(50) NOT NULL,
  note DOUBLE NOT NULL,
  filiere VARCHAR(50) NOT NULL
);
