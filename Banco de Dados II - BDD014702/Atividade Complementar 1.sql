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
    observacoes VARCHAR(45),
    idCor INT NOT NULL,
    idModelo INT NOT NULL,
    CONSTRAINT VeiculoCor FOREIGN KEY (idCor) REFERENCES Cor(idCor),
    CONSTRAINT VeiculoModelo FOREIGN KEY (idModelo) REFERENCES Modelo(idModelo)
) ENGINE=InnoDB;

CREATE TABLE Clientes (
    idCliente INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(45) NOT NULL,
    celular VARCHAR(45),
    email VARCHAR(45),
    dataCadastro DATE
) ENGINE=InnoDB;

CREATE TABLE veiculos_de_clientes (
    idCliente INT NOT NULL,
    idVeiculo INT NOT NULL,
    PRIMARY KEY (idCliente, idVeiculo),
    CONSTRAINT Cliente_Vinculo FOREIGN KEY (idCliente) REFERENCES Clientes(idCliente),
    CONSTRAINT Veiculo_Vinculo FOREIGN KEY (idVeiculo) REFERENCES Veiculos(idVeiculo)
) ENGINE=InnoDB;

INSERT INTO Cor (nome) VALUES ('Branco'), ('Cinza'), ('Preto'), ('Vermelho');
INSERT INTO Modelo (descricao) VALUES ('Hatch'), ('Pickup'), ('Sedan'), ('SUV');

INSERT INTO Clientes (nome, celular, email, dataCadastro) VALUES
('Isadora Alves',   '48991123202', 'isadora@email.com',  '2026-04-30'),
('Davi Alves',      '48985009687', 'davi@email.com',     '2026-04-30'),
('Eduarda Caroline','48996024503', 'eduarda@email.com',  '2026-05-01'),
('Anderson Nunes',  '47997334532', 'anderson@gmail.com', '2026-05-01'),
('Elisa Silva',     '47982084666', 'elisa@email.com',    '2026-05-02');

INSERT INTO Veiculos (placa, observacoes, idCor, idModelo) VALUES
('ECV-3697', 'Sem detalhes', 1, 1),
('IAK-4978', 'Revisado',     2, 2),
('MUK-3511', 'Pintura nova', 3, 3),
('KOX-6596', 'Único dono',   4, 4),
('MMR-1107', 'IPVA Pago',    1, 4);

INSERT INTO veiculos_de_clientes (idCliente, idVeiculo) VALUES
(1, 1),
(2, 2),
(3, 3),
(3, 4),
(4, 5);

DELETE FROM Clientes WHERE idCliente = 5;

ALTER TABLE Veiculos DROP FOREIGN KEY VeiculoCor;
ALTER TABLE Veiculos ADD CONSTRAINT Veiculo_Cor
    FOREIGN KEY (idCor) REFERENCES Cor(idCor) ON DELETE CASCADE;

ALTER TABLE Veiculos DROP FOREIGN KEY VeiculoModelo;
ALTER TABLE Veiculos ADD CONSTRAINT Veiculo_Modelo
    FOREIGN KEY (idModelo) REFERENCES Modelo(idModelo) ON DELETE CASCADE;

ALTER TABLE veiculos_de_clientes DROP FOREIGN KEY Cliente_Vinculo;
ALTER TABLE veiculos_de_clientes ADD CONSTRAINT Cliente
    FOREIGN KEY (idCliente) REFERENCES Clientes(idCliente) ON DELETE CASCADE;

ALTER TABLE veiculos_de_clientes DROP FOREIGN KEY Veiculo_Vinculo;
ALTER TABLE veiculos_de_clientes ADD CONSTRAINT Veiculo
    FOREIGN KEY (idVeiculo) REFERENCES Veiculos(idVeiculo) ON DELETE CASCADE;

DELETE FROM Cor WHERE idCor = 1;

DELETE FROM Modelo WHERE idModelo = 2;

DELETE FROM Clientes WHERE idCliente = 1;