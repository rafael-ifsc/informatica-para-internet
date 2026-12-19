USE Concessionaria;

INSERT INTO Clientes (nome, celular, email, dataCadastro) VALUES
('Isadora Alves',    '48991123202', 'isadora@email.com',  '2026-04-30'),
('Davi Alves',       '48985009687', 'davi@email.com',     '2026-04-30'),
('Eduarda Caroline', '48996024503', 'eduarda@email.com',  '2026-05-01'),
('Anderson Nunes',   '47997334532', 'anderson@gmail.com', '2026-05-01'),
('Elisa Silva',      '47982084666', 'elisa@email.com',    '2026-05-02'),
('Lucas Pereira',    '48985901187', 'lucas@gmail.com',    '2026-05-02'),
('Marina Alves',     '47962085669', 'marina@gmail.com',   '2026-05-03'),
('Rafael Costa',     '48991234567', 'rafael@email.com',   '2026-05-03'),
('Patricia Lima',    '47998765432', 'patricia@email.com', '2026-05-04'),
('Carlos Souza',     '48977654321', 'carlos@email.com',   '2026-05-04');

INSERT INTO Veiculos (placa, idModelo, idCor, observacoes) VALUES
('PQR6F78', 3, 3, 'Flex'),
('STU7G89', 4, 4, 'Manual'),
('VWX8H90', 4, 1, 'Automático'),
('YZA9I01', 3, 4, 'Completo'),
('BCD0J12', 4, 3, 'Básico'),
('EFG1K23', 2, 2, 'Diesel'),
('HIJ2L34', 1, 3, 'Flex'),
('KLM3N45', 2, 1, 'Revisado'),
('NOP4O56', 1, 2, 'IPVA Pago'),
('QRS5P67', 3, 1, 'Único dono');

INSERT INTO veiculos_de_clientes (idCliente, idVeiculo) VALUES
(1,  1), (2,  2), (2,  3), (3,  4),
(3,  5),
(4,  6),
(5,  7),
(6,  8),
(6,  9),
(6,  10),
(7,  1),
(8,  6);

SELECT c.nome, v.placa
FROM Clientes c
INNER JOIN veiculos_de_clientes vc ON c.idCliente = vc.idCliente
INNER JOIN Veiculos v ON vc.idVeiculo = v.idVeiculo
ORDER BY c.nome ASC;

SELECT c.nome, COUNT(vc.idVeiculo) AS totalVeiculos
FROM Clientes c
LEFT JOIN veiculos_de_clientes vc ON c.idCliente = vc.idCliente
GROUP BY c.idCliente, c.nome
ORDER BY c.nome ASC;

SELECT v.idVeiculo, v.placa, m.descricao AS modelo, co.nome AS cor
FROM Veiculos v
INNER JOIN Modelo m ON v.idModelo = m.idModelo
INNER JOIN Cor co ON v.idCor = co.idCor
ORDER BY m.descricao ASC;

SELECT c.nome AS cliente, v.placa, m.descricao AS modelo, co.nome AS cor
FROM Clientes c
INNER JOIN veiculos_de_clientes vc ON c.idCliente = vc.idCliente
INNER JOIN Veiculos v ON vc.idVeiculo = v.idVeiculo
INNER JOIN Modelo m ON v.idModelo = m.idModelo
INNER JOIN Cor co ON v.idCor = co.idCor;

SELECT c.nome AS cliente, v.placa, m.descricao AS modelo
FROM Clientes c
INNER JOIN veiculos_de_clientes vc ON c.idCliente = vc.idCliente
INNER JOIN Veiculos v ON vc.idVeiculo = v.idVeiculo
INNER JOIN Modelo m ON v.idModelo = m.idModelo
WHERE m.descricao = 'SUV';

SELECT c.nome AS cliente, v.placa, co.nome AS cor
FROM Clientes c
INNER JOIN veiculos_de_clientes vc ON c.idCliente = vc.idCliente
INNER JOIN Veiculos v ON vc.idVeiculo = v.idVeiculo
INNER JOIN Cor co ON v.idCor = co.idCor
WHERE co.nome = 'Preto';
