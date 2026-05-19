CREATE TABLE IF NOT EXISTS `score` (
    `score_id` int AUTO_INCREMENT PRIMARY KEY,
    `email` varchar(100) NOT NULL,
    `total_score` int NOT NULL,
    `created_at` date NOT NULL,
    `created_by` varchar(20) NOT NULL,
    `updated_at` date DEFAULT NULL,
    `updated_by` varchar(20) DEFAULT NULL
);