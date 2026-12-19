<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Resultado do Lançamento</title>
</head>
<body>
    <?php
    // Inclui a conexão com o banco
    include 'conexao.php';

    if ($_SERVER["REQUEST_METHOD"] == "POST") {

        // 1. Recebendo os dados e guardando em variáveis
        $nome = $conexao->real_escape_string(trim($_POST['nome']));
        $nota1 = (float) $_POST['nota1'];
        $nota2 = (float) $_POST['nota2'];

        // 2. Cadastrando os dados na tabela do banco de dados
        $sql = "INSERT INTO notas_alunos (nome, nota1, nota2) VALUES ('$nome', '$nota1', '$nota2')";

        if ($conexao->query($sql) === TRUE) {
            echo "<h1>Cadastro Realizado com Sucesso!</h1>";
            echo "<p>As notas do aluno <strong>$nome</strong> foram salvas no sistema.</p>";
            echo "<ul>";
            echo "<li>Nota 1: " . number_format($nota1, 2, ',', '.') . "</li>";
            echo "<li>Nota 2: " . number_format($nota2, 2, ',', '.') . "</li>";
            echo "</ul>";
        } else {
            echo "<h1>Erro no Cadastro</h1>";
            echo "<p>Erro: " . $conexao->error . "</p>";
        }

        $conexao->close();

    } else {
        echo "<h1>Acesso Inválido</h1>";
        echo "<p>Os dados não foram enviados corretamente.</p>";
    }
    ?>
    <br>
    <a href="index.html">Voltar e lançar outra nota</a>
</body>
</html>