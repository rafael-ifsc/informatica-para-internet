let valor1, valor2, operacao, numero1, numero2, operador, resultado, mensagem
let operacaoValida = true

valor1 = prompt ("Digite o primeiro valor: ")
valor2 = prompt ("Digite o segundo valor: ")
operacao = prompt("Qual operação você deseja realizar? [ + - * / ] ")
numero1 = parseFloat (valor1)
numero2 = parseFloat (valor2)

if (operacao === "+"){
    resultado = (numero1 + numero2)
    operador ="soma"
}   else{
        if (operacao === "-"){
            resultado = (numero1 - numero2)
            operador = "diferença"
        } else{
            if (operacao === "*"){
                resultado = (numero1 * numero2)
                operador = "multiplicação"
            } else{
                if (operacao === "/"){
                    if (numero2 !== 0){
                        resultado = (numero1 / numero2)
                        operador = "divisão"
                    } else{
                        alert("Erro!! Ocorreu uma indeterminação!")
                        operacaoValida = false
                        }
                } else{
                    alert("Oprador inválido!")
                    operacaoValida = false
                }
            }
        }if (operacaoValida){
                mensagem = "o resultado da " + operador+ " entre " +numero1+ " e " + numero2+ " é: "
                alert(mensagem + resultado)
        }
}