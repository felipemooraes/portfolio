# Cadastro de impostos (PIS e IPI)

Programa de terminal em que uma empresa cadastra quantos impostos quiser, PIS ou IPI, e vê o resumo com o total. Atividade de programação orientada a objetos (UC6).

## Conceitos usados

- **Interface** `Imposto`, com `calcularImposto()` e `mostrarDescricao()`.
- **Duas implementações:**
  - `IPI`: (valor do produto + frete + seguro + outras despesas) × alíquota.
  - `PIS`: (débitos − créditos) × 1,65%.
- **Polimorfismo com lista:** `Pagamentos` guarda uma `List<Imposto>` e soma tudo com um `for` sem saber qual imposto é cada um. Para criar um imposto novo, basta uma classe nova que implemente `Imposto`.

## Como rodar

Abra no NetBeans e rode. A classe principal é `atividade3uc6oficial.Atividade3UC6oficial`.

## O que eu melhoraria hoje

- **Tipo inválido:** se a pessoa digita algo diferente de PIS ou IPI, nada acontece e nenhuma mensagem aparece. Eu avisaria e perguntaria de novo.
- **PIS negativo:** se os créditos forem maiores que os débitos, o imposto sai negativo. O certo é zero a pagar, com o saldo de crédito guardado para depois.
- **Alíquota fixa no código:** o 0,0165 do PIS ficaria melhor numa constante com nome (`ALIQUOTA_PIS`).
- **Valores sem formatação:** `R$ 16.5` ficaria melhor como `R$ 16,50`, usando `String.format`.
- **Detalhe da interface:** `public abstract` é redundante nos métodos de uma interface, porque eles já são públicos e abstratos.
