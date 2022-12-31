-- Dumping routines for database 'cabinet001'
--
/*!50003 DROP PROCEDURE IF EXISTS `getAllDepense` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'NO_AUTO_VALUE_ON_ZERO' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `getAllDepense`()
BEGIN

SET SESSION group_concat_max_len=100000000000000;

select * from (SELECT CONCAT(
    '[', 
    GROUP_CONCAT(JSON_OBJECT('id', id,'depense_local_date_time', depense_local_date_time, 'montant', montant
    ,'motifdepense', motifdepense, 'remarque_depense', remarque_depense
     ,'patient_idonglet', patient_idonglet,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM depense
where id <=  (select (count(id) *1 / 8) from depense) 
union all 
(SELECT CONCAT(
      '[', 
    GROUP_CONCAT(JSON_OBJECT('id', id,'depense_local_date_time', depense_local_date_time, 'montant', montant
    ,'motifdepense', motifdepense, 'remarque_depense', remarque_depense
     ,'patient_idonglet', patient_idonglet ,'state_of_delete' ,state_of_delete
   )),
    ']'
)  as result
FROM depense
where id  > (select (count(id) *1 / 8) from depense)  and id <= (select (count(id) *  2 / 8) from depense) )

union all 
(SELECT CONCAT(
    '[', 
    GROUP_CONCAT(JSON_OBJECT('id', id,'depense_local_date_time', depense_local_date_time, 'montant', montant
    ,'motifdepense', motifdepense, 'remarque_depense', remarque_depense
     ,'patient_idonglet', patient_idonglet ,'state_of_delete' ,state_of_delete
   )),
    ']'
)  as result
FROM depense
where id  > (select (count(id) *2/ 8) from depense)  and id <= (select (count(id) *  4 / 8 ) from depense))
union all 
(SELECT CONCAT(
    '[', 
    GROUP_CONCAT(JSON_OBJECT('id', id,'depense_local_date_time', depense_local_date_time, 'montant', montant
    ,'motifdepense', motifdepense, 'remarque_depense', remarque_depense
     ,'patient_idonglet', patient_idonglet ,'state_of_delete'  , state_of_delete
   )),
    ']'
)  as result
FROM depense
where id  > (select (count(id) *4 / 8) from depense)  and id <= (select (count(id) *  6 / 8) from depense) )

union all 
(SELECT CONCAT(
     '[', 
    GROUP_CONCAT(JSON_OBJECT('id', id,'depense_local_date_time', depense_local_date_time, 'montant', montant
    ,'motifdepense', motifdepense, 'remarque_depense', remarque_depense
     ,'patient_idonglet', patient_idonglet ,'state_of_delete'  ,state_of_delete 
   )),
    ']'
)  as result
FROM depense
where id  > (select (count(id) *6 / 8) from depense)  and id <= (select (count(id) *  8 / 8) from depense) )) as total
;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `getAllPatient3` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'NO_AUTO_VALUE_ON_ZERO' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `getAllPatient3`()
BEGIN

SET SESSION group_concat_max_len=1000000000;

select * from (SELECT CONCAT(
    '[', 
    GROUP_CONCAT(JSON_OBJECT('id', idonglet,'name', name, 'email', email
    ,'cin', cin, 'numtelephone', numtelephone
     ,'ville', ville, 'adresse', adresse ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM patient2
where idonglet <=  (select (count(idonglet) *1 / 8) from patient2) 
union all 
(SELECT CONCAT(
     '[', 
    GROUP_CONCAT(JSON_OBJECT('id', idonglet,'name', name, 'email', email
    ,'cin', cin, 'numtelephone', numtelephone
     ,'ville', ville, 'adresse', adresse ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM patient2
where idonglet  > (select (count(idonglet) *1 / 8) from patient2)  and idonglet <= (select (count(idonglet) *  2 / 8) from patient2) )

union all 
(SELECT CONCAT(
     '[', 
    GROUP_CONCAT(JSON_OBJECT('id', idonglet,'name', name, 'email', email
    ,'cin', cin, 'numtelephone', numtelephone
     ,'ville', ville, 'adresse', adresse ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM patient2
where idonglet  > (select (count(idonglet) *2/ 8) from patient2)  and idonglet <= (select (count(idonglet) *  4 / 8) from patient2) )
union all 
(SELECT CONCAT(
     '[', 
    GROUP_CONCAT(JSON_OBJECT('id', idonglet,'name', name, 'email', email
    ,'cin', cin, 'numtelephone', numtelephone
     ,'ville', ville, 'adresse', adresse ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM patient2
where idonglet  > (select (count(idonglet) *4/ 8) from patient2)  and idonglet <= (select (count(idonglet) *  6 / 8) from patient2) )
union all 
(SELECT CONCAT(
     '[', 
    GROUP_CONCAT(JSON_OBJECT('id', idonglet,'name', name, 'email', email
    ,'cin', cin, 'numtelephone', numtelephone
     ,'ville', ville, 'adresse', adresse ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM patient2
where idonglet  > (select (count(idonglet) *6 / 8) from patient2)  and idonglet <= (select (count(idonglet) *  8 / 8) from patient2) ) ) as total 


 ;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `getAllRecette` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'NO_AUTO_VALUE_ON_ZERO' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `getAllRecette`()
BEGIN

SET SESSION group_concat_max_len=100000000000000;

select * from (SELECT CONCAT(
    '[', 
    GROUP_CONCAT(JSON_OBJECT('id', id,'modepaiement', modepaiement, 'remarque', remarque
    ,'tarif_consultation', tarif_consultation, 'patient_idonglet', patient_idonglet
     ,'local_date_time', local_date_time ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM recette
where id <=  (select (count(id) *1 / 8) from recette) 
union all 
(SELECT CONCAT(
     '[', 
   GROUP_CONCAT(JSON_OBJECT('id', id,'modepaiement', modepaiement, 'remarque', remarque
    ,'tarif_consultation', tarif_consultation, 'patient_idonglet', patient_idonglet
     ,'local_date_time', local_date_time ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM recette
where id  > (select (count(id) *1 / 8) from recette)  and id <= (select (count(id) *  2 / 8) from recette) )

union all 
(SELECT CONCAT(
     '[', 
     GROUP_CONCAT(JSON_OBJECT('id', id,'modepaiement', modepaiement, 'remarque', remarque
    ,'tarif_consultation', tarif_consultation, 'patient_idonglet', patient_idonglet
     ,'local_date_time', local_date_time ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM recette
where id  > (select (count(id) *2/ 8) from recette)  and id <= (select (count(id) *  4 / 8 ) from recette))
union all 
(SELECT CONCAT(
     '[', 
    GROUP_CONCAT(JSON_OBJECT('id', id,'modepaiement', modepaiement, 'remarque', remarque
    ,'tarif_consultation', tarif_consultation, 'patient_idonglet', patient_idonglet
     ,'local_date_time', local_date_time ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM recette
where id  > (select (count(id) *4 / 8) from recette)  and id <= (select (count(id) *  6 / 8) from recette) )

union all 
(SELECT CONCAT(
     '[', 
    GROUP_CONCAT(JSON_OBJECT('id', id,'modepaiement', modepaiement, 'remarque', remarque
    ,'tarif_consultation', tarif_consultation, 'patient_idonglet', patient_idonglet
     ,'local_date_time', local_date_time ,'state_of_delete' , state_of_delete
   )),
    ']'
)  as result
FROM recette
where id  > (select (count(id) *6 / 8) from recette)  and id <= (select (count(id) *  8 / 8) from recette) )) as total
;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2021-09-26  9:06:49