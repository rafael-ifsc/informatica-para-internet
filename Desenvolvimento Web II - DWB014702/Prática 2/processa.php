<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Prática 2 - Resultado</title>
</head>
<body>
    <?php
    // Incorporando o arquivo externo com a lógica de cálculo
    include 'calculadora.php';

    if ($_SERVER["REQUEST_METHOD"] == "POST") {

        // Capturando e limpando os dados do formulário
        $produto = htmlspecialchars(trim($_POST['produto']));
        $precoOriginal = (float) $_POST['preco'];
        $taxaDesconto = (float) $_POST['desconto'];

        // Chamando a função que está dentro de calculadora.php
        $precoFinal = calcularPrecoFinal($precoOriginal, $taxaDesconto);

        // Formatando os valores para o padrão brasileiro de moeda (R$)
        $precoOriginalFormatado = number_format($precoOriginal, 2, ',', '.');
        $precoFinalFormatado = number_format($precoFinal, 2, ',', '.');

        echo "<h1>Resumo da Venda</h1>";
        echo "<ul>";
        echo "<li><strong>Produto:</strong> " . $produto . "</li>";
        echo "<li><strong>Preço de Venda Inicial:</strong> R$ " . $precoOriginalFormatado . "</li>";
        echo "<li><strong>Taxa de Desconto Aplicada:</strong> " . $taxaDesconto . "%</li>";
        echo "<li><strong>Preço Final (à vista):</strong> R$ " . $precoFinalFormatado . "</li>";
        echo "</ul>";

    } else {
        echo "<h1>Erro</h1>";
        echo "<p>Acesso inválido. Preencha o formulário primeiro.</p>";
    }
    ?>
    <br>
    <a href="index.html">Calcular outro produto</a>
</body>
</html>