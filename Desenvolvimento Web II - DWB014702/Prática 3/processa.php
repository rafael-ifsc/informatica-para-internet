<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Prática 3 - Resultado do Cadastro</title>
</head>
<body>
    <?php
    // Inclui o arquivo que faz a conexão com o banco de dados
    include 'conexao.php';

    if ($_SERVER["REQUEST_METHOD"] == "POST") {

        // Recebendo os dados do formulário
        $codigo = (int) $_POST['codigo'];
        $nome = $conexao->real_escape_string(trim($_POST['nome']));
        $preco = (float) $_POST['preco'];

        // Comando SQL para inserir os dados na tabela 'produtos'
        $sql = "INSERT INTO produtos (codigo, nome, preco) VALUES ('$codigo', '$nome', '$preco')";

        // Executando o comando e verificando o resultado
        if ($conexao->query($sql) === TRUE) {
            echo "<h1>Sucesso!</h1>";
            echo "<p>O produto <strong>$nome</strong> foi cadastrado corretamente no banco de dados.</p>";
        } else {
            echo "<h1>Erro no Cadastro</h1>";
            // Se o usuário tentar cadastrar o mesmo código duas vezes, o MySQL retornará um erro por causa da Chave Primária
            echo "<p>Não foi possível cadastrar o produto. Erro: " . $conexao->error . "</p>";
        }

        // Fechando a conexão com o banco de dados
        $conexao->close();

    } else {
        echo "<h1>Acesso Negado</h1>";
        echo "<p>Por favor, envie os dados pelo formulário.</p>";
    }
    ?>
    <br>
    <a href="index.html">Cadastrar outro produto</a>
</body>
</html>