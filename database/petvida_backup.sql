CREATE DATABASE  IF NOT EXISTS `petvida` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;
USE `petvida`;
-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: petvida
-- ------------------------------------------------------
-- Server version	5.5.5-10.4.32-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `animal`
--

DROP TABLE IF EXISTS `animal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `animal` (
  `codigo` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `especie` varchar(50) NOT NULL,
  `raca` varchar(50) DEFAULT NULL,
  `sexo` char(1) DEFAULT NULL,
  `data_nascimento` date DEFAULT NULL,
  `peso` decimal(5,2) DEFAULT NULL,
  `cpf_tutor` varchar(14) NOT NULL,
  `codigo_especie` int(11) DEFAULT NULL,
  `codigo_raca` int(11) DEFAULT NULL,
  PRIMARY KEY (`codigo`),
  KEY `cpf_tutor` (`cpf_tutor`),
  KEY `fk_animal_especie` (`codigo_especie`),
  KEY `fk_animal_raca_especie` (`codigo_raca`,`codigo_especie`),
  CONSTRAINT `animal_ibfk_1` FOREIGN KEY (`cpf_tutor`) REFERENCES `cliente` (`cpf`),
  CONSTRAINT `fk_animal_especie` FOREIGN KEY (`codigo_especie`) REFERENCES `especie` (`codigo`),
  CONSTRAINT `fk_animal_raca_especie` FOREIGN KEY (`codigo_raca`, `codigo_especie`) REFERENCES `raca` (`codigo`, `codigo_especie`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `animal`
--

LOCK TABLES `animal` WRITE;
/*!40000 ALTER TABLE `animal` DISABLE KEYS */;
INSERT INTO `animal` VALUES (1,'Mel','Cachorro','Golden Retriever','F','2021-03-10',25.50,'101.101.101-01',1,1),(2,'Thor','Cachorro','Labrador','M','2020-07-15',30.20,'101.101.101-01',1,2),(3,'Mimi','Gato','Siamês','F','2022-01-20',4.50,'202.202.202-02',2,3),(4,'Nina','Gato','Persa','F','2021-11-05',4.10,'303.303.303-03',2,4),(5,'Bob','Cachorro','Poodle','M','2019-09-12',8.30,'303.303.303-03',1,5),(6,'Luna','Cachorro','Shih-tzu','F','2023-02-18',6.20,'404.404.404-04',1,6),(7,'Amora','Gato','Angorá','F','2018-05-12',6.74,'900.000.001-07',2,7),(8,'Bento','Cachorro','Labrador','M','2021-02-01',31.39,'900.000.002-14',1,2),(9,'Pipoca','Cachorro','Poodle','F','2021-06-06',8.85,'900.000.003-21',1,5),(10,'Tobias','Cachorro','Golden Retriever','M','2022-06-12',21.24,'900.000.004-28',1,1),(11,'Nala','Gato','Vira-lata','F','2019-07-03',4.98,'900.000.005-35',2,8),(12,'Apolo','Cachorro','Golden Retriever','M','2018-02-08',23.42,'900.000.006-42',1,1),(13,'Dora','Cachorro','Golden Retriever','F','2016-06-17',25.44,'900.000.007-49',1,1),(14,'Simba','Cachorro','Border Collie','M','2016-04-07',28.75,'900.000.008-56',1,9),(15,'Belinha','Gato','Siamês','F','2018-05-20',6.31,'900.000.009-63',2,3),(16,'Fred','Cachorro','Golden Retriever','M','2021-07-14',30.57,'900.000.010-70',1,1),(17,'Maia','Cachorro','Spitz Alemão','F','2022-05-17',4.76,'900.000.011-77',1,10),(18,'Zeus','Cachorro','Beagle','M','2023-12-17',17.57,'900.000.012-84',1,11),(19,'Cacau','Gato','Maine Coon','F','2023-02-28',6.03,'900.000.013-91',2,12),(20,'Maya','Cachorro','Golden Retriever','M','2017-07-04',17.26,'900.000.014-98',1,1),(21,'Rex','Cachorro','Shih-tzu','F','2017-03-10',30.36,'900.000.015-05',1,6),(22,'Kiara','Cachorro','Shih-tzu','M','2016-10-13',14.79,'900.000.016-12',1,6),(23,'Lola','Gato','Persa','F','2021-01-16',7.52,'900.000.017-19',2,4),(24,'Chico','Cachorro','Poodle','M','2022-10-19',24.17,'900.000.018-26',1,5),(25,'Melody','Cachorro','Poodle','F','2023-04-27',18.12,'900.000.019-33',1,5),(26,'Bolt','Cachorro','Golden Retriever','M','2017-07-10',11.18,'900.000.020-40',1,1),(27,'Paco','Gato','Angorá','F','2020-11-01',7.33,'900.000.021-47',2,7),(28,'Kika','Cachorro','Beagle','M','2018-11-20',30.72,'900.000.022-54',1,11),(29,'Zeca','Cachorro','Spitz Alemão','F','2017-08-24',18.14,'900.000.023-61',1,10),(30,'Frida','Cachorro','Shih-tzu','M','2020-01-21',11.60,'900.000.024-68',1,6),(31,'Cookie','Gato','Vira-lata','F','2016-05-23',5.34,'900.000.025-75',2,8),(32,'Ravi','Cachorro','Vira-lata','M','2019-01-20',19.19,'900.000.026-82',1,13),(33,'Duke','Cachorro','Vira-lata','F','2016-04-13',27.03,'900.000.001-07',1,13),(34,'Estrela','Cachorro','Beagle','M','2018-11-17',26.70,'900.000.002-14',1,11),(35,'Princesa','Gato','Siamês','F','2020-05-09',3.36,'900.000.003-21',2,3),(36,'Nino','Cachorro','Labrador','M','2017-09-19',21.86,'900.000.004-28',1,2),(37,'Bidu','Cachorro','Spitz Alemão','F','2020-06-07',19.42,'900.000.005-35',1,10),(38,'Tina','Cachorro','Beagle','M','2019-11-09',16.16,'900.000.006-42',1,11),(39,'Nick','Gato','Vira-lata','F','2019-01-19',7.54,'900.000.007-49',2,8),(40,'Pandora','Cachorro','Beagle','M','2020-04-11',12.04,'900.000.008-56',1,11),(41,'Amendoim','Cachorro','Border Collie','F','2021-01-19',5.03,'900.000.009-63',1,9),(42,'Tom','Cachorro','Beagle','M','2022-09-27',14.69,'900.000.010-70',1,11),(43,'Paçoca','Gato','Angorá','F','2020-07-03',5.45,'900.000.011-77',2,7),(44,'Fiona','Cachorro','Golden Retriever','M','2019-11-18',13.16,'900.000.012-84',1,1),(45,'Oliver','Cachorro','Shih-tzu','F','2016-10-03',19.53,'900.000.013-91',1,6),(46,'Lili','Cachorro','Border Collie','M','2023-01-09',17.32,'900.000.014-98',1,9),(47,'Pitoco','Gato','Angorá','F','2021-07-24',3.07,'900.000.015-05',2,7),(48,'Jade','Cachorro','Golden Retriever','M','2018-02-17',21.63,'900.000.016-12',1,1),(49,'Pingo','Cachorro','Spitz Alemão','F','2018-01-16',14.68,'900.000.017-19',1,10),(50,'Max','Cachorro','Beagle','M','2017-12-14',12.36,'900.000.018-26',1,11),(9999,'Rex Atualizado','Cachorro','SRD','M','2022-05-10',13.75,'101.101.101-01',1,14);
/*!40000 ALTER TABLE `animal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `animal_vacina`
--

DROP TABLE IF EXISTS `animal_vacina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `animal_vacina` (
  `codigo_animal` int(11) NOT NULL,
  `codigo_vacina` int(11) NOT NULL,
  `data_aplicacao` date NOT NULL,
  PRIMARY KEY (`codigo_animal`,`codigo_vacina`,`data_aplicacao`),
  KEY `codigo_vacina` (`codigo_vacina`),
  CONSTRAINT `animal_vacina_ibfk_1` FOREIGN KEY (`codigo_animal`) REFERENCES `animal` (`codigo`),
  CONSTRAINT `animal_vacina_ibfk_2` FOREIGN KEY (`codigo_vacina`) REFERENCES `vacina` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `animal_vacina`
--

LOCK TABLES `animal_vacina` WRITE;
/*!40000 ALTER TABLE `animal_vacina` DISABLE KEYS */;
INSERT INTO `animal_vacina` VALUES (1,1,'2025-01-20'),(1,2,'2025-02-25'),(1,2,'2026-05-18'),(1,3,'2025-01-20'),(1,4,'2025-05-15'),(1,4,'2026-04-05'),(2,2,'2025-02-15'),(2,2,'2025-08-09'),(2,3,'2025-02-15'),(3,3,'2025-03-15'),(3,3,'2025-04-30'),(3,3,'2026-01-17'),(4,1,'2025-04-10'),(4,3,'2025-09-06'),(4,3,'2025-09-17'),(5,2,'2025-06-10'),(5,2,'2025-10-14'),(5,3,'2025-06-10'),(6,2,'2026-07-28'),(7,3,'2025-04-07'),(7,3,'2026-04-26'),(8,1,'2025-05-11'),(9,1,'2026-06-27'),(11,3,'2025-04-20'),(11,3,'2026-04-07'),(11,3,'2026-08-14'),(13,2,'2026-08-13'),(14,3,'2026-01-07'),(15,3,'2025-06-05'),(15,3,'2025-11-26'),(16,4,'2025-06-09'),(17,3,'2025-06-13'),(18,3,'2026-09-14'),(19,3,'2026-05-10'),(21,3,'2025-05-23'),(21,3,'2026-11-06'),(23,3,'2025-01-22'),(23,3,'2026-03-04'),(23,3,'2026-05-20'),(23,3,'2026-07-03'),(23,3,'2026-08-16'),(24,1,'2025-02-25'),(24,2,'2025-05-13'),(24,2,'2026-08-10'),(24,3,'2025-05-10'),(24,3,'2025-12-03'),(26,3,'2025-06-30'),(26,4,'2025-02-01'),(27,3,'2025-07-26'),(27,3,'2026-08-07'),(29,3,'2025-07-20'),(29,4,'2025-12-28'),(30,2,'2025-01-08'),(30,2,'2025-01-31'),(31,3,'2025-01-13'),(31,3,'2026-03-02'),(31,3,'2026-03-09'),(33,3,'2026-03-23'),(33,3,'2026-05-24'),(36,2,'2025-06-16'),(36,4,'2026-09-05'),(37,2,'2025-02-26'),(38,1,'2025-05-27'),(38,1,'2025-07-23'),(39,3,'2026-01-13'),(40,3,'2026-09-19'),(40,4,'2025-08-16'),(40,4,'2026-05-21'),(42,1,'2025-02-26'),(42,2,'2026-11-13'),(42,4,'2026-03-16'),(43,3,'2026-03-11'),(43,3,'2026-06-30'),(43,3,'2026-07-23'),(45,2,'2025-02-16'),(47,3,'2025-06-30'),(48,3,'2025-01-24'),(50,2,'2025-10-29'),(50,3,'2026-01-12'),(50,4,'2026-01-10');
/*!40000 ALTER TABLE `animal_vacina` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cargo`
--

DROP TABLE IF EXISTS `cargo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cargo` (
  `codigo` int(11) NOT NULL AUTO_INCREMENT,
  `nome` varchar(50) NOT NULL,
  `descricao` varchar(150) DEFAULT NULL,
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `nome` (`nome`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cargo`
--

LOCK TABLES `cargo` WRITE;
/*!40000 ALTER TABLE `cargo` DISABLE KEYS */;
INSERT INTO `cargo` VALUES (1,'Recepcionista',NULL),(2,'Veterinário',NULL),(3,'Veterinária',NULL),(4,'Assistente',NULL),(5,'Administrador',NULL);
/*!40000 ALTER TABLE `cargo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
  `cpf` varchar(14) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `endereco` varchar(150) DEFAULT NULL,
  `telefone` varchar(20) DEFAULT NULL,
  `data_cadastro` date DEFAULT NULL,
  PRIMARY KEY (`cpf`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
INSERT INTO `cliente` VALUES ('101.101.101-01','Tutor PetVida Atualizado','Rua Nova, 250','47988888888',NULL),('202.202.202-02','João Pereira','Rua Central, 250','11988880002',NULL),('303.303.303-03','Camila Ferreira','Av. Brasil, 500','11988880003',NULL),('404.404.404-04','Lucas Martins','Rua Azul, 80','11988880004',NULL),('900.000.001-07','Beatriz Almeida','Rua Primavera, 41','47988880001',NULL),('900.000.002-14','Gabriel Ribeiro','Rua Alameda, 55','47988880002',NULL),('900.000.003-21','Isabela Castro','Av. Brasil, 752','47988880003',NULL),('900.000.004-28','Pedro Fernandes','Rua Laranjeiras, 14','47988880004',NULL),('900.000.005-35','Luiza Carvalho','Rua Bela Vista, 67','47988880005',NULL),('900.000.006-42','Mateus Gomes','Rua dos Pinheiros, 90','47988880006',NULL),('900.000.007-49','Helena Rodrigues','Rua Santa Clara, 23','47988880007',NULL),('900.000.008-56','Rafael Nogueira','Av. das Palmeiras, 700','47988880008',NULL),('900.000.009-63','Sofia Martins','Rua Dom Pedro, 120','47988880009',NULL),('900.000.010-70','Leonardo Costa','Rua do Sol, 42','47988880010',NULL),('900.000.011-77','Mariana Barbosa','Rua Itapema, 86','47988880011',NULL),('900.000.012-84','Henrique Lima','Rua Jaragua, 60','47988880012',NULL),('900.000.013-91','Alice Ferreira','Rua Pioneiros, 310','47988880013',NULL),('900.000.014-98','Caio Teixeira','Rua Amazonas, 155','47988880014',NULL),('900.000.015-05','Clara Azevedo','Rua Campinas, 99','47988880015',NULL),('900.000.016-12','Gustavo Moreira','Av. 7 de Setembro, 174','47988880016',NULL),('900.000.017-19','Laura Cardoso','Rua do Comercio, 19','47988880017',NULL),('900.000.018-26','Felipe Oliveira','Rua Floripa, 212','47988880018',NULL),('900.000.019-33','Julia Reis','Rua dos Cedros, 43','47988880019',NULL),('900.000.020-40','Enzo Batista','Rua Palmeiras, 135','47988880020',NULL),('900.000.021-47','Bianca Silveira','Rua Itajai, 147','47988880021',NULL),('900.000.022-54','Samuel Campos','Rua Nova, 33','47988880022',NULL),('900.000.023-61','Nicole Pires','Rua Sao Jorge, 217','47988880023',NULL),('900.000.024-68','Arthur Cunha','Rua do Lago, 188','47988880024',NULL),('900.000.025-75','Vitoria Mendes','Rua Sao Paulo, 50','47988880025',NULL),('900.000.026-82','Thiago Dias','Rua Central, 807','47988880026',NULL);
/*!40000 ALTER TABLE `cliente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `consulta`
--

DROP TABLE IF EXISTS `consulta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `consulta` (
  `codigo` int(11) NOT NULL,
  `data_consulta` date NOT NULL,
  `horario` time NOT NULL,
  `codigo_animal` int(11) NOT NULL,
  `codigo_veterinario` int(11) NOT NULL,
  `diagnostico` varchar(255) DEFAULT NULL,
  `valor` decimal(10,2) NOT NULL,
  PRIMARY KEY (`codigo`),
  KEY `codigo_animal` (`codigo_animal`),
  KEY `codigo_veterinario` (`codigo_veterinario`),
  CONSTRAINT `consulta_ibfk_1` FOREIGN KEY (`codigo_animal`) REFERENCES `animal` (`codigo`),
  CONSTRAINT `consulta_ibfk_2` FOREIGN KEY (`codigo_veterinario`) REFERENCES `funcionario` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `consulta`
--

LOCK TABLES `consulta` WRITE;
/*!40000 ALTER TABLE `consulta` DISABLE KEYS */;
INSERT INTO `consulta` VALUES (1,'2025-01-15','09:00:00',1,2,'Consulta de rotina',180.00),(2,'2025-03-10','10:30:00',3,3,'Alergia de pele',220.00),(3,'2025-05-05','14:00:00',2,2,'Avaliação clínica',200.00),(4,'2025-05-20','16:00:00',4,4,'Infecção urinária',250.00),(5,'2025-08-12','11:00:00',5,3,'Problema gastrointestinal',300.00),(6,'2025-11-03','15:30:00',6,4,'Consulta preventiva',180.00),(7,'2025-11-27','09:45:00',20,4,'Reavaliacao pos-tratamento',140.00),(8,'2025-12-31','16:00:00',37,7,'Reavaliacao pos-tratamento',200.00),(9,'2026-05-26','11:45:00',4,8,'Problema gastrointestinal',320.00),(10,'2025-12-28','14:30:00',21,2,'Investigacao parasitaria',280.00),(11,'2026-08-24','15:30:00',38,3,'Dor articular',180.00),(12,'2025-08-21','13:30:00',5,4,'Reavaliacao pos-tratamento',190.00),(13,'2025-07-28','12:45:00',22,7,'Acompanhamento nutricional',220.00),(14,'2025-01-04','11:15:00',39,8,'Retorno clinico',140.00),(15,'2026-10-07','16:45:00',6,2,'Investigacao parasitaria',220.00),(16,'2026-06-11','11:30:00',23,3,'Otite',300.00),(17,'2025-10-22','14:00:00',40,4,'Exame de rotina',280.00),(18,'2025-07-31','10:00:00',7,7,'Dor articular',180.00),(19,'2025-04-13','14:00:00',24,8,'Investigacao parasitaria',220.00),(20,'2025-06-29','15:30:00',41,2,'Sintomas respiratorios',190.00),(21,'2025-07-25','09:45:00',8,3,'Reavaliacao pos-tratamento',200.00),(22,'2025-10-26','11:45:00',25,4,'Consulta de rotina',250.00),(23,'2025-05-29','13:45:00',42,7,'Check-up preventivo',300.00),(24,'2026-08-20','10:45:00',9,8,'Consulta de rotina',140.00),(25,'2026-10-04','17:00:00',26,2,'Avaliacao clinica',300.00),(26,'2026-02-15','12:15:00',43,3,'Quadro alergico',220.00),(27,'2025-02-10','14:00:00',10,4,'Reavaliacao pos-tratamento',140.00),(28,'2026-04-05','10:00:00',27,7,'Retorno clinico',220.00),(29,'2026-08-23','15:45:00',44,8,'Quadro alergico',200.00),(30,'2026-09-23','16:15:00',11,2,'Exame de rotina',180.00),(31,'2025-01-11','16:00:00',28,3,'Sintomas respiratorios',200.00),(32,'2026-05-05','11:45:00',45,4,'Sintomas respiratorios',180.00),(33,'2026-02-23','18:45:00',12,7,'Consulta de rotina',140.00),(34,'2025-06-30','08:30:00',29,8,'Sintomas respiratorios',250.00),(35,'2026-03-23','11:15:00',46,2,'Quadro alergico',140.00),(36,'2025-06-21','13:45:00',13,3,'Consulta de rotina',190.00),(37,'2025-02-13','15:15:00',30,4,'Acompanhamento nutricional',140.00),(38,'2025-03-27','09:30:00',47,7,'Quadro alergico',280.00),(39,'2026-10-09','12:15:00',14,8,'Otite',300.00),(40,'2025-03-14','17:45:00',31,2,'Consulta geriatrica',180.00),(41,'2026-09-29','15:00:00',48,3,'Retorno clinico',180.00),(42,'2025-10-29','15:45:00',15,4,'Exame de rotina',220.00),(43,'2026-11-04','11:15:00',32,7,'Dor articular',200.00),(44,'2026-03-18','12:30:00',49,8,'Dor articular',300.00),(45,'2025-01-20','18:45:00',16,2,'Reavaliacao pos-tratamento',160.00),(46,'2025-09-11','17:45:00',33,3,'Otite',190.00),(47,'2026-06-13','17:45:00',50,4,'Dor articular',300.00),(48,'2025-02-23','11:30:00',17,7,'Consulta de rotina',200.00),(49,'2026-08-30','14:45:00',34,8,'Exame de rotina',220.00),(50,'2025-09-05','11:00:00',1,2,'Investigacao parasitaria',220.00),(51,'2025-05-16','18:15:00',18,3,'Retorno clinico',160.00),(52,'2025-03-04','12:15:00',35,4,'Consulta de rotina',250.00),(53,'2026-08-14','10:00:00',2,7,'Problema gastrointestinal',320.00),(54,'2026-03-02','12:30:00',19,8,'Exame de rotina',250.00),(55,'2026-11-01','14:45:00',36,2,'Avaliacao dermatologica',320.00),(56,'2025-01-28','12:00:00',3,3,'Quadro alergico',140.00),(57,'2025-07-21','16:45:00',20,4,'Sintomas respiratorios',320.00),(58,'2025-04-25','10:00:00',37,7,'Investigacao parasitaria',160.00),(59,'2025-09-12','12:15:00',4,8,'Investigacao parasitaria',320.00),(60,'2026-02-21','10:15:00',21,2,'Consulta geriatrica',300.00),(61,'2025-02-03','15:30:00',38,3,'Investigacao parasitaria',140.00),(62,'2026-02-18','12:00:00',5,4,'Consulta de rotina',280.00),(63,'2026-01-15','12:30:00',22,7,'Otite',300.00),(64,'2025-09-01','12:00:00',39,8,'Quadro alergico',320.00),(65,'2026-02-08','11:45:00',6,2,'Otite',220.00),(66,'2026-07-09','08:45:00',23,3,'Retorno clinico',220.00),(67,'2025-05-02','14:15:00',40,4,'Reavaliacao pos-tratamento',280.00),(68,'2026-10-29','18:15:00',7,7,'Avaliacao dermatologica',160.00),(69,'2025-05-31','17:30:00',24,8,'Consulta de rotina',300.00),(70,'2025-10-16','13:30:00',41,2,'Reavaliacao pos-tratamento',220.00),(71,'2026-04-13','17:45:00',8,3,'Reavaliacao pos-tratamento',160.00),(72,'2025-11-05','18:45:00',25,4,'Consulta geriatrica',200.00),(73,'2026-08-04','09:00:00',42,7,'Dor articular',190.00),(74,'2025-07-23','08:15:00',9,8,'Otite',320.00),(75,'2025-07-30','18:45:00',26,2,'Sintomas respiratorios',220.00),(76,'2026-03-08','15:30:00',43,3,'Reavaliacao pos-tratamento',250.00),(77,'2026-03-08','13:00:00',10,4,'Problema gastrointestinal',140.00),(78,'2025-06-29','18:00:00',27,7,'Retorno clinico',300.00),(79,'2026-03-29','13:15:00',44,8,'Check-up preventivo',200.00),(80,'2025-09-12','17:30:00',11,2,'Dor articular',300.00),(81,'2026-06-06','16:15:00',28,3,'Problema gastrointestinal',320.00),(82,'2025-04-08','14:00:00',45,4,'Avaliacao clinica',200.00),(83,'2026-01-25','17:30:00',12,7,'Exame de rotina',200.00),(84,'2026-02-10','18:00:00',29,8,'Reavaliacao pos-tratamento',300.00),(85,'2025-12-29','13:45:00',46,2,'Investigacao parasitaria',300.00),(86,'2025-05-05','17:30:00',13,3,'Check-up preventivo',320.00),(87,'2026-01-02','11:15:00',30,4,'Quadro alergico',200.00),(88,'2026-08-08','17:15:00',47,7,'Retorno clinico',320.00),(89,'2025-05-06','17:00:00',14,8,'Problema gastrointestinal',300.00),(90,'2025-07-05','11:15:00',31,2,'Check-up preventivo',280.00),(91,'2025-12-29','15:30:00',48,3,'Consulta geriatrica',220.00),(92,'2026-10-05','08:30:00',15,4,'Consulta de rotina',220.00),(93,'2026-05-08','10:45:00',32,7,'Avaliacao dermatologica',300.00),(94,'2025-05-14','15:15:00',49,8,'Dor articular',320.00),(95,'2026-05-21','18:30:00',16,2,'Quadro alergico',190.00),(96,'2025-01-20','08:15:00',33,3,'Consulta de rotina',250.00),(97,'2025-06-13','12:30:00',50,4,'Quadro alergico',140.00),(98,'2026-01-16','14:00:00',17,7,'Avaliacao clinica',250.00),(99,'2026-06-19','09:45:00',34,8,'Otite',200.00),(100,'2026-07-12','09:30:00',1,2,'Acompanhamento nutricional',320.00),(101,'2025-02-18','09:15:00',18,3,'Avaliacao dermatologica',200.00),(102,'2026-11-05','13:15:00',35,4,'Avaliacao dermatologica',300.00),(103,'2026-08-29','10:00:00',2,7,'Reavaliacao pos-tratamento',160.00),(104,'2026-04-23','12:30:00',19,8,'Acompanhamento nutricional',220.00),(105,'2025-10-07','14:30:00',36,2,'Consulta de rotina',250.00),(106,'2025-02-12','09:45:00',3,3,'Consulta geriatrica',180.00),(107,'2026-01-26','13:45:00',20,4,'Check-up preventivo',320.00),(108,'2026-03-09','13:45:00',37,7,'Retorno clinico',250.00),(109,'2025-10-25','08:15:00',4,8,'Quadro alergico',190.00),(110,'2025-11-16','16:30:00',21,2,'Quadro alergico',200.00),(111,'2025-10-26','13:30:00',38,3,'Sintomas respiratorios',200.00),(112,'2026-05-11','15:30:00',5,4,'Check-up preventivo',140.00),(113,'2025-03-22','14:15:00',22,7,'Problema gastrointestinal',220.00),(114,'2026-06-28','16:45:00',39,8,'Retorno clinico',320.00),(115,'2025-10-02','13:00:00',6,2,'Avaliacao dermatologica',280.00),(116,'2025-01-12','14:15:00',23,3,'Consulta de rotina',250.00),(117,'2025-11-23','17:15:00',40,4,'Exame de rotina',180.00),(118,'2025-03-21','14:45:00',7,7,'Avaliacao dermatologica',140.00),(119,'2026-05-21','09:15:00',24,8,'Retorno clinico',160.00),(120,'2025-03-01','15:30:00',41,2,'Check-up preventivo',160.00),(121,'2026-01-13','14:45:00',8,3,'Dor articular',220.00),(122,'2025-05-17','08:45:00',25,4,'Quadro alergico',160.00),(123,'2025-05-19','18:30:00',42,7,'Sintomas respiratorios',160.00),(124,'2026-09-01','16:45:00',9,8,'Quadro alergico',280.00),(125,'2026-06-14','15:15:00',26,2,'Investigacao parasitaria',140.00),(126,'2025-03-31','08:00:00',43,3,'Dor articular',300.00),(127,'2025-11-23','13:45:00',10,4,'Investigacao parasitaria',300.00),(128,'2026-07-07','13:15:00',27,7,'Dor articular',160.00),(129,'2025-03-18','12:45:00',44,8,'Consulta de rotina',160.00),(130,'2025-06-18','12:15:00',11,2,'Retorno clinico',160.00),(131,'2026-01-13','16:15:00',28,3,'Check-up preventivo',220.00),(132,'2026-07-03','12:45:00',45,4,'Retorno clinico',190.00),(133,'2025-03-26','17:45:00',12,7,'Avaliacao dermatologica',220.00),(134,'2025-05-18','17:30:00',29,8,'Problema gastrointestinal',250.00),(135,'2026-10-15','12:45:00',46,2,'Investigacao parasitaria',160.00),(136,'2026-02-20','09:00:00',13,3,'Consulta de rotina',140.00),(137,'2026-02-15','16:30:00',30,4,'Acompanhamento nutricional',300.00),(138,'2026-04-01','12:30:00',47,7,'Retorno clinico',180.00),(139,'2025-05-23','16:15:00',14,8,'Reavaliacao pos-tratamento',320.00),(140,'2026-09-19','17:45:00',31,2,'Dor articular',320.00),(141,'2026-11-15','10:00:00',48,3,'Otite',200.00),(142,'2026-01-05','14:30:00',15,4,'Exame de rotina',250.00),(143,'2026-10-02','16:15:00',32,7,'Consulta de rotina',140.00),(144,'2025-03-24','18:30:00',49,8,'Retorno clinico',160.00),(145,'2026-11-05','18:00:00',16,2,'Quadro alergico',280.00),(146,'2026-06-18','17:30:00',33,3,'Dor articular',180.00),(147,'2025-04-03','12:45:00',50,4,'Reavaliacao pos-tratamento',200.00),(148,'2025-01-23','09:30:00',17,7,'Reavaliacao pos-tratamento',140.00),(149,'2025-05-01','15:00:00',34,8,'Avaliacao dermatologica',320.00),(150,'2025-05-13','10:15:00',1,2,'Retorno clinico',180.00),(9997,'2026-11-26','14:30:00',9999,2,'Consulta de rotina',150.00);
/*!40000 ALTER TABLE `consulta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `especie`
--

DROP TABLE IF EXISTS `especie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `especie` (
  `codigo` int(11) NOT NULL AUTO_INCREMENT,
  `nome` varchar(50) NOT NULL,
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `nome` (`nome`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `especie`
--

LOCK TABLES `especie` WRITE;
/*!40000 ALTER TABLE `especie` DISABLE KEYS */;
INSERT INTO `especie` VALUES (1,'Cachorro'),(2,'Gato');
/*!40000 ALTER TABLE `especie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `funcionario`
--

DROP TABLE IF EXISTS `funcionario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `funcionario` (
  `codigo` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `cpf` varchar(14) NOT NULL,
  `telefone` varchar(20) DEFAULT NULL,
  `cargo` varchar(50) NOT NULL,
  `salario` decimal(10,2) NOT NULL,
  `codigo_setor` int(11) NOT NULL,
  `codigo_cargo` int(11) DEFAULT NULL,
  `endereco` varchar(150) DEFAULT NULL,
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `cpf` (`cpf`),
  KEY `codigo_setor` (`codigo_setor`),
  KEY `fk_funcionario_cargo` (`codigo_cargo`),
  CONSTRAINT `fk_funcionario_cargo` FOREIGN KEY (`codigo_cargo`) REFERENCES `cargo` (`codigo`),
  CONSTRAINT `funcionario_ibfk_1` FOREIGN KEY (`codigo_setor`) REFERENCES `setor` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `funcionario`
--

LOCK TABLES `funcionario` WRITE;
/*!40000 ALTER TABLE `funcionario` DISABLE KEYS */;
INSERT INTO `funcionario` VALUES (1,'Ana Souza','111.111.111-11','11999990001','Recepcionista',2200.00,1,1,'Rua das Flores, 125'),(2,'Bruno Lima','222.222.222-22','11999990002','Veterinário',6500.00,2,2,'Rua XV de Novembro, 340'),(3,'Carla Mendes','333.333.333-33','11999990003','Veterinária',7200.00,2,3,'Rua dos Pinheiros, 87'),(4,'Daniel Rocha','444.444.444-44','11999990004','Veterinário',6800.00,2,2,'Avenida Brasil, 560'),(5,'Elaine Alves','555.555.555-55','11999990005','Assistente',2500.00,1,4,'Rua Santa Catarina, 215'),(6,'Felipe Santos','666.666.666-66','11999990006','Administrador',4500.00,3,5,'Rua das Acácias, 430'),(7,'Patricia Neves','777.777.777-77','47999990007','Veterinária',7100.00,2,3,'Rua Sete de Setembro, 178'),(8,'Ricardo Lopes','888.888.888-88','47999990008','Veterinário',6950.00,2,2,'Rua Teste, 100');
/*!40000 ALTER TABLE `funcionario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pagamento`
--

DROP TABLE IF EXISTS `pagamento`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pagamento` (
  `codigo` int(11) NOT NULL,
  `data_pagamento` date NOT NULL,
  `valor` decimal(10,2) NOT NULL,
  `forma_pagamento` varchar(30) NOT NULL,
  `codigo_consulta` int(11) NOT NULL,
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `codigo_consulta` (`codigo_consulta`),
  CONSTRAINT `pagamento_ibfk_1` FOREIGN KEY (`codigo_consulta`) REFERENCES `consulta` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pagamento`
--

LOCK TABLES `pagamento` WRITE;
/*!40000 ALTER TABLE `pagamento` DISABLE KEYS */;
INSERT INTO `pagamento` VALUES (1,'2025-01-15',180.00,'Pix',1),(2,'2025-03-10',220.00,'Cartão',2),(3,'2025-05-05',200.00,'Pix',3),(4,'2025-05-20',250.00,'Cartão',4),(5,'2025-08-12',300.00,'Dinheiro',5),(6,'2025-11-03',180.00,'Pix',6),(7,'2025-11-29',140.00,'Cartão',7),(8,'2026-01-02',200.00,'Transferência',8),(9,'2026-05-26',320.00,'Transferência',9),(10,'2025-12-29',280.00,'Cartão',10),(11,'2025-07-31',220.00,'Dinheiro',13),(12,'2025-01-04',140.00,'Cartão',14),(13,'2026-10-07',220.00,'Dinheiro',15),(14,'2026-06-11',300.00,'Pix',16),(15,'2025-10-24',280.00,'Transferência',17),(16,'2025-08-02',180.00,'Cartão',18),(17,'2025-04-14',220.00,'Pix',19),(18,'2025-06-29',190.00,'Dinheiro',20),(19,'2025-07-27',200.00,'Cartão',21),(20,'2025-10-28',250.00,'Pix',22),(21,'2025-05-30',300.00,'Cartão',23),(22,'2026-08-20',140.00,'Pix',24),(23,'2026-10-05',300.00,'Pix',25),(24,'2026-02-18',220.00,'Transferência',26),(25,'2025-02-10',140.00,'Transferência',27),(26,'2026-08-26',200.00,'Cartão',29),(27,'2026-09-24',180.00,'Transferência',30),(28,'2025-01-13',200.00,'Dinheiro',31),(29,'2026-05-07',180.00,'Pix',32),(30,'2026-02-25',140.00,'Transferência',33),(31,'2025-07-02',250.00,'Dinheiro',34),(32,'2026-03-23',140.00,'Transferência',35),(33,'2025-06-21',190.00,'Cartão',36),(34,'2025-02-16',140.00,'Transferência',37),(35,'2025-03-30',280.00,'Cartão',38),(36,'2026-10-11',300.00,'Pix',39),(37,'2025-03-17',180.00,'Transferência',40),(38,'2026-10-01',180.00,'Cartão',41),(39,'2025-11-01',220.00,'Transferência',42),(40,'2026-03-21',300.00,'Transferência',44),(41,'2025-01-20',160.00,'Dinheiro',45),(42,'2025-02-24',200.00,'Cartão',48),(43,'2026-08-31',220.00,'Transferência',49),(44,'2025-05-19',160.00,'Cartão',51),(45,'2025-03-06',250.00,'Dinheiro',52),(46,'2026-08-17',320.00,'Pix',53),(47,'2026-11-04',320.00,'Cartão',55),(48,'2025-01-28',140.00,'Cartão',56),(49,'2025-07-24',320.00,'Transferência',57),(50,'2025-09-12',320.00,'Pix',59),(51,'2026-02-24',300.00,'Transferência',60),(52,'2025-02-06',140.00,'Pix',61),(53,'2026-02-19',280.00,'Transferência',62),(54,'2026-01-16',300.00,'Dinheiro',63),(55,'2025-09-01',320.00,'Dinheiro',64),(56,'2026-07-10',220.00,'Cartão',66),(57,'2025-05-02',280.00,'Dinheiro',67),(58,'2026-10-29',160.00,'Transferência',68),(59,'2025-10-16',220.00,'Transferência',70),(60,'2026-04-13',160.00,'Pix',71),(61,'2025-11-08',200.00,'Cartão',72),(62,'2025-08-01',220.00,'Transferência',75),(63,'2026-03-10',250.00,'Cartão',76),(64,'2026-03-09',140.00,'Transferência',77),(65,'2025-07-01',300.00,'Dinheiro',78),(66,'2026-03-30',200.00,'Transferência',79),(67,'2026-06-09',320.00,'Transferência',81),(68,'2025-04-11',200.00,'Pix',82),(69,'2026-01-27',200.00,'Pix',83),(70,'2025-05-07',320.00,'Dinheiro',86),(71,'2026-01-04',200.00,'Cartão',87),(72,'2026-08-08',320.00,'Dinheiro',88),(73,'2025-05-09',300.00,'Cartão',89),(74,'2025-07-08',280.00,'Transferência',90),(75,'2025-12-29',220.00,'Pix',91),(76,'2026-10-07',220.00,'Cartão',92),(77,'2026-05-09',300.00,'Transferência',93),(78,'2025-05-15',320.00,'Pix',94),(79,'2025-01-22',250.00,'Dinheiro',96),(80,'2025-06-15',140.00,'Cartão',97),(81,'2026-01-18',250.00,'Dinheiro',98),(82,'2026-06-21',200.00,'Transferência',99),(83,'2026-07-15',320.00,'Dinheiro',100),(84,'2025-02-20',200.00,'Transferência',101),(85,'2026-11-08',300.00,'Dinheiro',102),(86,'2026-08-29',160.00,'Dinheiro',103),(87,'2025-02-14',180.00,'Transferência',106),(88,'2026-01-28',320.00,'Cartão',107),(89,'2026-03-11',250.00,'Transferência',108),(90,'2025-10-28',190.00,'Transferência',109),(91,'2026-05-11',140.00,'Transferência',112),(92,'2025-03-25',220.00,'Pix',113),(93,'2026-07-01',320.00,'Dinheiro',114),(94,'2025-10-04',280.00,'Dinheiro',115),(95,'2025-01-14',250.00,'Pix',116),(96,'2025-11-23',180.00,'Pix',117),(97,'2025-03-02',160.00,'Transferência',120),(98,'2026-01-16',220.00,'Transferência',121),(99,'2026-09-04',280.00,'Cartão',124),(100,'2026-06-15',140.00,'Dinheiro',125),(101,'2025-03-31',300.00,'Transferência',126),(102,'2025-11-24',300.00,'Dinheiro',127),(103,'2026-07-08',160.00,'Dinheiro',128),(104,'2025-03-21',160.00,'Transferência',129),(105,'2026-07-04',190.00,'Transferência',132),(106,'2025-05-21',250.00,'Dinheiro',134),(107,'2026-10-16',160.00,'Cartão',135),(108,'2026-02-22',140.00,'Transferência',136),(109,'2025-05-23',320.00,'Cartão',139),(110,'2026-09-19',320.00,'Pix',140),(112,'2026-01-06',250.00,'Transferência',142),(113,'2026-10-02',140.00,'Pix',143),(114,'2025-03-26',160.00,'Cartão',144),(115,'2026-11-08',280.00,'Cartão',145),(116,'2026-06-20',180.00,'Transferência',146),(117,'2025-04-03',200.00,'Pix',147),(118,'2025-01-26',140.00,'Transferência',148),(119,'2025-05-01',320.00,'Cartão',149),(120,'2025-05-15',180.00,'Dinheiro',150),(9997,'2026-11-26',310.00,'Pix',9997);
/*!40000 ALTER TABLE `pagamento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `procedimento`
--

DROP TABLE IF EXISTS `procedimento`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `procedimento` (
  `codigo` int(11) NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  `descricao` varchar(255) DEFAULT NULL,
  `valor_padrao` decimal(10,2) NOT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `procedimento`
--

LOCK TABLES `procedimento` WRITE;
/*!40000 ALTER TABLE `procedimento` DISABLE KEYS */;
INSERT INTO `procedimento` VALUES (1,'Hemograma','Exame laboratorial de sangue',90.00),(2,'Ultrassonografia abdominal','Exame de imagem abdominal',180.00),(3,'Exame de urina','Análise laboratorial de urina',70.00),(4,'Exame dermatológico','Avaliação de problemas de pele',110.00),(5,'Limpeza dentária','Procedimento de higiene bucal',250.00),(6,'Curativo','Tratamento de ferimentos',60.00),(7,'Exame de fezes','Análise parasitológica',65.00),(8,'Administração de medicamento','Aplicação de medicamento prescrito',45.00),(9,'Exame de sangue','Exame de sangue completo',80.00);
/*!40000 ALTER TABLE `procedimento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `procedimento_realizado`
--

DROP TABLE IF EXISTS `procedimento_realizado`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `procedimento_realizado` (
  `codigo` int(11) NOT NULL AUTO_INCREMENT,
  `codigo_consulta` int(11) NOT NULL,
  `codigo_procedimento` int(11) NOT NULL,
  `quantidade` int(11) NOT NULL DEFAULT 1,
  `valor_unitario` decimal(10,2) NOT NULL,
  `observacao` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `codigo_consulta` (`codigo_consulta`,`codigo_procedimento`),
  KEY `codigo_procedimento` (`codigo_procedimento`),
  CONSTRAINT `procedimento_realizado_ibfk_1` FOREIGN KEY (`codigo_consulta`) REFERENCES `consulta` (`codigo`),
  CONSTRAINT `procedimento_realizado_ibfk_2` FOREIGN KEY (`codigo_procedimento`) REFERENCES `procedimento` (`codigo`),
  CONSTRAINT `CONSTRAINT_1` CHECK (`quantidade` > 0),
  CONSTRAINT `CONSTRAINT_2` CHECK (`valor_unitario` >= 0)
) ENGINE=InnoDB AUTO_INCREMENT=9998 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `procedimento_realizado`
--

LOCK TABLES `procedimento_realizado` WRITE;
/*!40000 ALTER TABLE `procedimento_realizado` DISABLE KEYS */;
INSERT INTO `procedimento_realizado` VALUES (1,1,1,1,90.00,'Exame preventivo'),(2,2,4,1,110.00,'Avaliação dermatológica'),(3,2,8,1,45.00,'Medicação prescrita'),(4,3,1,1,90.00,'Exames de rotina'),(5,4,3,1,70.00,'Análise de urina'),(6,4,2,1,180.00,'Avaliação abdominal'),(7,5,7,1,65.00,'Investigação gastrointestinal'),(8,5,2,1,180.00,'Ultrassom abdominal'),(9,5,8,1,45.00,'Medicação prescrita'),(10,6,1,1,90.00,'Exame preventivo'),(11,126,8,2,45.00,'Retorno programado'),(12,109,6,1,60.00,'Exame solicitado pelo veterinario'),(13,9,8,1,45.00,'Procedimento preventivo'),(14,60,3,1,70.00,'Acompanhamento do paciente'),(15,82,4,1,110.00,'Exame solicitado pelo veterinario'),(16,132,5,1,250.00,'Procedimento preventivo'),(17,135,1,1,90.00,'Acompanhamento do paciente'),(18,48,2,1,180.00,'Procedimento preventivo'),(19,89,3,1,70.00,'Exame solicitado pelo veterinario'),(20,29,2,1,180.00,'Procedimento preventivo'),(21,122,3,1,70.00,'Avaliacao complementar'),(22,131,8,1,45.00,'Acompanhamento do paciente'),(23,23,8,1,45.00,'Acompanhamento do paciente'),(24,81,8,1,45.00,'Procedimento ambulatorial'),(25,143,4,1,110.00,'Procedimento preventivo'),(26,68,3,1,70.00,'Exame solicitado pelo veterinario'),(27,45,4,1,110.00,'Acompanhamento do paciente'),(28,114,5,2,250.00,'Exame solicitado pelo veterinario'),(29,13,3,1,70.00,'Procedimento ambulatorial'),(30,109,7,1,65.00,'Acompanhamento do paciente'),(31,104,3,1,70.00,'Acompanhamento do paciente'),(32,71,2,1,180.00,'Acompanhamento do paciente'),(33,84,8,1,45.00,'Retorno programado'),(34,146,1,1,90.00,'Retorno programado'),(35,111,4,1,110.00,'Exame solicitado pelo veterinario'),(36,18,3,1,70.00,'Exame solicitado pelo veterinario'),(37,120,2,1,180.00,'Procedimento preventivo'),(38,49,6,1,60.00,'Procedimento ambulatorial'),(39,109,1,1,90.00,'Retorno programado'),(40,87,8,1,45.00,'Acompanhamento do paciente'),(41,53,4,1,110.00,'Procedimento ambulatorial'),(42,11,7,1,65.00,'Procedimento ambulatorial'),(43,27,3,1,70.00,'Acompanhamento do paciente'),(44,38,7,1,65.00,'Exame solicitado pelo veterinario'),(45,9,7,2,65.00,'Procedimento ambulatorial'),(46,122,7,1,65.00,'Avaliacao complementar'),(47,9,5,1,250.00,'Exame solicitado pelo veterinario'),(48,144,7,1,65.00,'Avaliacao complementar'),(49,67,7,1,65.00,'Avaliacao complementar'),(50,122,4,1,110.00,'Procedimento preventivo'),(51,27,5,1,250.00,'Retorno programado'),(52,137,4,1,110.00,'Acompanhamento do paciente'),(53,34,4,1,110.00,'Retorno programado'),(54,125,3,1,70.00,'Exame solicitado pelo veterinario'),(55,31,6,1,60.00,'Retorno programado'),(56,65,6,1,60.00,'Avaliacao complementar'),(57,21,4,1,110.00,'Avaliacao complementar'),(58,117,7,1,65.00,'Acompanhamento do paciente'),(59,28,7,1,65.00,'Exame solicitado pelo veterinario'),(60,74,2,1,180.00,'Avaliacao complementar'),(61,47,6,1,60.00,'Avaliacao complementar'),(62,42,4,2,110.00,'Acompanhamento do paciente'),(63,105,8,1,45.00,'Exame solicitado pelo veterinario'),(64,124,3,1,70.00,'Acompanhamento do paciente'),(65,120,4,1,110.00,'Procedimento ambulatorial'),(66,32,5,1,250.00,'Acompanhamento do paciente'),(67,18,4,1,110.00,'Procedimento ambulatorial'),(68,20,3,1,70.00,'Procedimento ambulatorial'),(69,119,3,1,70.00,'Procedimento ambulatorial'),(70,98,1,1,90.00,'Procedimento ambulatorial'),(71,88,4,1,110.00,'Exame solicitado pelo veterinario'),(72,86,1,1,90.00,'Retorno programado'),(73,55,7,1,65.00,'Retorno programado'),(74,75,1,1,90.00,'Procedimento preventivo'),(75,29,8,1,45.00,'Acompanhamento do paciente'),(76,145,1,1,90.00,'Acompanhamento do paciente'),(77,91,1,1,90.00,'Exame solicitado pelo veterinario'),(78,27,8,1,45.00,'Retorno programado'),(79,31,8,2,45.00,'Exame solicitado pelo veterinario'),(80,39,5,1,250.00,'Procedimento preventivo'),(81,134,4,1,110.00,'Retorno programado'),(82,114,1,1,90.00,'Acompanhamento do paciente'),(83,117,5,1,250.00,'Acompanhamento do paciente'),(84,137,8,1,45.00,'Acompanhamento do paciente'),(85,78,3,1,70.00,'Acompanhamento do paciente'),(86,33,2,1,180.00,'Procedimento ambulatorial'),(87,86,7,1,65.00,'Retorno programado'),(88,78,5,1,250.00,'Acompanhamento do paciente'),(89,112,4,1,110.00,'Exame solicitado pelo veterinario'),(90,45,5,1,250.00,'Retorno programado'),(91,31,1,1,90.00,'Retorno programado'),(92,131,4,1,110.00,'Procedimento ambulatorial'),(93,149,7,1,65.00,'Retorno programado'),(94,58,8,1,45.00,'Avaliacao complementar'),(95,110,6,1,60.00,'Acompanhamento do paciente'),(96,116,3,2,70.00,'Retorno programado'),(97,49,2,1,180.00,'Retorno programado'),(98,149,6,1,60.00,'Procedimento preventivo'),(99,115,2,1,180.00,'Retorno programado'),(100,145,5,1,250.00,'Procedimento preventivo'),(9997,9997,9,2,80.00,'Exames realizados durante a consulta');
/*!40000 ALTER TABLE `procedimento_realizado` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `raca`
--

DROP TABLE IF EXISTS `raca`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `raca` (
  `codigo` int(11) NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  `codigo_especie` int(11) NOT NULL,
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `uq_raca_especie` (`codigo_especie`,`nome`),
  UNIQUE KEY `uq_raca_codigo_especie` (`codigo`,`codigo_especie`),
  CONSTRAINT `fk_raca_especie` FOREIGN KEY (`codigo_especie`) REFERENCES `especie` (`codigo`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `raca`
--

LOCK TABLES `raca` WRITE;
/*!40000 ALTER TABLE `raca` DISABLE KEYS */;
INSERT INTO `raca` VALUES (11,'Beagle',1),(9,'Border Collie',1),(1,'Golden Retriever',1),(2,'Labrador',1),(5,'Poodle',1),(6,'Shih-tzu',1),(10,'Spitz Alemão',1),(14,'SRD',1),(13,'Vira-lata',1),(7,'Angorá',2),(12,'Maine Coon',2),(4,'Persa',2),(3,'Siamês',2),(8,'Vira-lata',2);
/*!40000 ALTER TABLE `raca` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `setor`
--

DROP TABLE IF EXISTS `setor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `setor` (
  `codigo` int(11) NOT NULL,
  `nome` varchar(50) NOT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `setor`
--

LOCK TABLES `setor` WRITE;
/*!40000 ALTER TABLE `setor` DISABLE KEYS */;
INSERT INTO `setor` VALUES (1,'Atendimento'),(2,'Veterinário'),(3,'Administrativo');
/*!40000 ALTER TABLE `setor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vacina`
--

DROP TABLE IF EXISTS `vacina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vacina` (
  `codigo` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `fabricante` varchar(100) DEFAULT NULL,
  `valor` decimal(10,2) NOT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vacina`
--

LOCK TABLES `vacina` WRITE;
/*!40000 ALTER TABLE `vacina` DISABLE KEYS */;
INSERT INTO `vacina` VALUES (1,'V8','Zoetis',90.00),(2,'V10','MSD',110.00),(3,'Antirrábica','Boehringer',70.00),(4,'Giárdia','Zoetis',80.00);
/*!40000 ALTER TABLE `vacina` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-01 23:32:31
