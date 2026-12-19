<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Prática 1 - Resultado</title>
</head>
<body>
    <?php
    // Verifica se os dados chegaram via método POST e se o campo não está vazio
    if ($_SERVER["REQUEST_METHOD"] == "POST" && !empty($_POST['nome'])) {

        // Captura o valor vindo do input 'nome'
        $nome = $_POST['nome'];

        // Remove os espaços em branco no início e no final (o PHP também possui a função trim, igual ao JavaScript)
        $nomeLimpo = trim($nome);

        // Conta o número de caracteres.
        // Dica: A função mb_strlen é mais segura que a strlen tradicional quando lidamos com acentuação no português.
        $numeroDeCaracteres = mb_strlen($nomeLimpo, 'UTF-8');

        echo "<h1>Resultado da Análise</h1>";
        echo "<p>O nome recebido foi: <strong>" . htmlspecialchars($nomeLimpo) . "</strong></p>";
        echo "<p>Este nome possui <strong>" . $numeroDeCaracteres . "</strong> caracteres (desconsiderando espaços nas pontas).</p>";

    } else {
        echo "<h1>Erro</h1>";
        echo "<p>Nenhum nome foi fornecido. Por favor, volte e preencha o formulário.</p>";
    }
    ?>
    <br>
    <a href="index.html">Voltar ao formulário</a>
</body>
</html>