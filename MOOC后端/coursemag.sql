CREATE DATABASE  IF NOT EXISTS `coursemag` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `coursemag`;
-- MySQL dump 10.13  Distrib 8.0.38, for Win64 (x86_64)
--
-- Host: localhost    Database: coursemag
-- ------------------------------------------------------
-- Server version	8.0.39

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
-- Table structure for table `courses`
--

DROP TABLE IF EXISTS `courses`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `courses` (
  `CourseID` int NOT NULL AUTO_INCREMENT,
  `CreateTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `LastUpdated` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`CourseID`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `courses`
--

LOCK TABLES `courses` WRITE;
/*!40000 ALTER TABLE `courses` DISABLE KEYS */;
INSERT INTO `courses` VALUES (1,'2025-01-18 09:26:19','2025-01-18 09:26:19'),(2,'2025-01-18 09:36:16','2025-01-18 09:36:16'),(3,'2025-01-18 10:29:00','2025-01-18 10:29:00'),(4,'2025-01-18 10:29:08','2025-01-18 10:29:08'),(6,'2025-01-18 10:33:15','2025-01-18 10:33:15'),(7,'2025-01-18 10:39:02','2025-01-18 10:39:02'),(8,'2025-01-18 10:44:35','2025-01-18 10:44:35'),(9,'2025-01-18 10:44:50','2025-01-18 10:44:50'),(10,'2025-01-19 09:50:40','2025-01-19 09:50:40'),(11,'2025-01-19 14:17:01','2025-01-19 14:17:01'),(12,'2025-01-19 14:19:26','2025-01-19 14:19:26'),(13,'2025-01-19 14:47:58','2025-01-19 14:47:58'),(14,'2025-01-19 15:22:21','2025-01-19 15:22:21'),(15,'2025-01-19 15:24:59','2025-01-19 15:24:59'),(16,'2025-05-14 12:26:20','2025-05-14 12:26:20'),(17,'2025-05-14 12:26:54','2025-05-14 12:26:54'),(18,'2025-05-14 12:32:49','2025-05-14 12:32:49'),(19,'2025-05-20 16:01:17','2025-05-20 16:01:17'),(20,'2025-06-10 03:31:36','2025-06-10 03:31:36'),(21,'2025-06-10 03:33:29','2025-06-10 03:33:29'),(22,'2025-06-12 06:13:40','2025-06-12 06:13:40');
/*!40000 ALTER TABLE `courses` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `courses_version`
--

DROP TABLE IF EXISTS `courses_version`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `courses_version` (
  `CourseVersionID` int NOT NULL AUTO_INCREMENT,
  `CourseID` int NOT NULL,
  `VersionNumber` int NOT NULL,
  `Published_Status` varchar(255) NOT NULL,
  `CourseName` varchar(255) NOT NULL,
  `CourseCode` varchar(50) NOT NULL,
  `LearningObjective` text,
  `CourseOverview` text,
  `SubjectCategoryID` int DEFAULT NULL,
  `TeacherUserID` int NOT NULL,
  `TeacherName` varchar(255) NOT NULL,
  `Prerequisites` text,
  `ReferenceInfo` text,
  `Course_Publish_Year` int DEFAULT NULL,
  `CreateTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `LastUpdated` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `CoursesPictureFileID` int DEFAULT NULL,
  `IsDeleted` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`CourseVersionID`),
  KEY `CourseID` (`CourseID`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `courses_version`
--

LOCK TABLES `courses_version` WRITE;
/*!40000 ALTER TABLE `courses_version` DISABLE KEYS */;
INSERT INTO `courses_version` VALUES (2,2,1,'NOT_PUBLISHED','噶尔','3个人',NULL,NULL,NULL,10,'示例用户',NULL,NULL,NULL,'2025-01-18 09:36:16','2025-01-18 09:36:16',NULL,1),(3,3,1,'NOT_PUBLISHED','观看热啊隔热','俯卧位',NULL,NULL,NULL,10,'示例用户',NULL,NULL,NULL,'2025-01-18 10:29:00','2025-01-18 10:29:00',NULL,1),(4,4,1,'NOT_PUBLISHED','观看热啊隔热','俯卧位供热二哥',NULL,NULL,NULL,10,'示例用户',NULL,NULL,NULL,'2025-01-18 10:29:08','2025-01-18 10:29:08',NULL,1),(5,5,1,'PUBLISHED','认知神经科学','cogn1444','（1）理解认知神经科学的概念\n（2）学习相关实验技巧和计算建模方法','学习认知神经科学的基本概念，了解前沿动向',50,10,'示例用户','认知心理学；神经科学','《认知神经科学》第五版，作者，加尔扎加，2019年',NULL,'2025-01-18 10:31:38','2025-01-18 10:31:38',NULL,0),(6,6,1,'REVIEWING','离散数学','MATH1024','学会离散数学的基本内容','教授离散数学',41,10,'示例用户','无','《离散数学》第9版 张海生',NULL,'2025-01-18 10:33:15','2025-01-18 10:33:15',NULL,0),(7,7,1,'PUBLISHED','医药基础知识','CORD0045','学习目标是要学生掌握基础的医药知识','这门课程讲解医药的基础知识',53,10,'示例用户','高中化学','《药理学》第7版',NULL,'2025-01-18 10:39:02','2025-01-18 10:39:02',NULL,0),(8,8,1,'NOT_PUBLISHED','塔尔及','个人会',NULL,NULL,NULL,10,'示例用户',NULL,NULL,NULL,'2025-01-18 10:44:35','2025-01-18 10:44:35',NULL,1),(9,9,1,'NOT_PUBLISHED','阿尔戈','为嘎嘎',NULL,NULL,4,10,'示例用户',NULL,NULL,NULL,'2025-01-18 10:44:50','2025-01-18 10:44:50',NULL,1),(10,10,1,'PUBLISHED','计算机理论基础','COMP0019',NULL,NULL,18,13,'示例用户',NULL,NULL,NULL,'2025-01-19 09:50:40','2025-01-19 09:50:40',NULL,0),(12,12,1,'PUBLISHED','软件设计和体系结构','SOFT3245','学会这一课程','软件设计和体系结构',19,10,'示例用户','软件工程导论','《软件设计和体系结构》第2版 秦航主编',NULL,'2025-01-19 14:19:26','2025-01-19 14:19:26',NULL,0),(13,13,1,'PUBLISHED','计算机体系结构','COMP3512',NULL,NULL,18,10,'示例用户',NULL,NULL,NULL,'2025-01-19 14:47:58','2025-01-19 14:47:58',NULL,0),(14,14,1,'NOT_PUBLISHED','g','g',NULL,NULL,NULL,13,'示例用户',NULL,NULL,NULL,'2025-01-19 15:22:21','2025-01-19 15:22:21',NULL,1),(16,16,1,'OFFSHLVE','hsA B','GSERH44',NULL,NULL,NULL,10,'示例用户',NULL,NULL,NULL,'2025-05-14 12:26:21','2025-05-14 12:26:21',NULL,1),(17,17,1,'NOT_PUBLISHED','物理学','个人户43',NULL,NULL,6,10,'示例用户',NULL,NULL,NULL,'2025-05-14 12:26:54','2025-05-14 12:26:54',NULL,1),(18,18,1,'NOT_PUBLISHED','jiserk','grtdijk2',NULL,NULL,43,10,'示例用户',NULL,NULL,NULL,'2025-05-14 12:32:49','2025-05-14 12:32:49',NULL,1),(19,19,1,'PUBLISHED','计算发育神经科学及心理学','COMP9122',NULL,NULL,50,10,'示例用户',NULL,NULL,NULL,'2025-05-20 16:01:18','2025-05-20 16:01:18',NULL,0),(24,5,2,'NOT_PUBLISHED','认知神经科学','cogn1444','（1）理解认知神经科学的概念\n（2）学习相关实验技巧和计算建模方法','学习认知神经科学的基本概念，了解前沿动向',50,10,'示例用户','认知心理学；神经科学','《认知神经科学》第五版，作者，加尔扎加，2019年',NULL,'2025-01-18 10:31:38','2025-01-18 10:31:38',NULL,0),(25,12,2,'PUBLISHED','软件设计和体系结构','SOFT3245','学会这一课程','软件设计和体系结构',19,10,'示例用户','软件工程导论','《软件设计和体系结构》第2版 秦航主编',NULL,'2025-01-19 14:19:26','2025-01-19 14:19:26',NULL,0),(26,12,3,'NOT_PUBLISHED','软件设计和体系结构','SOFT3245','学会这一课程','软件设计和体系结构',19,10,'示例用户','软件工程导论','《软件设计和体系结构》第2版 秦航主编',NULL,'2025-01-19 14:19:26','2025-01-19 14:19:26',NULL,0),(27,20,0,'OFFSHLVE','普通生物学','BIOL0012',NULL,NULL,41,10,'示例用户',NULL,NULL,NULL,'2025-06-10 03:31:36','2025-06-10 03:31:36',NULL,1),(28,21,1,'NOT_PASS','普通生物学','BIOL0012','学习基础生物学知识','学习基础生物学知识',41,10,'示例用户','高中生物','陈阅增普通生物学第4版',NULL,'2025-06-10 03:33:29','2025-06-10 03:33:29',NULL,0),(29,22,1,'NOT_PUBLISHED','医药基础课程','MED0112',NULL,NULL,53,10,'示例用户',NULL,NULL,NULL,'2025-06-12 06:13:40','2025-06-12 06:13:40',NULL,0);
/*!40000 ALTER TABLE `courses_version` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `courseware`
--

DROP TABLE IF EXISTS `courseware`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `courseware` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(255) NOT NULL,
  `related_entity_id` int DEFAULT NULL,
  `title` varchar(255) NOT NULL,
  `description` text,
  `content` longtext COMMENT '富文本内容（HTML 格式）',
  `file_id` int DEFAULT NULL,
  `file_size` bigint DEFAULT NULL COMMENT '课件文件大小，单位是字节、KB、MB等',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=93 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `courseware`
--

LOCK TABLES `courseware` WRITE;
/*!40000 ALTER TABLE `courseware` DISABLE KEYS */;
INSERT INTO `courseware` VALUES (54,'RichText',NULL,'认知神经科学','反而会','',NULL,NULL,'2025-05-17 20:23:51','2025-05-17 20:23:51'),(59,'PDF',NULL,'引论','关于神经系统的功能和结构的引述','',81,15957756,'2025-05-21 16:50:45','2025-05-24 20:30:25'),(60,'RichText',NULL,'脑研究简史','本节探讨脑研究的简要历史','<p><font color=\"#1c487f\">关于脑的研究，已经由几百年的历史，比如说sergrjgrhersthrrrrrrrrrrrrrrrrrrrrrrrrrsmjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjersjgjusfd</font></p><p><font color=\"#1c487f\">rgfsiherresgkdfhogsiergfdsohre</font></p><h1><b>2025-2-4 关于软件的重要性和必要性</b><b></b></h1><p>即使未来出现了较成熟的神经形态和生物启发型硬件平台，从长远来看，相关的软件体系仍然会是意识工程的核心。下面从几个方面解释这一观点：</p><p><!--[if-->1.&nbsp;<!--[endif]--></p><p><b>核心算法与认知模型的不可替代性</b></p><p><!--[if-->2.&nbsp;<!--[endif]--></p><p><!--[if-->1.&nbsp;<!--[endif]--><b>软件定义智能</b>：意识工程核心在于如何模拟和实现复杂的认知、情感、自我意识等功能。无论底层硬件如何进化，这些高级功能仍然依赖于相应的算法、模型和数据处理流程，而这些都必须以软件的形式表达、开发和更新。</p><p><!--[if-->2.&nbsp;<!--[endif]--><b>认知架构与系统整合</b>：现有的认知架构（如ACT-R、SOAR、LIDA等）以及近年来兴起的基于深度学习、强化学习和自监督学习的模型，都是在软件层面实现对意识、注意力和决策过程的建模。硬件只为这些模型提供执行平台，而模型本身以及它们的调控、适应和演化机制依然属于软件范畴。</p><p><!--[if-->3.&nbsp;<!--[endif]--></p><p><b>硬件与软件的协同演进</b></p><p><!--[if-->4.&nbsp;<!--[endif]--></p><p><!--[if-->1.&nbsp;<!--[endif]--><b>软硬件分工明确</b>：即使新型硬件（如神经形态计算芯片或生物启发型处理器）能够提供更高的能效和计算并行性，它们主要解决的是硬件执行效率、功耗、实时性等问题。如何将这些硬件能力转化为符合人类认知和意识特征的系统，仍需要在软件层面进行设计、调度和优化。</p><p><b>抽象与模块化设计</b>：现代计算系统通常采用分层架构，硬件负责底层计算，而软件则负责抽象、逻辑、决策和交互。意识工程中的核心任务——例如感知整合、高层语义处理、情感表达以及元认知调控——本质上都是软件问题。即使硬件更接近生物神经结构，如何</p><p>从21世纪，</p><ul class=\"w-e-todo\"><li><span contenteditable=\"false\"><input type=\"checkbox\"/></span>如果说</li></ul><p><span contenteditable=\"false\"><input type=\"checkbox\"/></span>哥虽然扣货款</p><p>二狗、</p><p><span style=\"background-color: rgb(139, 170, 74);\">十个人</span></p><p>?<span style=\"background-color: rgb(139, 170, 74);\"></span></p><pre><code class=\"Python\"><span class=\"hljs-keyword\">def</span> <span class=\"hljs-title function_\">wo</span>(<span class=\"hljs-params\">rge</span>):\ngjeirsh \nagmerk</code></pre>',NULL,NULL,'2025-05-22 18:43:31','2025-05-24 21:27:33'),(61,'VIDEO',NULL,'summary_video','；咯扣金币','',78,145626016,'2025-05-23 15:39:21','2025-05-24 19:25:47'),(66,'RichText',NULL,'认知神经科学','反而会','<p>这是认知神经科学的第一节</p>',NULL,NULL,'2025-06-05 12:43:25','2025-06-11 22:13:39'),(68,'RichText',NULL,'脑研究简史','本节探讨脑研究的简要历史','<p><font color=\"#1c487f\">关于脑的研究，已经由几百年的历史，比如说</font></p><h1><b>2025-2-4 关于软件的重要性和必要性</b><b></b></h1><p>即使未来出现了较成熟的神经形态和生物启发型硬件平台，从长远来看，相关的软件体系仍然会是意识工程的核心。下面从几个方面解释这一观点：</p><p><!--[if-->1.&nbsp;<!--[endif]--></p><p><b>核心算法与认知模型的不可替代性</b></p><p><!--[if-->2.&nbsp;<!--[endif]--></p><p><!--[if-->1.&nbsp;<!--[endif]--><b>软件定义智能</b>：意识工程核心在于如何模拟和实现复杂的认知、情感、自我意识等功能。无论底层硬件如何进化，这些高级功能仍然依赖于相应的算法、模型和数据处理流程，而这些都必须以软件的形式表达、开发和更新。</p><p><!--[if-->2.&nbsp;<!--[endif]--><b>认知架构与系统整合</b>：现有的认知架构（如ACT-R、SOAR、LIDA等）以及近年来兴起的基于深度学习、强化学习和自监督学习的模型，都是在软件层面实现对意识、注意力和决策过程的建模。硬件只为这些模型提供执行平台，而模型本身以及它们的调控、适应和演化机制依然属于软件范畴。</p><p><!--[if-->3.&nbsp;<!--[endif]--></p><p><b>硬件与软件的协同演进</b></p><p><!--[if-->4.&nbsp;<!--[endif]--></p><p><!--[if-->1.&nbsp;<!--[endif]--><b>软硬件分工明确</b>：即使新型硬件（如神经形态计算芯片或生物启发型处理器）能够提供更高的能效和计算并行性，它们主要解决的是硬件执行效率、功耗、实时性等问题。如何将这些硬件能力转化为符合人类认知和意识特征的系统，仍需要在软件层面进行设计、调度和优化。</p><p><b>抽象与模块化设计</b>：现代计算系统通常采用分层架构，硬件负责底层计算，而软件则负责抽象、逻辑、决策和交互。意识工程中的核心任务——例如感知整合、高层语义处理、情感表达以及元认知调控——本质上都是软件问题。即使硬件更接近生物神经结构，如何</p><p>从21世纪，</p><p>测试</p><p><span contenteditable=\"false\"><input type=\"checkbox\"/></span>测试</p><p><br/></p><p>?<span style=\"background-color: rgb(139, 170, 74);\"></span></p><pre><code class=\"Python\"><span class=\"hljs-keyword\">def</span> <span class=\"hljs-title function_\">wo</span>(<span class=\"hljs-params\">rge</span>):\ngjeirsh \nagmerk</code></pre>',NULL,NULL,'2025-06-05 12:43:25','2025-06-11 22:14:41'),(70,'RichText',NULL,'心理学课程','这是心理学的课程之一','<hr/><p>test</p><hr/><table border=\"0\" width=\"100%\" cellpadding=\"0\" cellspacing=\"0\"><tbody><tr><th></th><th>1890年代</th><th></th><th></th><th></th></tr><tr><td></td><td>詹姆斯 意识流</td><td></td><td></td><td></td></tr><tr><td></td><td></td><td></td><td></td><td></td></tr><tr><td></td><td></td><td></td><td></td><td></td></tr><tr><td></td><td></td><td></td><td></td><td></td></tr></tbody></table>',NULL,NULL,'2025-06-09 07:37:05','2025-06-11 22:15:50'),(75,'AUDIO',NULL,'test','','',88,18852337,'2025-06-09 13:29:04','2025-06-09 13:29:04'),(76,'PPT',NULL,'test_ppt','','',89,29284,'2025-06-09 13:29:49','2025-06-09 13:29:49'),(78,'AUDIO',NULL,'test','','',88,18852337,'2025-06-09 13:48:20','2025-06-09 13:48:20'),(79,'PPT',NULL,'test_ppt','','',89,29284,'2025-06-09 13:48:20','2025-06-09 13:48:20'),(80,'RichText',NULL,'按照调节体温能力的不同动物可以分为3类','简要描述','<p>动物的水平</p><p><br/></p><p>人类的体温</p><p><br/></p><p><br/></p><p><br/></p><p><br/></p>',NULL,NULL,'2025-06-10 11:43:04','2025-06-10 11:47:52'),(81,'RichText',NULL,'恒温动物通过调节供热与散热来维持稳定的体温','','<p>我们可以用如下代码表示恒温动物的散热方程</p><pre><code class=\"Python\"><span class=\"hljs-keyword\">for</span> animals <span class=\"hljs-keyword\">in</span> animal_List:\n   animals<span class=\"hljs-selector-class\">.temperature</span><span class=\"hljs-selector-class\">.heating_curves</span> = Beysian<span class=\"hljs-selector-class\">.estimate</span>(animals.inner_system)</code></pre>',NULL,NULL,'2025-06-10 11:43:39','2025-06-10 11:49:31'),(82,'VIDEO',NULL,'发热是一种病理反应','','',93,1462657,'2025-06-10 11:44:25','2025-06-10 11:44:25'),(90,'PPT',NULL,'测试','','',102,29799,'2025-06-11 14:41:14','2025-06-11 14:41:14'),(91,'PDF',NULL,'课程教材','','',103,3029563,'2025-06-12 13:42:36','2025-06-12 13:42:36'),(92,'RichText',NULL,'感冒、发热与基础用药逻辑','','<p data-we-empty-p=\"\" style=\"text-align:center;\">中医的历史</p>',NULL,NULL,'2025-06-12 14:15:53','2025-06-12 14:16:45');
/*!40000 ALTER TABLE `courseware` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `courseware_index`
--

DROP TABLE IF EXISTS `courseware_index`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `courseware_index` (
  `id` int NOT NULL AUTO_INCREMENT,
  `course_version_id` int NOT NULL,
  `chapter_level1` int NOT NULL,
  `chapter_level2` int DEFAULT NULL,
  `chapter_level3` int DEFAULT NULL,
  `chapter_level4` int DEFAULT NULL,
  `courseware_id` int NOT NULL,
  `at_level` int DEFAULT '4',
  `is_courseware` tinyint(1) NOT NULL DEFAULT '0',
  `title` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_course_id` (`course_version_id`),
  KEY `idx_courseware_id` (`courseware_id`)
) ENGINE=InnoDB AUTO_INCREMENT=453 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `courseware_index`
--

LOCK TABLES `courseware_index` WRITE;
/*!40000 ALTER TABLE `courseware_index` DISABLE KEYS */;
INSERT INTO `courseware_index` VALUES (50,5,1,NULL,NULL,NULL,0,1,0,'认知神经科学简史'),(76,5,3,NULL,NULL,NULL,0,1,0,'认知神经科学的方法论'),(77,5,2,NULL,NULL,NULL,0,1,0,'神经系统的功能和结构'),(88,12,1,1,NULL,NULL,0,2,0,'软件'),(89,12,1,NULL,NULL,NULL,0,1,0,'引言'),(90,12,1,2,NULL,NULL,0,2,0,'软件工程'),(91,12,4,NULL,NULL,NULL,0,1,0,'软件设计过程'),(92,12,3,NULL,NULL,NULL,0,1,0,'软件体系结构建模和UML'),(94,12,4,1,NULL,NULL,0,2,0,''),(96,12,3,1,NULL,NULL,0,2,0,'软件体系结构建模概述'),(97,12,3,2,NULL,NULL,0,2,0,'基于软件体系结构的开发'),(98,12,3,3,NULL,NULL,0,2,0,'UML概述'),(99,13,1,1,NULL,NULL,0,2,0,'示例节名'),(100,13,1,NULL,NULL,NULL,0,1,0,'示例章名'),(101,12,6,NULL,NULL,NULL,0,1,0,''),(102,12,5,NULL,NULL,NULL,0,1,0,''),(103,12,2,NULL,NULL,NULL,0,1,0,''),(133,5,1,1,NULL,NULL,0,2,0,'引论'),(225,5,1,2,NULL,NULL,0,2,0,'历史上的看法'),(226,5,1,3,NULL,NULL,0,2,0,'脑研究简史'),(227,5,1,2,1,NULL,54,3,1,'认知神经科学'),(228,6,1,NULL,NULL,NULL,0,1,0,'示例章名'),(229,6,1,1,NULL,NULL,0,2,0,'示例节名'),(230,19,1,1,NULL,NULL,0,2,0,'示例节名'),(231,19,1,NULL,NULL,NULL,0,1,0,'示例章名'),(232,5,5,NULL,NULL,NULL,0,1,0,''),(233,5,4,NULL,NULL,NULL,0,1,0,''),(234,5,6,NULL,NULL,NULL,0,1,0,''),(288,5,2,1,NULL,NULL,59,2,1,'引论'),(289,5,11,NULL,NULL,NULL,0,1,0,''),(290,5,10,NULL,NULL,NULL,0,1,0,''),(291,5,9,NULL,NULL,NULL,0,1,0,''),(292,5,8,NULL,NULL,NULL,0,1,0,''),(293,5,7,NULL,NULL,NULL,0,1,0,''),(298,5,6,1,NULL,NULL,0,2,0,''),(299,5,6,2,NULL,NULL,0,2,0,''),(300,5,6,3,NULL,NULL,0,2,0,''),(301,5,6,4,NULL,NULL,0,2,0,''),(302,5,6,5,NULL,NULL,0,2,0,''),(303,5,6,6,NULL,NULL,0,2,0,''),(304,5,6,7,NULL,NULL,0,2,0,''),(305,5,1,3,1,NULL,60,3,1,'脑研究简史'),(306,5,1,6,NULL,NULL,0,2,0,'你手中的这本书'),(307,5,1,5,NULL,NULL,0,2,0,'神经科学的研究工具'),(308,5,1,4,NULL,NULL,0,2,0,'心理学简史'),(309,5,1,7,NULL,NULL,0,2,0,'总结'),(310,5,2,2,NULL,NULL,0,2,0,'神经系统的细胞'),(311,5,2,6,NULL,NULL,0,2,0,'大脑皮层'),(312,5,2,5,NULL,NULL,0,2,0,'关于脑的导览'),(314,5,2,4,NULL,NULL,0,2,0,'神经系统结构总览'),(315,5,2,3,NULL,NULL,0,2,0,'突触传输'),(318,5,2,9,NULL,NULL,0,2,0,'总结'),(319,5,2,8,NULL,NULL,0,2,0,'神经系统的发育'),(320,5,2,7,NULL,NULL,0,2,0,'将脑的不同组件整合为系统'),(321,5,2,9,1,NULL,61,3,1,'summary_video'),(322,5,3,1,NULL,NULL,0,2,0,''),(323,5,3,2,NULL,NULL,0,2,0,''),(324,2,1,1,NULL,NULL,0,2,0,'示例节名'),(325,2,1,NULL,NULL,NULL,0,1,0,'示例章名'),(326,10,1,1,NULL,NULL,0,2,0,'示例节名'),(327,10,1,NULL,NULL,NULL,0,1,0,'示例章名'),(328,22,1,NULL,NULL,NULL,0,1,0,'引言'),(329,22,1,1,NULL,NULL,0,2,0,'软件'),(330,22,1,2,NULL,NULL,0,2,0,'软件工程'),(331,22,2,NULL,NULL,NULL,0,1,0,''),(332,22,3,NULL,NULL,NULL,0,1,0,'软件体系结构建模和UML'),(333,22,3,1,NULL,NULL,0,2,0,'软件体系结构建模概述'),(334,22,3,2,NULL,NULL,0,2,0,'基于软件体系结构的开发'),(335,22,3,3,NULL,NULL,0,2,0,'UML概述'),(336,22,4,NULL,NULL,NULL,0,1,0,'软件设计过程'),(337,22,4,1,NULL,NULL,0,2,0,''),(338,22,5,NULL,NULL,NULL,0,1,0,''),(339,22,6,NULL,NULL,NULL,0,1,0,''),(340,24,1,NULL,NULL,NULL,0,1,0,'认知神经科学简史'),(341,24,1,1,NULL,NULL,0,2,0,'引论'),(342,24,1,2,NULL,NULL,0,2,0,'历史上的看法'),(343,24,1,2,1,NULL,66,3,1,'认知神经科学'),(344,24,1,3,NULL,NULL,0,2,0,'脑研究简史'),(345,24,1,3,1,NULL,68,3,1,'脑研究简史'),(346,24,1,4,NULL,NULL,0,2,0,'心理学简史'),(347,24,1,5,NULL,NULL,0,2,0,'神经科学的研究工具'),(348,24,1,6,NULL,NULL,0,2,0,'你手中的这本书'),(349,24,1,7,NULL,NULL,0,2,0,'总结'),(350,24,2,NULL,NULL,NULL,0,1,0,'神经系统的功能和结构'),(352,24,2,1,NULL,NULL,0,2,0,'神经系统的细胞'),(353,24,2,2,NULL,NULL,0,2,0,'突触传输'),(354,24,2,3,NULL,NULL,0,2,0,'神经系统结构总览'),(355,24,2,4,NULL,NULL,0,2,0,'关于脑的导览'),(356,24,2,5,NULL,NULL,0,2,0,'大脑皮层'),(357,24,2,6,NULL,NULL,0,2,0,'将脑的不同组件整合为系统'),(358,24,2,7,NULL,NULL,0,2,0,'神经系统的发育'),(361,24,3,NULL,NULL,NULL,0,1,0,'认知神经科学的方法论'),(362,24,3,1,NULL,NULL,0,2,0,''),(363,24,3,2,NULL,NULL,0,2,0,''),(364,24,4,NULL,NULL,NULL,0,1,0,''),(365,24,5,NULL,NULL,NULL,0,1,0,''),(366,24,6,NULL,NULL,NULL,0,1,0,''),(367,24,6,1,NULL,NULL,0,2,0,''),(368,24,6,2,NULL,NULL,0,2,0,''),(369,24,6,3,NULL,NULL,0,2,0,''),(370,24,6,4,NULL,NULL,0,2,0,''),(371,24,6,5,NULL,NULL,0,2,0,''),(372,24,6,6,NULL,NULL,0,2,0,''),(373,24,6,7,NULL,NULL,0,2,0,''),(374,24,7,NULL,NULL,NULL,0,1,0,''),(375,24,8,NULL,NULL,NULL,0,1,0,''),(376,24,9,NULL,NULL,NULL,0,1,0,''),(377,24,10,NULL,NULL,NULL,0,1,0,''),(378,24,11,NULL,NULL,NULL,0,1,0,''),(379,25,1,NULL,NULL,NULL,0,1,0,'引言'),(380,25,1,1,NULL,NULL,0,2,0,'软件'),(381,25,1,2,NULL,NULL,0,2,0,'软件工程'),(382,25,2,NULL,NULL,NULL,0,1,0,''),(383,25,3,NULL,NULL,NULL,0,1,0,'软件体系结构建模和UML'),(384,25,3,1,NULL,NULL,0,2,0,'软件体系结构建模概述'),(385,25,3,2,NULL,NULL,0,2,0,'基于软件体系结构的开发'),(386,25,3,3,NULL,NULL,0,2,0,'UML概述'),(387,25,4,NULL,NULL,NULL,0,1,0,'软件设计过程'),(388,25,4,1,NULL,NULL,0,2,0,''),(389,25,5,NULL,NULL,NULL,0,1,0,''),(390,25,6,NULL,NULL,NULL,0,1,0,''),(391,7,1,1,NULL,NULL,0,2,0,'示例节名'),(392,7,1,NULL,NULL,NULL,0,1,0,'示例章名'),(393,24,1,4,1,NULL,0,3,0,''),(394,24,1,4,2,NULL,70,3,1,'心理学课程'),(399,25,1,2,1,NULL,75,3,1,'test'),(400,25,1,2,2,NULL,76,3,1,'test_ppt'),(402,26,1,NULL,NULL,NULL,0,1,0,'引言'),(403,26,1,1,NULL,NULL,0,2,0,'软件'),(404,26,1,2,NULL,NULL,0,2,0,'软件工程'),(405,26,1,2,1,NULL,78,3,1,'test'),(406,26,1,2,2,NULL,79,3,1,'test_ppt'),(407,26,2,NULL,NULL,NULL,0,1,0,''),(408,26,3,NULL,NULL,NULL,0,1,0,'软件体系结构建模和UML'),(409,26,3,1,NULL,NULL,0,2,0,'软件体系结构建模概述'),(410,26,3,2,NULL,NULL,0,2,0,'基于软件体系结构的开发'),(411,26,3,3,NULL,NULL,0,2,0,'UML概述'),(412,26,4,NULL,NULL,NULL,0,1,0,'软件设计过程'),(413,26,4,1,NULL,NULL,0,2,0,''),(414,26,5,NULL,NULL,NULL,0,1,0,''),(415,26,6,NULL,NULL,NULL,0,1,0,''),(416,28,1,NULL,NULL,NULL,0,1,0,'绪论：生物界与生物学'),(417,28,1,1,NULL,NULL,0,2,0,'生物的特征'),(418,28,1,5,NULL,NULL,0,2,0,'在生物界巨大的多样性中存在着高度的统一性'),(419,28,1,4,NULL,NULL,0,2,0,'生物和它的环境形成相互联结的网络'),(420,28,1,3,NULL,NULL,0,2,0,'生物界的多级分类系统'),(421,28,1,2,NULL,NULL,0,2,0,'生物界是一个多层次的组构系统'),(422,28,7,NULL,NULL,NULL,0,1,0,'营养与消化'),(423,28,6,NULL,NULL,NULL,0,1,0,'脊椎动物的结构与功能'),(424,28,5,NULL,NULL,NULL,0,1,0,'细胞的分裂和分化'),(425,28,4,NULL,NULL,NULL,0,1,0,'细胞代谢'),(426,28,3,NULL,NULL,NULL,0,1,0,'细胞结构与细胞通讯'),(427,28,2,NULL,NULL,NULL,0,1,0,'生物的化学基础'),(428,28,10,NULL,NULL,NULL,0,1,0,'内环境的控制'),(429,28,9,NULL,NULL,NULL,0,1,0,'气体交换与呼吸'),(430,28,8,NULL,NULL,NULL,0,1,0,'血液与循环'),(431,28,10,1,NULL,NULL,0,2,0,'体温调节'),(433,28,10,1,1,NULL,80,3,1,'按照调节体温能力的不同动物可以分为3类'),(434,28,10,1,2,NULL,81,3,1,'恒温动物通过调节供热与散热来维持稳定的体温'),(435,28,10,1,3,NULL,82,3,1,'发热是一种病理反应'),(443,28,10,2,NULL,NULL,0,2,0,''),(444,28,6,1,NULL,NULL,90,2,1,'测试'),(445,28,2,1,NULL,NULL,0,2,0,'化学大分子'),(446,28,1,6,NULL,NULL,91,2,1,'课程教材'),(448,29,1,NULL,NULL,NULL,0,1,0,'医药导论'),(449,29,3,NULL,NULL,NULL,0,1,0,''),(450,29,2,NULL,NULL,NULL,0,1,0,'人体基础结构'),(451,29,4,NULL,NULL,NULL,0,1,0,'常见疾病与用药'),(452,29,4,1,NULL,NULL,92,2,1,'感冒、发热与基础用药逻辑');
/*!40000 ALTER TABLE `courseware_index` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `filefolderrelationship`
--

DROP TABLE IF EXISTS `filefolderrelationship`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `filefolderrelationship` (
  `FileID` int NOT NULL,
  `FolderID` int NOT NULL,
  PRIMARY KEY (`FileID`,`FolderID`),
  KEY `filefolderrelationship_ibfk_2` (`FolderID`),
  CONSTRAINT `filefolderrelationship_ibfk_1` FOREIGN KEY (`FileID`) REFERENCES `files` (`FileID`) ON DELETE CASCADE,
  CONSTRAINT `filefolderrelationship_ibfk_2` FOREIGN KEY (`FolderID`) REFERENCES `folders` (`FolderID`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `filefolderrelationship`
--

LOCK TABLES `filefolderrelationship` WRITE;
/*!40000 ALTER TABLE `filefolderrelationship` DISABLE KEYS */;
/*!40000 ALTER TABLE `filefolderrelationship` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `files`
--

DROP TABLE IF EXISTS `files`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `files` (
  `FileID` int NOT NULL AUTO_INCREMENT,
  `FileName` varchar(255) NOT NULL,
  `FileSize` int DEFAULT NULL,
  `FileType` varchar(50) DEFAULT NULL,
  `CourseWareType` varchar(50) DEFAULT NULL,
  `UploadTime` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `ModifyTime` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `FilePath` varchar(10000) DEFAULT NULL,
  `uploaderID` int DEFAULT NULL,
  `file_flag` mediumtext,
  `fileNameIncludeFlag` text,
  PRIMARY KEY (`FileID`),
  KEY `uploaderID` (`uploaderID`),
  CONSTRAINT `files_ibfk_1` FOREIGN KEY (`uploaderID`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=104 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `files`
--

LOCK TABLES `files` WRITE;
/*!40000 ALTER TABLE `files` DISABLE KEYS */;
INSERT INTO `files` VALUES (82,'（2016）From human attention to Computational Attention.pdf',15957756,'pdf','PDF','2025-05-24 12:30:25','2025-05-24 12:30:25','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem\\file\\courseware\\pdf\\（2016）From human attention to Computational Attention.pdf1749098605677',NULL,'1749098605677','（2016）From human attention to Computational Attention.pdf1749098605677'),(83,'JDX.mp4',145626016,'mp4','VIDEO','2025-05-24 11:25:47','2025-05-24 11:25:47','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem\\file\\courseware\\video\\JDX.mp41749098605710',NULL,'1749098605710','JDX.mp41749098605710'),(88,'电子琴瞎弹1.mp3',18852337,'mpga','AUDIO','2025-06-09 05:29:04','2025-06-09 05:29:04','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem/file/courseware/audio/1749446943768-电子琴瞎弹1.mp3.mpga',NULL,'1749446943768','1749446943768-电子琴瞎弹1.mp3'),(89,'第一节领读——意识的难问题.pptx',29284,'zip','PPT','2025-06-09 05:29:49','2025-06-09 05:29:49','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem/file/courseware/ppt/1749446989778-第一节领读——意识的难问题.pptx.zip',NULL,'1749446989778','1749446989778-第一节领读——意识的难问题.pptx'),(91,'电子琴瞎弹1.mp3',18852337,'mpga','AUDIO','2025-06-09 05:29:04','2025-06-09 05:29:04','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem\\file\\courseware\\audio\\1749448100112电子琴瞎弹1.mp3',NULL,'1749448100112','1749448100112电子琴瞎弹1.mp3'),(92,'第一节领读——意识的难问题.pptx',29284,'zip','PPT','2025-06-09 05:29:49','2025-06-09 05:29:49','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem\\file\\courseware\\ppt\\1749448100148第一节领读——意识的难问题.pptx',NULL,'1749448100148','1749448100148第一节领读——意识的难问题.pptx'),(93,'While mind transfered to computer（2）.mp4',1462657,'mp4','VIDEO','2025-06-10 03:44:25','2025-06-10 03:44:25','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem/file/courseware/video/1749527064840-While mind transfered to computer（2）.mp4.mp4',NULL,'1749527064840','1749527064840-While mind transfered to computer（2）.mp4'),(94,'While mind transfered to computer（2）.mp4',1462657,'mp4','VIDEO','2025-06-10 03:44:25','2025-06-10 03:44:25','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem/file/courseware/video/1749527065065-While mind transfered to computer（2）.mp4.mp4',NULL,'1749527065065','1749527065065-While mind transfered to computer（2）.mp4'),(102,'全局工作空间理论介绍.pptx',29799,'zip','PPT','2025-06-11 06:41:14','2025-06-11 06:41:14','E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem/file/courseware/ppt/1749624073919-全局工作空间理论介绍.pptx.zip',NULL,'1749624073919','1749624073919-全局工作空间理论介绍.pptx'),(103,'Biological Autonomy A Philosophical and Theoretical Enquiry by Alvaro Moreno, Matteo Mossio (auth.) (z-lib.org).pdf',3029563,'pdf','PDF','2025-06-12 05:42:36','2025-06-12 05:42:36','E:\\个人文件和计划\\个人开发的程序和项目\\2025软工课设\\MOOC系统\\MOOC后端/file/courseware/pdf/1749706956278-Biological Autonomy A Philosophical and Theoretical Enquiry by Alvaro Moreno, Matteo Mossio (auth.) (z-lib.org).pdf.pdf',NULL,'1749706956278','1749706956278-Biological Autonomy A Philosophical and Theoretical Enquiry by Alvaro Moreno, Matteo Mossio (auth.) (z-lib.org).pdf');
/*!40000 ALTER TABLE `files` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `folders`
--

DROP TABLE IF EXISTS `folders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `folders` (
  `FolderID` int NOT NULL AUTO_INCREMENT,
  `FolderName` varchar(255) NOT NULL,
  `CreateTime` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `ParentFolderID` int DEFAULT NULL,
  `creatorID` int DEFAULT NULL,
  `folder_flag` mediumtext,
  `folderNameIncludeFlag` text,
  `ModifyTime` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`FolderID`),
  KEY `ParentFolderID` (`ParentFolderID`),
  KEY `creatorID` (`creatorID`),
  CONSTRAINT `folders_ibfk_1` FOREIGN KEY (`ParentFolderID`) REFERENCES `folders` (`FolderID`),
  CONSTRAINT `folders_ibfk_2` FOREIGN KEY (`creatorID`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `folders`
--

LOCK TABLES `folders` WRITE;
/*!40000 ALTER TABLE `folders` DISABLE KEYS */;
/*!40000 ALTER TABLE `folders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `subjectcategory`
--

DROP TABLE IF EXISTS `subjectcategory`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `subjectcategory` (
  `SubjectCategoryID` int NOT NULL AUTO_INCREMENT,
  `CategoryName` varchar(255) NOT NULL,
  `CategorySystemName` varchar(255) NOT NULL,
  `ParentCategoryID` int DEFAULT NULL,
  `CategoryCode` varchar(50) DEFAULT NULL,
  `CategoryDescription` text,
  `Depth` int DEFAULT NULL,
  `CreateTime` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `Creater_ID` int NOT NULL,
  PRIMARY KEY (`SubjectCategoryID`),
  KEY `ParentCategoryID` (`ParentCategoryID`),
  CONSTRAINT `subjectcategory_ibfk_1` FOREIGN KEY (`ParentCategoryID`) REFERENCES `subjectcategory` (`SubjectCategoryID`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=60 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `subjectcategory`
--

LOCK TABLES `subjectcategory` WRITE;
/*!40000 ALTER TABLE `subjectcategory` DISABLE KEYS */;
INSERT INTO `subjectcategory` VALUES (3,'理学','个人自定义的分类',NULL,NULL,'万物之理',NULL,'2025-01-17 06:13:54',11),(4,'经济学','个人自定义的分类',NULL,NULL,'经济学（英文：Economics）是研究个人、企业、政府以及其他团体如何在社会内进行选择，以及这些选择如何决定社会稀缺性资源使用的科学。简单来说，经济学是一门指导如何以理性的态度选择与分配资源的社会科学。 [10]西方“经济学”一词源于古希腊οἰκονομία，意为家庭管理。 [11]1615年，法国的蒙克列钦首次提出了“政治经济学”这个概念。英国经济学家杰文斯在1879年的《政治经济学理论》第二版序言中明确提出应该用“经济学”来代替“政治经济学”，认为去掉“政治”一词更加符合学科研究的对象和目标。1890年，英国剑桥大学著名经济学家马歇尔发表了《经济学原理》一书，将“经济学”一词取代了“政治经济学”，后来逐渐被广大经济学者所接受。',NULL,'2025-01-17 06:37:16',11),(6,'物理学','个人自定义的分类',3,NULL,'物理学（源自古希腊语：φυσική（ἐπιστήμη），罗马化：physikḗ （epistḗmē），直译：大自然的知识，源自φύσις，转写：phýsis，直译：大自然）[1][2][3]是研究物质、能量的本质与性质的自然科学。[4]由于物质与能量是所有科学研究的必须涉及的基本要素，所以物理学是自然科学中最基础的学科之一。物理学是一种实验科学，物理学者从观测与分析大自然的各种基于物质与能量的现象来找出其中的模式。这些模式称为“物理理论”，经得起实验检验的常用物理理论称为物理定律，直到有一天被证明是有错误为止（具可否证性）。物理学是由这些定律精致地建构而成。',NULL,'2025-01-17 06:42:50',11),(8,'工学','个人自定义的分类',NULL,NULL,'',NULL,'2025-01-17 07:02:53',11),(9,'医学','个人自定义的分类',NULL,NULL,'',NULL,'2025-01-17 07:05:36',11),(10,'力学','个人自定义的分类',8,NULL,'',NULL,'2025-01-17 07:07:08',11),(11,'临床医学','个人自定义的分类',9,NULL,'',NULL,'2025-01-17 07:09:15',11),(18,'计算机科学及技术','个人自定义的分类',8,NULL,'',NULL,'2025-01-17 08:07:06',11),(19,'软件工程','个人自定义的分类',8,NULL,'',NULL,'2025-01-17 08:08:08',11),(39,'交叉学科','个人自定义的分类',NULL,NULL,'难以被有效分类的学科',NULL,'2025-01-17 09:10:50',11),(41,'理学基础课程','个人自定义的分类',3,NULL,'',NULL,'2025-01-17 14:07:31',11),(42,'农学','个人自定义的分类',NULL,NULL,'',NULL,'2025-01-18 10:03:02',11),(43,'文学','个人自定义的分类',NULL,NULL,'',NULL,'2025-01-18 10:12:10',11),(49,'口腔医学','个人自定义的分类',9,NULL,'',NULL,'2025-01-18 10:49:23',11),(50,'认知科学','个人自定义的分类',39,NULL,'1970年代出现的交叉心理学，人类学，语言学，计算机科学，人工智能和神经科学的交叉学科',NULL,'2025-01-19 09:55:46',11),(53,'基础医学','个人自定义的分类',9,NULL,'',NULL,'2025-01-20 01:58:29',11),(54,'控制科学与工程','个人自定义的分类',8,NULL,'Leverage control theory',NULL,'2025-01-20 02:00:11',11);
/*!40000 ALTER TABLE `subjectcategory` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `useractionhistorylogs`
--

DROP TABLE IF EXISTS `useractionhistorylogs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `useractionhistorylogs` (
  `log_id` bigint NOT NULL AUTO_INCREMENT,
  `object_id` bigint NOT NULL,
  `object_type` varchar(50) NOT NULL,
  `action` varchar(50) NOT NULL,
  `metadata` json DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  `timestamp` datetime NOT NULL,
  PRIMARY KEY (`log_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `useractionhistorylogs`
--

LOCK TABLES `useractionhistorylogs` WRITE;
/*!40000 ALTER TABLE `useractionhistorylogs` DISABLE KEYS */;
/*!40000 ALTER TABLE `useractionhistorylogs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usercourserelationship`
--

DROP TABLE IF EXISTS `usercourserelationship`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usercourserelationship` (
  `UserID` int NOT NULL,
  `CourseVersionID` int NOT NULL,
  `CreateStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0: Not the creator, 1: Creator',
  `CollectStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0: not collected, 1: Collected',
  `LikeStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0: not liked, 1: Liked',
  `Viewed` tinyint NOT NULL DEFAULT '0' COMMENT '0: Not viewed, 1: Viewed',
  `RateStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0: Not rated, 1: Rated',
  `RateScore` int DEFAULT '0' COMMENT '0-5分',
  `CommentStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0: No comment, 1: Commented',
  PRIMARY KEY (`UserID`,`CourseVersionID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='User-Course Relationship Table';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usercourserelationship`
--

LOCK TABLES `usercourserelationship` WRITE;
/*!40000 ALTER TABLE `usercourserelationship` DISABLE KEYS */;
INSERT INTO `usercourserelationship` VALUES (10,5,1,0,0,1,0,0,0),(10,6,1,0,0,1,0,0,0),(10,7,1,0,0,1,0,0,0),(10,10,1,0,0,1,0,0,0),(10,12,1,0,0,1,0,0,0),(10,13,1,0,0,1,0,0,0),(10,19,1,0,0,0,0,0,0),(10,20,1,0,0,0,0,0,0),(10,21,1,0,0,0,0,0,0),(10,22,1,0,0,0,0,0,0),(10,23,1,0,0,0,0,0,0),(10,24,1,0,0,1,0,0,0),(10,25,1,0,0,1,0,0,0),(10,26,1,0,0,0,0,0,0),(10,27,1,0,0,0,0,0,0),(10,28,1,0,0,1,0,0,0),(10,29,1,0,0,1,0,0,0),(11,5,0,0,0,1,1,4,0),(11,7,0,0,1,1,1,3,0),(11,10,0,0,0,1,0,0,0),(11,12,0,0,1,1,1,3,0),(11,13,0,1,1,1,1,2,0),(11,19,0,0,1,1,1,5,0),(13,2,0,0,0,1,0,0,0),(13,4,0,0,0,1,0,0,0),(13,5,0,0,0,1,0,0,0),(13,6,0,0,0,1,0,0,0),(13,7,0,0,0,1,0,0,0),(13,10,0,0,0,1,0,0,0),(13,12,0,0,0,1,0,0,0),(13,19,0,0,0,1,0,0,0),(13,22,0,0,0,1,0,0,0),(13,24,0,0,0,1,0,0,0),(13,25,0,0,0,1,0,0,0),(13,27,0,0,0,1,0,0,0),(13,28,0,0,0,1,0,0,0),(13,29,0,0,0,1,0,0,0),(181,5,0,1,1,1,1,5,0),(181,7,0,0,0,1,0,0,0),(181,12,0,0,1,1,1,4,0);
/*!40000 ALTER TABLE `usercourserelationship` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usercoursewarerelationship`
--

DROP TABLE IF EXISTS `usercoursewarerelationship`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usercoursewarerelationship` (
  `UserID` int NOT NULL,
  `CoursewareID` int NOT NULL,
  `CreateStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0表示该用户非该课件创建者，1表示该课件由该用户创建',
  `CollectStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0表示没有收藏，1表示被收藏',
  `Viewed` tinyint NOT NULL DEFAULT '0' COMMENT '0: Not viewed, 1: Viewed',
  `CommentStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0表示没有评论过，1表示评论过',
  `CompleteStatus` tinyint NOT NULL DEFAULT '0' COMMENT '0表示没有完成该课件，1表示标记完成课件',
  PRIMARY KEY (`UserID`,`CoursewareID`),
  KEY `idx_courseware_id` (`CoursewareID`),
  KEY `idx_user_id` (`UserID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户与课件关系表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usercoursewarerelationship`
--

LOCK TABLES `usercoursewarerelationship` WRITE;
/*!40000 ALTER TABLE `usercoursewarerelationship` DISABLE KEYS */;
/*!40000 ALTER TABLE `usercoursewarerelationship` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `Username` varchar(255) NOT NULL,
  `Password` varchar(255) NOT NULL,
  `User_info` text,
  `UserType` varchar(255) NOT NULL,
  `IsActive` tinyint(1) NOT NULL DEFAULT '1',
  `DeletedAt` timestamp NULL DEFAULT NULL,
  `CreatedAt` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `contact_info` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=187 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (10,'teacher01','654321','一位耕耘多年的老教授','Teacher',1,NULL,'2025-01-08 05:51:47',NULL),(11,'learner01','654321','我是示例用户学生','Learner',1,NULL,'2025-01-08 06:45:31',NULL),(13,'manager01','654321','一名用于test的管理员，可以测试这个系统的一切行为','Manager',1,NULL,'2025-01-09 15:19:42',NULL),(177,'2345htr','watget','','Teacher',1,NULL,'2025-01-17 08:13:16',''),(178,'a4ttht','32435t','','Teacher',0,NULL,'2025-01-17 08:13:34',''),(179,'34y5ht5g','2343546','','Teacher',0,NULL,'2025-01-17 08:13:58',''),(180,'二哥1324546','23退5话题','','Learner',0,NULL,'2025-01-17 08:44:12',''),(181,'墨竹青风','asdfghjkl','乐于学习新的知识形成自己的理解','Learner',1,NULL,'2025-06-05 08:26:45',NULL),(182,'示例用户','123456789',NULL,'Learner',1,NULL,'2025-06-06 14:08:01',NULL),(183,'John','hoe44245','German teacher specialized biology','Teacher',1,NULL,'2025-06-06 14:08:01','null'),(184,'admin','123456',NULL,'Manager',1,NULL,'2025-06-12 07:40:40',NULL),(185,'teacher','123456',NULL,'Teacher',1,NULL,'2025-06-12 07:40:48',NULL),(186,'learner','123456',NULL,'Learner',1,NULL,'2025-06-12 07:41:01',NULL);
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-06-12 15:56:19
