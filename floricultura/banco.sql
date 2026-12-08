CREATE DATABASE IF NOT EXISTS bd_floricultura CHARACTER SET utf8mb4;
USE bd_floricultura;
CREATE TABLE IF NOT EXISTS cliente (id_cliente INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(45), telefone VARCHAR(45), cpf VARCHAR(45));
CREATE TABLE IF NOT EXISTS categoria (id_categoria INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(45));
CREATE TABLE IF NOT EXISTS funcionario (id_funcionario INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(45), cargo VARCHAR(50));
CREATE TABLE IF NOT EXISTS flor (id_flor INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(100), preco DECIMAL(10,2), id_categoria INT NOT NULL, FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria));
CREATE TABLE IF NOT EXISTS pedido (id_pedido INT AUTO_INCREMENT PRIMARY KEY, data DATE, valor_total DECIMAL(10,2), id_cliente INT NOT NULL, id_funcionario INT NOT NULL, FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente), FOREIGN KEY (id_funcionario) REFERENCES funcionario(id_funcionario));
CREATE TABLE IF NOT EXISTS pedido_flor (id_flor INT NOT NULL, id_pedido INT NOT NULL, quantidade INT, PRIMARY KEY (id_flor,id_pedido), FOREIGN KEY (id_flor) REFERENCES flor(id_flor), FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido));
