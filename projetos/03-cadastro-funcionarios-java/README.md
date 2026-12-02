# Cadastro de funcionários

Programa de terminal que cadastra 10 funcionários, mostra o pagamento de cada um e aplica um aumento percentual a todos. Atividade de programação orientada a objetos (UC6).

## Conceitos usados

- **Classe abstrata** `Funcionario`: guarda os dados comuns (nome, CPF, endereço, telefone e setor) e declara os métodos que cada tipo precisa ter.
- **Herança:** `FuncionarioAssalariado` (salário mensal) e `FuncionarioHorista` (horas × valor da hora).
- **Polimorfismo:** o vetor `Funcionario[] lista` guarda os dois tipos, e `lista[i].mostrarPagamento()` chama a versão certa de cada um.

## Como rodar

Abra no NetBeans e rode. A classe principal é `atividade2_uc6.Atividade2_UC6`.

## O que eu melhoraria hoje

- **Telefone como `int`:** um celular com DDD (ex. `51999998888`) passa do limite do `int` (2.147.483.647). O `nextInt()` dá erro e o programa para. Telefone deve ser `String`, como o CPF.
- **Sempre 10 funcionários:** o laço só termina depois de 10 cadastros. Eu perguntaria quantos são, ou usaria um `ArrayList` com a opção "sair".
- **Código repetido:** a leitura de nome, CPF, endereço, telefone e setor está escrita duas vezes. Um método `lerDadosComuns(Funcionario f)` resolveria.
- **Campo com o mesmo nome do método:** `totalReceber` é ao mesmo tempo um atributo e um método, o que confunde.
- **Atributos acessados direto:** o `main` faz `func.nome = ...`. Funciona porque está no mesmo pacote, mas getters e setters, ou um construtor, protegeriam melhor os dados.
- **Valores sem formatação:** o dinheiro aparece como `2750.0`. `String.format("R$ %.2f", valor)` mostra `R$ 2750,00`.
