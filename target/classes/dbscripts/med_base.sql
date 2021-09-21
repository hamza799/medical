-- phpMyAdmin SQL Dump
-- version 4.9.2
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1:3306
-- Généré le :  jeu. 17 sep. 2020 à 03:48
-- Version du serveur :  10.4.10-MariaDB
-- Version de PHP :  7.3.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET AUTOCOMMIT = 0;
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données :  `tenant9`
--

-- --------------------------------------------------------

--
-- Structure de la table `consultation_synthese`
--

DROP TABLE IF EXISTS `consultation_synthese`;
CREATE TABLE IF NOT EXISTS `consultation_synthese` (
  `idconsult` bigint(20) NOT NULL AUTO_INCREMENT,
  `dateconsult` datetime DEFAULT NULL,
  `description` MEDIUMTEXT DEFAULT NULL,
  `object_mes` varchar(255) DEFAULT NULL,
  `patient_idonglet` bigint(20) NOT NULL,
  PRIMARY KEY (`idconsult`),
  KEY `FK3jx29ofqru0qoy1sgcce86ahq` (`idonglet`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


-- --------------------------------------------------------

--
-- Structure de la table `contenu_onglet`
--

DROP TABLE IF EXISTS `fiche_patient`;
CREATE TABLE IF NOT EXISTS  `fiche_patient` (
id bigint(20) NOT NULL AUTO_INCREMENT,
consul_infoa varchar(255) DEFAULT NULL,
consult_infob varchar(255) DEFAULT NULL,
descriptiona varchar(255) DEFAULT NULL,
descriptionb varchar(255) DEFAULT NULL,
traitement varchar(255) DEFAULT NULL,
date date ,
remarque varchar(255) DEFAULT NULL,

  PRIMARY KEY (id),
    FOREIGN KEY (id) REFERENCES patient2(idonglet)
)
-- --------------------------------------------------------

--
-- Structure de la table `contenu_onglet`
--

DROP TABLE IF EXISTS `contenu_onglet`;
CREATE TABLE IF NOT EXISTS `contenu_onglet` (
  `idcontenu_onglet` bigint(20) NOT NULL,
  `champ` varchar(255) DEFAULT NULL,
  `enabled` bit(1) NOT NULL,
  `entete` varchar(255) DEFAULT NULL,
  `label` varchar(255) DEFAULT NULL,
  `idpatient` bigint(20) NOT NULL,
  `idtableaux_saisie` bigint(20) NOT NULL,
  PRIMARY KEY (`idcontenu_onglet`),
  KEY `FK931860og6cab6lilmx89otdtb` (`idpatient`),
  KEY `FKt8vtvxompgc5i51snfjcet977` (`idtableaux_saisie`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `maquette_ophta`
--

DROP TABLE IF EXISTS `maquette_ophta`;
CREATE TABLE IF NOT EXISTS `maquette_ophta` (
  `idmaquette` bigint(20) NOT NULL AUTO_INCREMENT,
  `maquettename` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`idmaquette`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `section_ophta`
--

DROP TABLE IF EXISTS `section_ophta`;
CREATE TABLE IF NOT EXISTS `section_ophta` (
  `idsection_ophta` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `maquette_ophta_idmaquette` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`idsection_ophta`),
  KEY `FKt4qvdne05gshf138ey7e2chn6` (`maquette_ophta_idmaquette`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `unite_donnee_ophta`
--

DROP TABLE IF EXISTS `unite_donnee_ophta`;
CREATE TABLE IF NOT EXISTS `unite_donnee_ophta` (
  `idunite_donne_ophta` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `section_ophta_idsection_ophta` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`idunite_donne_ophta`),
  KEY `FK2xhgwueegyosb45flwy5ks1db` (`section_ophta_idsection_ophta`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1;
COMMIT;
--
-- Structure de la table `employee`
--

DROP TABLE IF EXISTS `employee`;
CREATE TABLE IF NOT EXISTS `employee` (
  `ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `FIRST_NAME` varchar(45) DEFAULT NULL,
  `LAST_NAME` varchar(45) DEFAULT NULL,
  `EMAIL` varchar(100) NOT NULL,
  `DEPARTMENT` varchar(45) DEFAULT NULL,
  `OFFICE` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `EMPLOYEE_UK_1` (`FIRST_NAME`,`LAST_NAME`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- --------------------------------------------------------

--
-- Structure de la table `event`
--

DROP TABLE IF EXISTS `event`;
CREATE TABLE IF NOT EXISTS `event` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `finish` datetime DEFAULT NULL,
  `start` datetime DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `hibernate_sequence`
--

DROP TABLE IF EXISTS `hibernate_sequence`;
CREATE TABLE IF NOT EXISTS `hibernate_sequence` (
  `next_val` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `info_patient`
--

DROP TABLE IF EXISTS `info_patient`;
CREATE TABLE IF NOT EXISTS `info_patient` (
  `idinfopatient` bigint(20) NOT NULL,
  `date` varchar(255) DEFAULT NULL,
  `champ` varchar(255) DEFAULT NULL,
  `label` varchar(255) DEFAULT NULL,
  `radio` varchar(255) DEFAULT NULL,
  `idpatient` bigint(20) NOT NULL,
  PRIMARY KEY (`idinfopatient`),
  KEY `FKf7sjtoty71kj4qydldof3c39` (`idpatient`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `onglet`
--

DROP TABLE IF EXISTS `onglet`;
CREATE TABLE IF NOT EXISTS `onglet` (
  `idonglet` bigint(20) NOT NULL,
  `enabled` bit(1) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `idcontenu_onglet` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`idonglet`),
  UNIQUE KEY `UK_28g64lk8ygl6jy1hgn2uha9u5` (`idcontenu_onglet`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `patient`
--

DROP TABLE IF EXISTS `patient`;
CREATE TABLE IF NOT EXISTS `patient` (
  `idpatient` bigint(20) NOT NULL,
  PRIMARY KEY (`idpatient`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `patient2`
--

DROP TABLE IF EXISTS `patient2`;
CREATE TABLE IF NOT EXISTS `patient2` (
  `idonglet` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `cin` varchar(255) DEFAULT NULL,
  `numtelephone` varchar(255) DEFAULT NULL,
  `ville` varchar(255) DEFAULT NULL,
  `adresse` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`idonglet`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------
-- --------------------------------------------------------

-- --------------------------------------------------------

--
-- Structure de la table `dossier_medical`
--

DROP TABLE IF EXISTS `dossier_medical`;
CREATE TABLE IF NOT EXISTS `dossier_medical` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `allergie_descri` longtext DEFAULT NULL,
  `antecendents_descri` longtext DEFAULT NULL,
  `autre_descri` longtext DEFAULT NULL,
  `diagnostic_descri` longtext DEFAULT NULL,
  `traitement_descri` longtext DEFAULT NULL,
  `patient_idonglet` longtext DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=1000002 DEFAULT CHARSET=latin1;

--

-- --------------------------------------------------------
--
-- Structure de la table `role`
--

DROP TABLE IF EXISTS `role`;
CREATE TABLE IF NOT EXISTS `role` (
  `id` bigint(20) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `sous_onglet`
--

DROP TABLE IF EXISTS `sous_onglet`;
CREATE TABLE IF NOT EXISTS `sous_onglet` (
  `id_sousonglet` bigint(20) NOT NULL,
  `sousOngletB` bit(1) NOT NULL DEFAULT b'1',
  `valuesousobglet` varchar(255) DEFAULT NULL,
  `idonglet` bigint(20) NOT NULL,
  `sous_ongletb` bit(1) NOT NULL,
  PRIMARY KEY (`id_sousonglet`),
  KEY `FKinr97a4yfl3xrxnmn1waw842x` (`idonglet`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `tableaux_saisie`
--

DROP TABLE IF EXISTS `tableaux_saisie`;
CREATE TABLE IF NOT EXISTS `tableaux_saisie` (
  `idtableaux_saisie` bigint(20) NOT NULL,
  `champ1` varchar(255) DEFAULT NULL,
  `champ10` varchar(255) DEFAULT NULL,
  `champ2` varchar(255) DEFAULT NULL,
  `champ3` varchar(255) DEFAULT NULL,
  `champ4` varchar(255) DEFAULT NULL,
  `champ5` varchar(255) DEFAULT NULL,
  `champ6` varchar(255) DEFAULT NULL,
  `champ7` varchar(255) DEFAULT NULL,
  `champ8` varchar(255) DEFAULT NULL,
  `champ9` varchar(255) DEFAULT NULL,
  `taille_champ_tab` int(11) DEFAULT NULL,
  `idcontenu_onglet` bigint(20) DEFAULT NULL,
  `nomtab` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`idtableaux_saisie`),
  KEY `FKhcryxs8tdm01flj836lxdaeha` (`idcontenu_onglet`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `user`
--

DROP TABLE IF EXISTS `user`;
CREATE TABLE IF NOT EXISTS `user` (
  `id` bigint(20) NOT NULL,
  `email` varchar(255) DEFAULT NULL,
  `first_name` varchar(255) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `codecabinet` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKob8kqyqqgmefl0aco34akdtpe` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- --------------------------------------------------------

--
-- Structure de la table `users_roles`
--

DROP TABLE IF EXISTS `users_roles`;
CREATE TABLE IF NOT EXISTS `users_roles` (
  `user_id` bigint(20) NOT NULL,
  `role_id` bigint(20) NOT NULL,
  KEY `FKt4v0rrweyk393bdgt107vdx0x` (`role_id`),
  KEY `FKgd3iendaoyh04b95ykqise6qh` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `consultation_synthese`
--
ALTER TABLE `consultation_synthese`
  ADD CONSTRAINT `FK3jx29ofqru0qoy1sgcce86ahq` FOREIGN KEY (`idonglet`) REFERENCES `patient2` (`idonglet`);

--
-- Contraintes pour la table `contenu_onglet`
--
ALTER TABLE `contenu_onglet`
  ADD CONSTRAINT `FK931860og6cab6lilmx89otdtb` FOREIGN KEY (`idpatient`) REFERENCES `patient` (`idpatient`),
  ADD CONSTRAINT `FKt8vtvxompgc5i51snfjcet977` FOREIGN KEY (`idtableaux_saisie`) REFERENCES `tableaux_saisie` (`idtableaux_saisie`);

--
-- Contraintes pour la table `info_patient`
--
ALTER TABLE `info_patient`
  ADD CONSTRAINT `FKf7sjtoty71kj4qydldof3c39` FOREIGN KEY (`idpatient`) REFERENCES `patient` (`idpatient`);

--
-- Contraintes pour la table `onglet`
--
ALTER TABLE `onglet`
  ADD CONSTRAINT `FK3qmysnfindyd0c9hg3220gkd7` FOREIGN KEY (`idcontenu_onglet`) REFERENCES `contenu_onglet` (`idcontenu_onglet`);

--
-- Contraintes pour la table `sous_onglet`
--
ALTER TABLE `sous_onglet`
  ADD CONSTRAINT `FKinr97a4yfl3xrxnmn1waw842x` FOREIGN KEY (`idonglet`) REFERENCES `onglet` (`idonglet`);

--
-- Contraintes pour la table `tableaux_saisie`
--
ALTER TABLE `tableaux_saisie`
  ADD CONSTRAINT `FKhcryxs8tdm01flj836lxdaeha` FOREIGN KEY (`idcontenu_onglet`) REFERENCES `contenu_onglet` (`idcontenu_onglet`);

--
-- Contraintes pour la table `users_roles`
--
ALTER TABLE `users_roles`
  ADD CONSTRAINT `FKgd3iendaoyh04b95ykqise6qh` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  ADD CONSTRAINT `FKt4v0rrweyk393bdgt107vdx0x` FOREIGN KEY (`role_id`) REFERENCES `role` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
