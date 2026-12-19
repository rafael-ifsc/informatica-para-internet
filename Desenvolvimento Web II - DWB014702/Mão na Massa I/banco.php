<?php

$servidor = "localhost";
$usuario  = "root";
$senha    = "";
$db = new mysqli($servidor, $usuario, $senha);

if ($db->connect_error) {
    die("Falha na conexão: " . $db->connect_error);
}

$db->query("CREATE DATABASE IF NOT EXISTS lavacao_bd CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
$db->select_db("lavacao_bd");
$db->query("
    CREATE TABLE IF NOT EXISTS clientes (
        id       INT AUTO_INCREMENT PRIMARY KEY,
        nome     VARCHAR(100) NOT NULL,
        endereco VARCHAR(200) NOT NULL,
        email    VARCHAR(100) NOT NULL,
        usuario  VARCHAR(50)  NOT NULL UNIQUE,
        senha    VARCHAR(255) NOT NULL,
        celular  VARCHAR(20)  NOT NULL
    )
");
$db->query("
    CREATE TABLE IF NOT EXISTS veiculos (
        id     INT AUTO_INCREMENT PRIMARY KEY,
        marca  VARCHAR(50) NOT NULL,
        modelo VARCHAR(50) NOT NULL,
        placa  VARCHAR(10) NOT NULL UNIQUE
    )
");
?>

/*
professor, na versão anterior, a conexão com o banco exigia que o
banco "lavacao_bd" já existisse no phpMyAdmin, senão falhava

agora conecto sem selecionar banco, crio automaticamente com
CREATE DATABASE IF NOT EXISTS e depois seleciono com select_db()
o sistema fica automatizado, sem a necessidade de uma configuração manual
*/
