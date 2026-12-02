CREATE DATABASE IF NOT EXISTS personalregister;
USE personalregister;

CREATE USER IF NOT EXISTS 'register_user'@'localhost' IDENTIFIED BY 'DITT_LOSENORD';
GRANT ALL PRIVILEGES ON personalregister.* TO 'register_user'@'localhost';


CREATE TABLE avdelning (
avdelning_id INT AUTO_INCREMENT PRIMARY KEY,
namn VARCHAR(100) NOT NULL UNIQUE
);


CREATE TABLE anstalld (
anstalld_id INT AUTO_INCREMENT PRIMARY KEY,
fornamn VARCHAR(50) NOT NULL,
efternamn VARCHAR(50) NOT NULL,
avdelning_id INT NOT NULL,
CONSTRAINT fk_anstalld_avdelning
FOREIGN KEY (avdelning_id) REFERENCES avdelning(avdelning_id)
);


CREATE TABLE passerkort
(
passerkort_id  INT AUTO_INCREMENT PRIMARY KEY,
kortnummer     VARCHAR(20) NOT NULL UNIQUE,
utfordat_datum DATE NOT NULL,
anstalld_id    INT NOT NULL UNIQUE,
CONSTRAINT fk_passerkort_anstalld
FOREIGN KEY (anstalld_id) REFERENCES anstalld (anstalld_id)
);

INSERT INTO avdelning (namn) VALUES
('IT-utveckling'),
('HR'),
('Ekonomi'),
('Marknad');


INSERT INTO anstalld (fornamn, efternamn, avdelning_id) VALUES
('Anna', 'Andersson', 1),
('Erik', 'Ekström', 1),
('Sara', 'Svensson', 2),
('Johan', 'Johansson', 3);


INSERT INTO passerkort (kortnummer, utfordat_datum, anstalld_id) VALUES
('PK-1001', '2025-01-15', 1),
('PK-1002', '2025-02-01', 2),
('PK-1003', '2025-03-10', 3);


SELECT
a.fornamn,
a.efternamn,
av.namn AS avdelningsnamn
FROM anstalld a
INNER JOIN avdelning av ON a.avdelning_id = av.avdelning_id;


SELECT
av.namn AS avdelningsnamn,
a.fornamn,
a.efternamn
FROM avdelning av
LEFT JOIN anstalld a ON av.avdelning_id = a.avdelning_id;