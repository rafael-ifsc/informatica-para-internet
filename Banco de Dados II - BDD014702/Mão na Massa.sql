CREATE SCHEMA IF NOT EXISTS Concessionaria;
USE Concessionaria;

CREATE TABLE Modelo (
    idModelo INT PRIMARY KEY AUTO_INCREMENT,
    descricao TEXT
) ENGINE=InnoDB;

CREATE TABLE Cor (
    idCor INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(45) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE Veiculos (
    idVeiculo INT PRIMARY KEY AUTO_INCREMENT,
    placa VARCHAR(8) NOT NULL,
    observacoes VARCHAR(100),
    idCor INT NOT NULL,
    idModelo INT NOT NULL,
    CONSTRAINT veiculo_cor FOREIGN KEY (idCor) REFERENCES Cor(idCor) ON DELETE CASCADE,
    CONSTRAINT veiculo_modelo FOREIGN KEY (idModelo) REFERENCES Modelo(idModelo) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE Clientes (
    idCliente INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(45) NOT NULL,
    celular VARCHAR(15),
    email VARCHAR(80),
    dataCadastro DATE
) ENGINE=InnoDB;

CREATE TABLE Cliente_Veiculo (
    idCliente INT NOT NULL,
    idVeiculo INT NOT NULL,
    data_compra DATE,
    PRIMARY KEY (idCliente, idVeiculo),
    CONSTRAINT cv_cliente FOREIGN KEY (idCliente) REFERENCES Clientes(idCliente) ON DELETE CASCADE,
    CONSTRAINT cv_veiculo FOREIGN KEY (idVeiculo) REFERENCES Veiculos(idVeiculo) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE Servicos (
    idServico INT PRIMARY KEY AUTO_INCREMENT,
    descricao VARCHAR(100) NOT NULL,
    valorAtual DECIMAL(10,2) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE Ordem_servicos (
    idOrdemServico INT PRIMARY KEY AUTO_INCREMENT,
    dataRealizacao DATE NOT NULL,
    desconto DECIMAL(5,2) DEFAULT 0.00,
    idVeiculo INT NOT NULL,
    CONSTRAINT os_veiculo FOREIGN KEY (idVeiculo) REFERENCES Veiculos(idVeiculo) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE Itens_servico (
    idOrdemServico INT NOT NULL,
    idServico INT NOT NULL,
    valorContratacao DECIMAL(10,2) NOT NULL,
    observacoes VARCHAR(100),
    PRIMARY KEY (idOrdemServico, idServico),
    CONSTRAINT itens_os FOREIGN KEY (idOrdemServico) REFERENCES Ordem_servicos(idOrdemServico) ON DELETE CASCADE,
    CONSTRAINT itens_servico FOREIGN KEY (idServico) REFERENCES Servicos(idServico) ON DELETE RESTRICT
) ENGINE=InnoDB;

INSERT INTO Cor (nome) VALUES ('Branco'), ('Cinza'), ('Preto'), ('Vermelho');
INSERT INTO Modelo (descricao) VALUES ('Hatch'), ('Pickup'), ('Sedan'), ('SUV');

INSERT INTO Clientes (nome, celular, email, dataCadastro) VALUES
('Isadora Alves', '48991123202', 'isadora@email.com', '2026-04-30'),
('Davi Alves', '48985009687', 'davi@email.com', '2026-04-30'),
('Eduarda Caroline', '48996024503', 'eduarda@email.com', '2026-05-01'),
('Anderson Nunes', '47997334532', 'anderson@gmail.com', '2026-05-01'),
('Elisa Silva', '47982084666', 'elisa@email.com', '2026-05-02');

INSERT INTO Veiculos (placa, idModelo, idCor, observacoes) VALUES
('PQR6F78', 3, 3, 'Flex'),
('STU7G89', 4, 4, 'Manual'),
('VWX8H90', 4, 1, 'Automático'),
('YZA9I01', 3, 4, 'Completo');

INSERT INTO Cliente_Veiculo (idCliente, idVeiculo, data_compra) VALUES
(1, 1, '2026-01-10'),
(2, 2, '2026-01-15'),
(3, 3, '2026-01-20'),
(3, 4, '2026-02-01');

INSERT INTO Servicos (descricao, valorAtual) VALUES
('Lavar automóvel', 30.00),
('Lavar SUV', 50.00),
('Troca de Óleo', 120.00),
('Polimento', 200.00);

INSERT INTO Ordem_servicos (idOrdemServico, dataRealizacao, desconto, idVeiculo) VALUES
(9, '2024-11-24', 10.00, 1),
(132, '2025-01-05', 0.00, 2),
(133, '2026-02-10', 5.00, 3);

INSERT INTO Itens_servico (idOrdemServico, idServico, valorContratacao, observacoes) VALUES
(132, 1, 30.00, 'Sabão neutro.'),
(9, 2, 50.00, 'Secar na sombra'),
(133, 1, 30.00, 'Lavagem simples após a troca');

SELECT os.idOrdemServico AS Numero_OS, s.descricao AS Servico, i.valorContratacao AS Valor, i.observacoes
FROM Ordem_servicos os
INNER JOIN Itens_servico i ON os.idOrdemServico = i.idOrdemServico
INNER JOIN Servicos s ON i.idServico = s.idServico
WHERE os.idOrdemServico = 133;

SELECT v.placa, os.idOrdemServico AS Numero_OS, os.dataRealizacao, os.desconto
FROM Veiculos v
INNER JOIN Ordem_servicos os ON v.idVeiculo = os.idVeiculo
WHERE v.placa = 'PQR6F78';

SELECT c.nome AS Cliente, v.placa, os.idOrdemServico AS Numero_OS, os.dataRealizacao
FROM Clientes c
INNER JOIN Cliente_Veiculo cv ON c.idCliente = cv.idCliente
INNER JOIN Veiculos v ON cv.idVeiculo = v.idVeiculo
INNER JOIN Ordem_servicos os ON v.idVeiculo = os.idVeiculo
WHERE c.nome = 'Eduarda Caroline';

SELECT os.idOrdemServico AS Numero_OS,

SUM(i.valorContratacao) AS Subtotal,
os.desconto AS Desconto_Porcento,
SUM(i.valorContratacao) - (SUM(i.valorContratacao) * (os.desconto / 100)) AS Valor_Total_Pagar

FROM Ordem_servicos os
INNER JOIN Itens_servico i ON os.idOrdemServico = i.idOrdemServico
WHERE os.idOrdemServico = 133
GROUP BY os.idOrdemServico, os.desconto;

SELECT DISTINCT c.nome AS Clientes_Sem_Servicos
FROM Clientes c
LEFT JOIN Cliente_Veiculo cv ON c.idCliente = cv.idCliente
LEFT JOIN Ordem_servicos os ON cv.idVeiculo = os.idVeiculo
WHERE os.idOrdemServico IS NULL;