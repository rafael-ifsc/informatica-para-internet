<?php
/**
 * Função para calcular o preço final com desconto.
 * Recebe o preço original e a porcentagem de desconto.
 */
function calcularPrecoFinal($precoOriginal, $taxaDesconto) {
    $valorDesconto = $precoOriginal * ($taxaDesconto / 100);
    $precoFinal = $precoOriginal - $valorDesconto;

    return $precoFinal;
}
?>