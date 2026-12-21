-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Feb 27, 2026 at 02:26 AM
-- Server version: 9.1.0
-- PHP Version: 8.2.26

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `library_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `book`
--

DROP TABLE IF EXISTS `book`;
CREATE TABLE IF NOT EXISTS `book` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `author` varchar(255) DEFAULT NULL,
  `isbn` varchar(255) DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `book`
--

INSERT INTO `book` (`id`, `author`, `isbn`, `quantity`, `title`) VALUES
(1, 'Heng Socheat', '978-0134685991', 4, 'UX/UI'),
(2, 'T.Sophar', '978-0134685991', 5, 'C#'),
(3, 'T.Sophar', '978-0134685991', 5, 'C#'),
(4, 'T.Sophar', '978-0134685991', 5, 'C#');

-- --------------------------------------------------------

--
-- Table structure for table `books`
--

DROP TABLE IF EXISTS `books`;
CREATE TABLE IF NOT EXISTS `books` (
  `quantity` int DEFAULT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `author` varchar(255) DEFAULT NULL,
  `category` varchar(255) DEFAULT NULL,
  `cover_image` varchar(255) DEFAULT NULL,
  `isbn` varchar(255) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `books`
--

INSERT INTO `books` (`quantity`, `id`, `author`, `category`, `cover_image`, `isbn`, `title`) VALUES
(8, 1, 'Heng Socheat', NULL, NULL, '978-0134685991', 'UX/UI'),
(5, 3, 'Sophar', NULL, NULL, '884', 'C#');

-- --------------------------------------------------------

--
-- Table structure for table `borrow_record`
--

DROP TABLE IF EXISTS `borrow_record`;
CREATE TABLE IF NOT EXISTS `borrow_record` (
  `book_id` bigint DEFAULT NULL,
  `borrow_date` datetime(6) DEFAULT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `member_id` bigint DEFAULT NULL,
  `return_date` datetime(6) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK2x5gpkwyoyrqaa11wn4o4ilh8` (`book_id`),
  KEY `FKa367jonuq8wakmptybenpsawh` (`member_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `borrow_record`
--

INSERT INTO `borrow_record` (`book_id`, `borrow_date`, `id`, `member_id`, `return_date`, `status`) VALUES
(1, '2026-02-13 20:00:55.226411', 1, 1, '2026-02-13 20:00:59.568309', 'RETURNED'),
(1, '2026-02-20 08:34:07.723873', 2, 1, '2026-02-24 16:47:51.260446', 'RETURNED'),
(3, '2026-02-27 08:56:09.033159', 3, 1, '2026-02-27 08:56:40.342190', 'RETURNED'),
(1, '2026-02-27 09:02:13.378990', 4, 3, '2026-02-27 09:02:16.055038', 'RETURNED'),
(1, '2026-02-27 09:10:13.831408', 5, 3, '2026-02-27 09:10:28.740422', 'RETURNED');

-- --------------------------------------------------------

--
-- Table structure for table `members`
--

DROP TABLE IF EXISTS `members`;
CREATE TABLE IF NOT EXISTS `members` (
  `joined_date` date DEFAULT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(255) DEFAULT NULL,
  `full_name` varchar(255) DEFAULT NULL,
  `gender` varchar(255) DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_9d30a9u1qpg8eou0otgkwrp5d` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `members`
--

INSERT INTO `members` (`joined_date`, `id`, `email`, `full_name`, `gender`, `phone`, `status`, `type`) VALUES
(NULL, 1, NULL, 'Seonghyeon', 'M', NULL, NULL, 'STUDENT'),
(NULL, 3, NULL, 'Martin', 'M', NULL, NULL, 'STAFF');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
CREATE TABLE IF NOT EXISTS `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `password` varchar(255) NOT NULL,
  `role` varchar(255) DEFAULT NULL,
  `username` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_r43af9ap4edm43mmtq01oddj6` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `password`, `role`, `username`) VALUES
(1, '$2a$10$EYHuCSpsTphSWD7armRO3.vF1CnterDtTEspQKD447yjrdx9E6DU2', 'ADMIN', 'admin');

--
-- Constraints for dumped tables
--

--
-- Constraints for table `borrow_record`
--
ALTER TABLE `borrow_record`
  ADD CONSTRAINT `FK2x5gpkwyoyrqaa11wn4o4ilh8` FOREIGN KEY (`book_id`) REFERENCES `books` (`id`),
  ADD CONSTRAINT `FKa367jonuq8wakmptybenpsawh` FOREIGN KEY (`member_id`) REFERENCES `members` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
