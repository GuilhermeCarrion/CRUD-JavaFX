-- Cria banco e tabelas (execute no MySQL / phpMyAdmin)
CREATE DATABASE IF NOT EXISTS projeto_crud;
USE projeto_crud;

CREATE TABLE IF NOT EXISTS cidade (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  estado VARCHAR(2) NOT NULL
);

CREATE TABLE IF NOT EXISTS cliente (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  senha VARCHAR(255) NOT NULL,
  id_cidade INT,
  CONSTRAINT fk_cliente_cidade FOREIGN KEY (id_cidade) REFERENCES cidade(id)
    ON DELETE SET NULL
);
