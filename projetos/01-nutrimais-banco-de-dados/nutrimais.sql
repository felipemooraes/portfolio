-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

CREATE SCHEMA IF NOT EXISTS `NutriMais2` DEFAULT CHARACTER SET utf8 ;
USE `NutriMais2` ;

-- -----------------------------------------------------
-- Table `NutriMais`.`Plano alimentar`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `NutriMais2`.`Plano alimentar` (
  `idPlano alimentar` INT NOT NULL,
  `Horário` VARCHAR(45) NULL,
  `Alimentos` VARCHAR(45) NULL,
  `Quantidades` VARCHAR(45) NULL,
  `Possíveis substituições` VARCHAR(45) NULL,
  PRIMARY KEY (`idPlano alimentar`));

-- -----------------------------------------------------
-- Table `NutriMais`.`Clientes`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `NutriMais2`.`Clientes` (
  `idClientes` INT NOT NULL AUTO_INCREMENT,
  `Nome` VARCHAR(100) NULL,
  `Endereço` VARCHAR(45) NULL,
  `CPF` VARCHAR(45) NULL,
  `Nascimento` DATE NULL,
  `Observações` VARCHAR(80) NULL,
  `Email` VARCHAR(45) NULL,
  `Plano alimentar_idPlano alimentar` INT NOT NULL,
  PRIMARY KEY (`idClientes`),
  INDEX `fk_Clientes_Plano alimentar1_idx` (`Plano alimentar_idPlano alimentar` ASC) VISIBLE,
  CONSTRAINT `fk_Clientes_Plano alimentar1`
    FOREIGN KEY (`Plano alimentar_idPlano alimentar`)
    REFERENCES `NutriMais2`.`Plano alimentar` (`idPlano alimentar`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `NutriMais`.`Ficha clínica`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `NutriMais2`.`Ficha clínica` (
  `idFicha clínica` INT NOT NULL,
  `Nome cliente` VARCHAR(100) NULL,
  `Idade` INT NULL,
  `Peso` DECIMAL(6,3) NULL,
  `Altura` DECIMAL(3,2) NULL,
  `Índice de gordura` VARCHAR(45) NULL,
  `Exercício/semana` INT NULL,
  `Objetivo` VARCHAR(100) NULL,
  `Observações` VARCHAR(45) NULL,
  `Clientes_idClientes` INT NOT NULL,
  PRIMARY KEY (`idFicha clínica`),
  INDEX `fk_Ficha clínica_Clientes_idx` (`Clientes_idClientes` ASC) VISIBLE,
  CONSTRAINT `fk_Ficha clínica_Clientes`
    FOREIGN KEY (`Clientes_idClientes`)
    REFERENCES `NutriMais2`.`Clientes` (`idClientes`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION);

-- -----------------------------------------------------
-- Table `NutriMais`.`Nutricionista`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `NutriMais2`.`Nutricionista` (
  `idNutricionista` INT NOT NULL,
  `Nome` VARCHAR(60) NULL,
  `CPF` VARCHAR(45) NULL,
  `Área de atuação` VARCHAR(60) NULL,
  PRIMARY KEY (`idNutricionista`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `NutriMais`.`Consultas`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `NutriMais2`.`Consultas` (
  `idConsultas` INT NOT NULL,
  `Nutricionista` VARCHAR(45) NULL,
  `Local` VARCHAR(45) NULL,
  `Data e horário` DATETIME NULL,
  `Clientes_idClientes` INT NOT NULL,
  `Nutricionista_idNutricionista` INT NOT NULL,
  PRIMARY KEY (`idConsultas`),
  INDEX `fk_Consultas_Clientes1_idx` (`Clientes_idClientes` ASC) VISIBLE,
  INDEX `fk_Consultas_Nutricionista1_idx` (`Nutricionista_idNutricionista` ASC) VISIBLE,
  CONSTRAINT `fk_Consultas_Clientes1`
    FOREIGN KEY (`Clientes_idClientes`)
    REFERENCES `NutriMais2`.`Clientes` (`idClientes`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Consultas_Nutricionista1`
    FOREIGN KEY (`Nutricionista_idNutricionista`)
    REFERENCES `NutriMais2`.`Nutricionista` (`idNutricionista`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `NutriMais`.`Relatórios`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `NutriMais2`.`Relatórios` (
  `idRelatórios` INT NOT NULL,
  `Nome cliente` VARCHAR(45) NULL,
  `Data` DATETIME NULL,
  `Relatório` VARCHAR(400) NULL,
  `Nutricionista_idNutricionista` INT NOT NULL,
  `Clientes_idClientes` INT NOT NULL,
  PRIMARY KEY (`idRelatórios`),
  INDEX `fk_Relatórios_Nutricionista1_idx` (`Nutricionista_idNutricionista` ASC) VISIBLE,
  INDEX `fk_Relatórios_Clientes1_idx` (`Clientes_idClientes` ASC) VISIBLE,
  CONSTRAINT `fk_Relatórios_Nutricionista1`
    FOREIGN KEY (`Nutricionista_idNutricionista`)
    REFERENCES `NutriMais2`.`Nutricionista` (`idNutricionista`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Relatórios_Clientes1`
    FOREIGN KEY (`Clientes_idClientes`)
    REFERENCES `NutriMais2`.`Clientes` (`idClientes`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

ALTER TABLE clientes DROP FOREIGN KEY `fk_Clientes_Plano alimentar1`;
ALTER TABLE clientes DROP COLUMN `Plano alimentar_idPlano alimentar`;
ALTER TABLE `plano alimentar` ADD COLUMN `clientes_idClientes` INT NOT NULL;
ALTER TABLE `plano alimentar` ADD CONSTRAINT `fk_plano_clientes` 
    FOREIGN KEY (`clientes_idClientes`) REFERENCES `clientes` (`idClientes`);
    

INSERT INTO clientes (Nome, Endereço, CPF, Nascimento, Observações, Email) VALUES ("Maria da Rosa", "Rua Coronel Filho 603", "20312364557", 
'2000-04-18', "-","mariaarosa@gmail.com");
INSERT INTO clientes (Nome, Endereço, CPF, Nascimento, Observações, Email) 
VALUES 
	('José Alencar', 'Av. Paulista 1200, Ap 42', '34098712355', '1985-11-04', 'Cliente prefere atendimento no período da tarde', 'jose.alencar@email.com'),
	('Mariana Souza', 'Rua das Flores 75', '45512378900', '1997-08-22', '-', 'mari.souza@email.com'),
	('Carlos Eduardo', 'Alameda dos Anjos 310', '12345678911', '1990-01-15', 'Restrição a glúten e lactose', 'cadu.silva@email.com'),
	('Fernanda Lima', 'Rua Silva Jardim 889', '98765432100', '2003-05-30', '-', 'fernanda.lima@email.com');


ALTER TABLE nutricionista CHANGE COLUMN `Área de atuação` area_atuacao VARCHAR(100);
INSERT INTO nutricionista (idNutricionista, Nome, CPF, area_atuacao) VALUES (1, "Patrícia da Costa", "12034565409", "Especialista em nutrição de idosos");
INSERT INTO nutricionista (idNutricionista, Nome, CPF, area_atuacao) 
VALUES 
	(2, 'Ricardo Mendes', '23045678912', 'Nutrição Esportiva e Performance'),
	(3, 'Camila Rocha', '34056789023', 'Nutrição Clínica e Doenças Crônicas'),
	(4, 'Gustavo Antunes', '45067890134', 'Nutrição Comportamental e Transtornos Alimentares'),
	(5, 'Juliana Ferraz', '56078901245', 'Nutrição Materno-Infantil e Gestantes');


ALTER TABLE consultas CHANGE COLUMN `Data e horário` data_horario DATETIME;

INSERT INTO consultas(idConsultas, Nutricionista, Local, data_horario, Clientes_idClientes, Nutricionista_idNutricionista)
VALUES (1, 'Patrícia da Costa', 'Online', '2026-06-15 14:30:00', 5, 4);
INSERT INTO consultas(idConsultas, Nutricionista, Local, data_horario, Clientes_idClientes, Nutricionista_idNutricionista)
VALUES 
	(2, 'Ricardo Mendes', 'Consultório Central', '2026-06-16 10:00:00', 1, 2),
	(3, 'Camila Rocha', 'Online', '2026-06-16 16:15:00', 2, 3),
	(4, 'Gustavo Antunes', 'Clínica Vida', '2026-06-17 09:30:00', 3, 4),
	(6, 'Juliana Ferraz', 'Online', '2026-06-17 14:00:00', 4, 5);


RENAME TABLE `ficha clínica` TO ficha_clinica;

ALTER TABLE ficha_clinica CHANGE COLUMN `idFicha clínica` idFicha_clinica int;
ALTER TABLE ficha_clinica CHANGE COLUMN `Nome cliente` nome_cliente VARCHAR(50);
ALTER TABLE ficha_clinica CHANGE COLUMN `Índice de gordura` indice_gordura VARCHAR(20);
ALTER TABLE ficha_clinica CHANGE COLUMN `Exercício/semana` exercicio_freq VARCHAR(30);
ALTER TABLE ficha_clinica CHANGE COLUMN `Observações` observacao VARCHAR(100);
ALTER TABLE ficha_clinica MODIFY COLUMN idFicha_clinica INT AUTO_INCREMENT;

INSERT INTO ficha_clinica(nome_cliente, Idade, Peso, Altura, indice_gordura, exercicio_freq, Objetivo, observacao, Clientes_idClientes) 
VALUES ('Maria da Rosa', 45, 68.80, 1.65, '10%', '3x/semana', 'Queima de gordura', "-", 1);
INSERT INTO ficha_clinica(nome_cliente, Idade, Peso, Altura, indice_gordura, exercicio_freq, Objetivo, observacao, Clientes_idClientes) 
VALUES 
	('José Alencar', 41, 85.20, 1.78, '22%', '2x/semana', 'Ganho de massa muscular', '-', 2),
	('Mariana Souza', 29, 58.50, 1.62, '18%', '5x/semana', 'Condicionamento físico', '-', 3),
	('Carlos Eduardo', 36, 92.00, 1.81, '28%', 'Nenhum', 'Perda de peso', 'Apresenta dores no joelho direito', 4),
	('Fernanda Lima', 23, 52.10, 1.58, '14%', '4x/semana', 'Hipertrofia', '-', 5);

RENAME TABLE `plano alimentar` TO plano_alimentar;

ALTER TABLE plano_alimentar CHANGE COLUMN `idPlano alimentar` idPlano_alimentar INT AUTO_INCREMENT;
ALTER TABLE plano_alimentar CHANGE COLUMN `Horário` horario TIME;
ALTER TABLE plano_alimentar CHANGE COLUMN `Possíveis substituições` possiveis_substituicoes VARCHAR(50);

INSERT INTO plano_alimentar (horario, Alimentos, Quantidades, possiveis_substituicoes, clientes_idClientes)
VALUES 
	('07:00:00', 'Ovo mexido e torrada integral', '2 unidades e 1 fatia', 'Tapioca com queijo branco', 1),
	('10:00:00', 'Iogurte natural com aveia', '1 pote e 1 colher de sopa', 'Mix de castanhas', 2),
	('12:30:00', 'Arroz integral, feijão e frango', '3 colheres, 1 concha, 120g', 'Patinho moído ou peixe', 3),
	('16:00:00', 'Banana com canela e whey', '1 unidade e 1 scoop', 'Barra de proteína isolada', 4),
	('19:30:00', 'Salada verde e filé de tilápia', 'À vontade e 150g', 'Omelete com legumes', 5);


RENAME TABLE `relatórios` TO relatorios;

ALTER TABLE relatorios 
	CHANGE COLUMN `idRelatórios` idRelatorios INT AUTO_INCREMENT,
	CHANGE COLUMN `Nome cliente` nome_cliente VARCHAR(50),
    CHANGE COLUMN `Relatório` relatorio VARCHAR (400);
    
INSERT INTO relatorios(nome_cliente, Data, relatorio, Nutricionista_idNutricionista, Clientes_idClientes) VALUES ('Maria da Rosa', '2026-02-05 11:10:00', '...', 1, 1);
INSERT INTO relatorios(nome_cliente, Data, relatorio, Nutricionista_idNutricionista, Clientes_idClientes) 
VALUES 
	('José Alencar', '2026-03-10 09:30:00', 'Paciente relatou melhora na disposição. Segue firme na dieta de ganho de massa.', 2, 2),
	('Mariana Souza', '2026-03-12 14:15:00', 'Reduziu o percentual de gordura. Ajustado o plano para aumentar os carboidratos complexos.', 3, 3),
	('Carlos Eduardo', '2026-03-15 11:00:00', 'Ainda sente dificuldades em manter o jejum, mas reduziu o consumo de ultraprocessados.', 4, 4),
	('Fernanda Lima', '2026-03-18 16:45:00', 'Bateu as metas de hipertrofia do mês. Ótima adesão ao plano alimentar.', 5, 5),
	('Maria da Rosa', '2026-03-20 10:00:00', 'Retorno da paciente. Peso estabilizado, relatou leve cansaço no final do dia. Ajuste de micronutrientes feito.', 1, 1);


SELECT * FROM clientes;
SELECT * FROM consultas;
SELECT * FROM ficha_clinica;
SELECT * FROM nutricionista;
SELECT * FROM plano_alimentar;
SELECT * FROM relatorios;

SELECT Nome FROM clientes WHERE idClientes = 1;
SELECT Nutricionista, Local FROM consultas WHERE idConsultas = 1;
SELECT nome_cliente, Idade, Peso, observacao FROM ficha_clinica WHERE idFicha_clinica = 4;
SELECT Nome, area_atuacao FROM nutricionista WHERE idNutricionista > 1;
SELECT horario, Alimentos FROM plano_alimentar WHERE idPlano_alimentar = 5-2;
SELECT nome_cliente, relatorio, Data FROM relatorios WHERE idRelatorios < 100;

UPDATE clientes SET Nome  = 'Maria Eduarda da Rosa' WHERE idClientes = 1;
UPDATE consultas SET data_horario = '2025-02-24 10:20:32' WHERE idConsultas = 3;
UPDATE ficha_clinica SET Peso = 120 WHERE idFicha_clinica = 4;
UPDATE nutricionista SET CPF = '044.534.645-09' WHERE idNutricionista = 2;
UPDATE plano_alimentar SET  possiveis_substituicoes = 'Pizza de chocolate e milkshake' WHERE idPlano_alimentar = 2;
UPDATE relatorios SET Nutricionista_idNutricionista = 1 WHERE idRelatorios = 5;


DELETE FROM relatorios WHERE Clientes_idClientes = 4;
DELETE FROM plano_alimentar WHERE clientes_idClientes = 4;
DELETE FROM ficha_clinica WHERE Clientes_idClientes = 4;
DELETE FROM consultas WHERE Clientes_idClientes = 4;
DELETE FROM clientes WHERE idClientes = 4;
DELETE FROM consultas WHERE Nutricionista_idNutricionista = 2;
DELETE FROM relatorios WHERE Nutricionista_idNutricionista = 2;
DELETE FROM nutricionista WHERE idNutricionista = 2;

DROP DATABASE nutrimais2;

