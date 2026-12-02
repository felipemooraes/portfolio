# Plataforma de jogos

Banco de dados de uma loja de jogos digitais, parecida com a Steam. Atividade da unidade de banco de dados (UC3).

## Modelo

- `Usuario`, `Desenvolvedora`, `Jogo` e `Categoria`.
- **`JogoCategoria`**: relação N:N, porque um jogo tem várias categorias e uma categoria tem vários jogos.
- **`Biblioteca`**: relação N:N entre usuário e jogo, com a data de aquisição. A chave primária é composta (`id_usuario`, `id_jogo`).

## O que o script faz

1. Cria o banco `PlataformaJogos` e as 6 tabelas.
2. Insere 10 usuários, 10 desenvolvedoras, 10 jogos e 10 categorias, além das ligações.
3. Faz consultas com filtro (`WHERE`), média (`AVG`) e soma com dois `JOIN` (quanto um usuário gastou na biblioteca).

## Como rodar

Abra `plataforma_jogos.sql` no MySQL Workbench e execute.

## O que eu melhoraria hoje

- **Erro de digitação:** `WHERE ano_funcacao > 2000` não roda, porque a coluna é `ano_fundacao`.
- **Exercícios sem resposta:** o fim do arquivo tem 4 enunciados em texto (jogo mais caro da Rockstar, jogos de RPG, biblioteca de cada usuário, jogos de estúdios dos EUA) que não são SQL e quebram a execução. Eu escreveria as consultas. Por exemplo:
  ```sql
  SELECT j.titulo, j.preco FROM Jogo j
  JOIN Desenvolvedora d ON d.id = j.id_desenvolvedora
  WHERE d.nome = 'Rockstar Games'
  ORDER BY j.preco DESC LIMIT 1;
  ```
- **Senha em texto puro:** a coluna `senha` guarda `senha123` como texto. Num sistema real, guarda-se só o hash da senha (bcrypt, por exemplo).
- **Maiúsculas:** as tabelas são criadas como `Usuario` e consultadas como `usuario`. Isso falha em MySQL no Linux.
- **Campos obrigatórios:** nome, e-mail e título aceitam `NULL`. Eu usaria `NOT NULL`.
