<?php
// Arquivo: conexao.php

$servidor = "localhost";
$usuario = "root"; // Usuário padrão do WampServer
$senha = "";       // Senha padrão do WampServer é vazia
$banco = "loja_db";

// Criando a conexão usando a extensão MySQLi
$conexao = new mysqli($servidor, $usuario, $senha, $banco);

// Verificando se houve erro na conexão
if ($conexao->connect_error) {
    die("Falha ao conectar com o banco de dados: " . $conexao->connect_error);
}
?>