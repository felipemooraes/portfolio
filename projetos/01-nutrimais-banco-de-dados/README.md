# NutriMais: banco de dados de uma clínica de nutrição

Projeto Integrador do curso. O NutriMais é um sistema para uma clínica de nutrição, usado por gerente, nutricionistas e clientes. Esta parte é o **banco de dados**.

## Arquivos

- `diagrama-er-nutrimais.mwb`: diagrama entidade-relacionamento (abre no MySQL Workbench).
- `nutrimais.sql`: cria o esquema, ajusta as tabelas e insere dados de teste.

## O que o script faz

1. Cria 6 tabelas: `Clientes`, `Plano alimentar`, `Ficha clínica`, `Nutricionista`, `Consultas` e `Relatórios`, ligadas por chaves estrangeiras.
2. Ajusta o modelo depois de criado:
   - Troca o sentido da relação entre cliente e plano alimentar: o plano passa a apontar para o cliente.
   - Renomeia colunas com espaço e acento para nomes sem espaço (`data_horario`, `area_atuacao`, `ficha_clinica`).
3. Insere clientes, nutricionistas e consultas de exemplo. Os dados são fictícios.

## Como rodar

No MySQL Workbench: **File > Open SQL Script**, escolher `nutrimais.sql` e executar tudo (raio).

## O que eu melhoraria hoje

- **Nome do esquema:** o script cria `NutriMais2`, mas os comentários falam em `NutriMais`. Eu escolheria um nome só.
- **Maiúsculas nos nomes das tabelas:** as tabelas são criadas como `Clientes` e alteradas como `clientes`. Isso funciona no Windows, mas falha num servidor MySQL em Linux, que diferencia maiúsculas de minúsculas.
- **Nomes com espaço e acento:** `Plano alimentar` e `idFicha clínica` exigem crase em toda consulta. O próprio script já começou a corrigir isso; eu faria a correção desde o `CREATE TABLE`.
- **Dados repetidos:** `Consultas` guarda o nome do nutricionista e também o `id`. Isso permite inconsistência, e ela aparece nos dados: a consulta 1 diz "Patrícia da Costa", mas aponta para o nutricionista 4 (Gustavo Antunes). Eu deixaria só o `id` e buscaria o nome com `JOIN`. O mesmo vale para `Nome cliente` em `Ficha clínica` e `Relatórios`.
- **Chaves sem `AUTO_INCREMENT`:** só `Clientes` gera o `id` sozinho. Nas outras tabelas, o `id` é digitado à mão.
- **Tamanho dos campos:** `Alimentos VARCHAR(45)` é curto para um plano alimentar. Eu usaria `TEXT` ou uma tabela de itens do plano.
