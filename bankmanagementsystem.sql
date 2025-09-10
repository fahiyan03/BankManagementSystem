-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Sep 10, 2025 at 08:27 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bankmanagementsystem`
--

-- --------------------------------------------------------

--
-- Table structure for table `bank`
--

CREATE TABLE `bank` (
  `pin` varchar(10) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `type` varchar(20) DEFAULT NULL,
  `amount` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bank`
--

INSERT INTO `bank` (`pin`, `date`, `type`, `amount`) VALUES
('', '2025-09-05 12:05:54', 'Deposit', '1000.0'),
('9963', '2025-09-05 12:07:14', 'Deposit', '5000.0'),
('9963', '2025-09-05 21:29:57', 'withdrawl', '1000.0'),
('9963', '2025-09-05 23:32:17', 'Deposit', '100000.0'),
('9963', '2025-09-05 23:32:40', 'Withdrawl', '10000'),
('9963', '2025-09-05 23:33:07', 'withdrawl', '2500.0'),
('', '2025-09-06 11:38:46', 'Withdrawl', '1000'),
('8852', '2025-09-06 12:47:22', 'Deposit', '15000.0'),
('8852', '2025-09-06 12:47:33', 'Deposit', '20000.0'),
('8852', '2025-09-06 12:47:42', 'withdrawl', '2200.0'),
('8852', '2025-09-06 12:47:48', 'Withdrawl', '2000'),
('8852', '2025-09-06 12:48:03', 'Deposit', '17525.0'),
('8852', '2025-09-06 12:51:24', 'Deposit', '12547.0'),
('5444', '2025-09-07 23:58:43', 'Deposit', '15432.0'),
('5444', '2025-09-07 23:58:51', 'Deposit', '1253.0'),
('5444', '2025-09-07 23:59:04', 'withdrawl', '1235.0'),
('5444', '2025-09-07 23:59:15', 'withdrawl', '453.0'),
('5444', '2025-09-07 23:59:22', 'Withdrawl', '1000'),
('1524', '2025-09-08 22:09:54', 'Deposit', '100000.0'),
('1524', '2025-09-08 22:10:01', 'Deposit', '2500.0'),
('1524', '2025-09-08 22:10:09', 'withdrawl', '153646.0'),
('1524', '2025-09-08 22:44:29', 'Deposit', '49562326'),
('1524', '2025-09-08 22:46:14', 'Withdrawl', '2000'),
('1524', '2025-09-08 22:49:14', 'withdrawl', '22.0'),
('1524', '2025-09-08 22:59:22', 'withdrawl', '65.0'),
('1524', '2025-09-08 22:59:26', 'Withdrawl', '500'),
('1524', '2025-09-08 23:01:07', 'withdrawl', '40000000'),
('1524', '2025-09-08 23:01:40', 'withdrawl', '9500000.0'),
('1524', '2025-09-08 23:02:12', 'withdrawl', '152.0'),
('1524', '2025-09-08 23:08:04', 'withdrawl', '152.0'),
('1524', '2025-09-08 23:09:41', 'withdrawl', '985.0'),
('1524', '2025-09-08 23:15:28', 'Deposit', '500.0'),
('9963', '2025-09-09 02:32:10', 'withdrawl', '10.0'),
('3515', '2025-09-09 09:43:42', 'Deposit', '200000.0'),
('3515', '2025-09-09 09:43:52', 'withdrawl', '525.0'),
('3515', '2025-09-09 09:43:58', 'Withdrawl', '10000'),
('1524', '2025-09-09 14:44:38', 'Withdrawl', '2000'),
('1695', '2025-09-09 14:51:50', 'Deposit', '1000000.0'),
('1695', '2025-09-09 14:52:00', 'withdrawl', '50.0');

-- --------------------------------------------------------

--
-- Table structure for table `login`
--

CREATE TABLE `login` (
  `formno` varchar(20) DEFAULT NULL,
  `cardnumber` varchar(25) DEFAULT NULL,
  `pin` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `login`
--

INSERT INTO `login` (`formno`, `cardnumber`, `pin`) VALUES
('741', '5040936021963512', '9963'),
('5863', '5040935955482078', '8852'),
('1486', '5040936012739128', '5444'),
('7335', '5040935989247586', '1524'),
('4991', '5040936072222662', '3515'),
('4220', '5040936084357056', '7702'),
('5586', '5040936031349404', '5964'),
('7984', '5040936026409643', '663'),
('4123', '5040936016955805', '1695');

-- --------------------------------------------------------

--
-- Table structure for table `signup`
--

CREATE TABLE `signup` (
  `formno` varchar(20) DEFAULT NULL,
  `name` varchar(50) DEFAULT NULL,
  `father_name` varchar(50) DEFAULT NULL,
  `dob` varchar(20) DEFAULT NULL,
  `gender` varchar(20) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `marital_status` varchar(20) DEFAULT NULL,
  `address` varchar(50) DEFAULT NULL,
  `city` varchar(20) DEFAULT NULL,
  `district` varchar(30) DEFAULT NULL,
  `postal_code` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `signup`
--

INSERT INTO `signup` (`formno`, `name`, `father_name`, `dob`, `gender`, `email`, `marital_status`, `address`, `city`, `district`, `postal_code`) VALUES
('741', 'Fahiyan', 'Awal', 'Mar 22, 2003', 'Male', 'fahiyanahmed@gmail.com', 'Single', 'Bonkolapara', 'Sylhet', 'Sylhet', '3100'),
('5863', 'Rahim Mia', 'Karim Mia', 'Sep 15, 2005', 'Male', 'rahimmia@gmail.com', 'Married', 'Kollyanpur', 'Dhaka North', 'Dhaka', '1212'),
('1486', 'Ajij Khan', 'Sobuj Khan', 'Feb 11, 2005', 'Male', 'ajijkhan2005@gmail.com', 'Single', 'shamoli', 'Dhaka North', 'Dhaka ', '1212'),
('7335', 'Bonani Sarkar Joya', 'Biraj Sarkar', 'Feb 1, 2003', 'Female', 'bonanisarkar6@gmail.com', 'Single', 'Billpar, Lamabazar', 'Sylhet', 'Sylhet', '3100'),
('4991', 'Shahrin Akter Nitu', 'Gulzar Hossen', 'Jan 22, 2003', 'Female', 'nitu@gmail.com', 'Single', 'Osmani Medical', 'Sylhet', 'Sylhet', '3100'),
('4220', 'Fahiyan', 'jdfhkjf', 'Sep 8, 2025', 'Male', 'uygjgjk', 'Single', 'vyuj', 'ngf6utu', 'bfytg', 'hgrftf'),
('1497', 'Aurithri Paul Tithi', 'Anjan Kumar Paul', '19/10/2003', 'Female', 'aurithri@gmail.com', 'Single', 'New York', 'New York', 'Ble ble', '3000'),
('1486', 'Aurithri Paul Tithi', 'Anjan Kumar Paul ', '19/10/2003 ', 'Female', 'aurithri@gmail.com ', 'Single', 'Bagbari', 'Sylhet', 'Sylhet', '3100'),
('5586', 'juewrhsfdxoiaf', 'sdfagdsflvn', 'Sep 10, 2025', 'Male', 'vfadzrthrnsgfbd', 'Single', 'rzdx f', 'agrvadgever', 'zsgvf zx', 'adrbh'),
('7984', 'ejkdhfkuer', 'erwf3g4yg', 'Sep 10, 2025', 'Male', 'rfhgtyn6mu8m', 'Single', '45thyfgj6uu', 'g4rb5y6uh6', 'r4gtfgu', '4yfgj'),
('4123', 'Aurithri Paul Tithi', 'Anjan', 'Oct 19, 2003', 'Female', 'aurithri@gmail.com', 'Single', 'New York', 'New York', 'New York', '3000');

-- --------------------------------------------------------

--
-- Table structure for table `signupthree`
--

CREATE TABLE `signupthree` (
  `formno` varchar(20) DEFAULT NULL,
  `accountType` varchar(50) DEFAULT NULL,
  `cardnumber` varchar(25) DEFAULT NULL,
  `pinnumber` varchar(10) DEFAULT NULL,
  `facility` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `signupthree`
--

INSERT INTO `signupthree` (`formno`, `accountType`, `cardnumber`, `pinnumber`, `facility`) VALUES
('741', 'Savings Account', '5040936021963512', '9963', 'ATM Card'),
('5863', 'Savings Account', '5040935955482078', '8852', 'ATM Card'),
('1486', 'Current Account', '5040936012739128', '5444', 'ATM Card'),
('7335', 'Savings Account', '5040935989247586', '1524', 'ATM Card'),
('4991', 'Savings Account', '5040936072222662', '3515', 'ATM Card'),
('4220', 'Savings Account', '5040936084357056', '7702', 'ATM Card'),
('5586', 'Savings Account', '5040936031349404', '5964', 'ATM Card'),
('7984', 'Savings Account', '5040936026409643', '663', 'Mobile Banking'),
('4123', 'Fixed Deposit Account', '5040936016955805', '1695', 'ATM Card');

-- --------------------------------------------------------

--
-- Table structure for table `signuptwo`
--

CREATE TABLE `signuptwo` (
  `formno` varchar(255) NOT NULL,
  `s_religion` varchar(255) DEFAULT NULL,
  `s_category` varchar(255) DEFAULT NULL,
  `s_income` varchar(250) DEFAULT NULL,
  `s_education` varchar(255) DEFAULT NULL,
  `s_occupation` varchar(255) DEFAULT NULL,
  `s_tin` varchar(255) DEFAULT NULL,
  `s_nid` varchar(255) DEFAULT NULL,
  `seniorCitizen` enum('Yes','No') DEFAULT 'No',
  `existingaccount` enum('Yes','No') DEFAULT 'No'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `signuptwo`
--

INSERT INTO `signuptwo` (`formno`, `s_religion`, `s_category`, `s_income`, `s_education`, `s_occupation`, `s_tin`, `s_nid`, `seniorCitizen`, `existingaccount`) VALUES
('', 'Islam', 'General', 'Null', 'Non-Graduation', 'Salaried', '65659465', '562432612', 'No', 'No'),
('1486', 'Islam', 'OBC', '<1,50,000', 'Non-Graduation', 'Salaried', '15464578564557879', '15156232415', 'No', 'No'),
('4123', 'Hindu', 'General', 'Null', 'Graduate', 'Self-Employed', '123', '456', 'No', 'No'),
('4220', 'Islam', 'General', 'Null', 'Non-Graduation', 'Salaried', 'tyryugjk', 'xrdth', 'No', 'No'),
('4991', 'Islam', 'General', '<1,50,000', 'Non-Graduation', 'Student', 'xxxxxxxxxxxxxxxxxxxxx', 'xxxxxxxxxxx', 'No', 'No'),
('5586', 'Islam', 'SC', '<2,50,000', 'Graduate', 'Self-Employed', 'sdthnsxchgbdn ', 'xbfsdtgbrthfdxt', 'No', 'No'),
('5863', 'Islam', 'General', '<2,50,000', 'Non-Graduation', 'Salaried', '145623987254', '5117565039', 'No', 'No'),
('7335', 'Hindu', 'General', '<1,50,000', 'Non-Graduation', 'Student', 'NULL', '5262655675', 'No', 'No'),
('741', 'Islam', 'General', '<1,50,000', 'Non-Graduation', 'Self-Employed', 'no', '5112375042', 'No', 'No'),
('7984', 'Buddho', 'SC', '<2,50,000', 'Post-Graduate', 'Business', 'gry6tujy', 'bgtujyk', 'No', 'No');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `signuptwo`
--
ALTER TABLE `signuptwo`
  ADD PRIMARY KEY (`formno`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
