# Agência de viagem

Programa de terminal que monta um pacote de viagem (hospedagem + transporte + adicionais), aplica a margem de lucro da agência e registra a venda com conversão de dólar para real. Atividade de programação orientada a objetos (UC6).

## Conceitos usados

- **Composição:** `pacoteViagem` recebe um objeto `hospedagem` e um `transporte` no construtor, e `Venda` guarda o `pacoteViagem` vendido.
- **Dois construtores** em `pacoteViagem` (sobrecarga).
- **Métodos de cálculo** separados: total da hospedagem, custo base, valor com lucro, lucro e conversão de moeda.

## Como rodar

Abra no NetBeans e rode. A classe principal é `agênciadeviagem.AgênciadeViagem`.

## O que eu melhoraria hoje

- **Nomes de classes:** em Java, classes começam com maiúscula (`Hospedagem`, `Transporte`, `PacoteViagem`). Atributos com o mesmo nome da classe (`hospedagem Hospedagem`) confundem.
- **Acento no nome do pacote:** `agênciadeviagem` funciona, mas pode dar problema em outros sistemas e ferramentas. O padrão é usar só letras sem acento.
- **Atributos públicos:** `valorDiaria`, `valorTransp` e `tipoTransp` são `public`, apesar de existirem getters e setters. Deviam ser `private`.
- **Moeda pouco clara:** o programa pede os valores sem dizer a moeda e depois trata o total como dólar. Eu perguntaria a moeda ou deixaria tudo em reais.
- **Cálculo repetido:** `totalPacote()` e `getValorLucro()` calculam o custo base cada um do seu jeito. Um método `custoBase()` evitaria a duplicação.
- **Valores sem formatação:** os valores aparecem com muitas casas decimais.
