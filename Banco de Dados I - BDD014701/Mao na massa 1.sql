CREATE DATABASE IF NOT EXISTS Lavacao;
USE Lavacao;

CREATE TABLE cliente{
    id INT NOT NULL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    celular VARCHAR(50),
    endereco VARCHAR(100),
    email VARCHAR(100),
    dataCadastro DATE,
    dataNascimento DATE
};

CREATE TABLE pessoafisica{
    id_cliente INT NOT NULL PRIMARY KEY,
    cpf VARCHAR(100) NOT NULL,
    FOREIGN KEY (id_cliente) REFERENCES cliente(id)
};

CREATE TABLE pessoajuridica{
    id_cliente INT NOT NULL PRIMARY KEY,
    cnpj VARCHAR(100) NOT NULL,
    inscricaoEstadual VARCHAR(100),
    FOREIGN KEY (id_cliente) REFERENCES cliente(id)
};

INSERT INTO cliente (id, nome, celular, endereco, email, datacadastro, datanascimento) VALUES
(1, 'Isabela Costa', '30677775', 'R. das Figueiras', 'isabela_costa@gmail.com', '2025-11-10', '1996-05-15'),
(2, 'Ricardo Almeida', '82440371', 'R. das Figueiras', 'ricardoalmeida@hotmail.com','2025-11-11', '1990-08-22'),
(3, 'Juliana Ferreira', '56590407', 'R. das Figueiras', 'juliana-f@hotmail.com', '2025-09-25', '1999-03-03'),
(4, 'Pedro Ferreira', '12770032', 'R. das Figueiras', 'pedro.ferreira@hotmail.com', '2025-09-28', '1995-03-03'),
(5, 'Isabela Almeida', '68612682', 'R. das Figueiras', 'isabela.a@gmail.com', '2025-11-28', '2000-08-22');

INSERT INTO cliente (id, nome, celular, endereco, email, datacadastro, datanascimento) VALUES
(6, 'Refrisul', '61662266', 'Av. Ary Miguel da Silveira', 'contato@refrisul.com', '2025-01-20', '2005-03-15'),
(7, 'Wizard', '21460631', 'Av. Hilza Terezinha Pagani', 'atendimento@wizard.com', '2025-07-10', '2008-09-22'),
(8, 'Alexandria Burguer', '74366167', 'Av. Atílio Pedro Pagani', 'logistica@alexandriaburger.com', '2025-09-03', '2019-04-10'),
(9, 'Casa com Vidro', '36764528', 'R. Fermino Aloísio Brant', 'sac@casacomvidro.com', '2025-10-01', '2014-12-05'),
(10, 'Asp Adesivos e Selantes', '40841189', 'BR KM, 213', 'contato@adesivosph.com', '2025-11-28', '2021-07-18');

INSERT INTO pessoafisica (id_cliente, cpf) VALUES
(1, '514.704.710-78'),
(2, '362.353.200-27'),
(3, '786.776.840-85'),
(4, '605.894.400-71'),
(5, '169.020.120-75');

INSERT INTO pessoajuridica (id_cliente, cnpj, inscricaoEstadual) VALUES
(6, '79.299.962/0001-43', '10549136'),
(7, '44.231.785/0001-89', '25996904'),
(8, '56.444.405/0001-73', '04832122'),
(9, '45.025.863/0001-51', '44035557'),
(10, '04.815.788/0001-45', '83755127');

SELECT * FROM cliente;

SELECT c.*, pf.cpf
FROM cliente c
INNER JOIN pessoafisica pf ON c.id = pf.id_cliente;

SELECT c.*, pj.cnpj, pj.inscricaoEstadual
FROM cliente c
INNER JOIN pessoajuridica pj ON c.id = pj.id_cliente;

SELECT c.nome, pf.cpf
FROM cliente c
INNER JOIN pessoafisica pf ON c.id = pf.id_cliente;

SELECT c.nome, pj.cnpj, pj.inscricaoEstadual
FROM cliente c
INNER JOIN pessoajuridica pj ON c.id = pj.id_cliente;

SELECT c.nome, c.dataCadastro
FROM cliente c
INNER JOIN pessoafisica pf ON c.id = pf.id_cliente
ORDER BY c.nome ASC;