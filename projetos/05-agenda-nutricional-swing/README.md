# Agenda nutricional (IMC, gasto calórico e macronutrientes)

Aplicação com interface gráfica para auxiliar nutricionistas. Atividade de desenvolvimento desktop (UC9).

| Menu | IMC |
|---|---|
| ![Menu](../../imagens/agenda-menu.png) | ![IMC](../../imagens/agenda-imc.png) |
| **Gasto calórico** | **Recomendações** |
| ![Gasto calórico](../../imagens/agenda-gasto-calorico.png) | ![Recomendações](../../imagens/agenda-recomendacoes.png) |

## O que faz

- **Menu** (`Início`): abre as três telas.
- **IMC:** peso ÷ altura², com a classificação: Magreza, Normal, Sobrepeso, Obesidade ou Obesidade grave.
- **Gasto calórico:** taxa metabólica basal pela fórmula de Harris-Benedict, separada por sexo, multiplicada pelo nível de atividade (1,2 a 1,9).
- **Recomendações:** divide as calorias do dia em 50% de carboidratos, 25% de proteínas e 25% de gorduras, e converte para gramas (4, 4 e 9 kcal por grama).
- As telas de gasto calórico e de recomendações tratam campo vazio e texto que não é número com mensagens de erro.

## Como rodar

Abra no NetBeans e rode. A classe principal é `uc9atividade2.Início`.

## O que eu melhoraria hoje

- **IMC com campo vazio:** a tela converte os números antes de conferir se os campos estão vazios. Com um campo vazio, o programa dá erro (`NumberFormatException`) em vez de mostrar o aviso. Basta inverter a ordem e usar `try/catch`, como nas outras telas.
- **Resultado sem arredondar:** o IMC aparece como `22.857142857142858`. `String.format("%.1f", imc)` mostra `22,9`.
- **Unidades diferentes:** a altura é em metros no IMC e em centímetros no gasto calórico. Eu usaria a mesma unidade nas duas telas.
- **Constantes da fórmula:** a versão mais citada de Harris-Benedict usa 13,7 (e não 13,8) para o peso no homem e 1,8 (e não 1,9) para a altura na mulher. Vale conferir com a fonte usada no curso.
- **Variáveis sem uso:** `carboInicial`, `proteinaInicial` e `gorduraInicial` são calculadas e nunca usadas.
- **Validação de valores:** peso, altura e idade negativos ou zero são aceitos.
