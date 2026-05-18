-- 1. Criação do Banco de Dados
CREATE DATABASE SEI_DB;
USE SEI_DB;

-- 2. Criação da Tabela TURMAS
CREATE TABLE TURMAS (
    id_TURMAS INT AUTO_INCREMENT,
    nome_turma VARCHAR(45) NOT NULL,
    ano_letivo YEAR NOT NULL,
    PRIMARY KEY (id_TURMAS)
);

-- 3. Criação da Tabela PROFESSORES
CREATE TABLE PROFESSORES (
    id_PROFESSORES INT AUTO_INCREMENT,
    nome VARCHAR(45) NOT NULL,
    cpf VARCHAR(45) NOT NULL,
    area_atuacao VARCHAR(45),
    PRIMARY KEY (id_PROFESSORES)
);

-- 4. Criação da Tabela ALUNOS (com vínculo à TURMAS)
CREATE TABLE ALUNOS (
    id_ALUNOS INT AUTO_INCREMENT,
    nome_completo VARCHAR(45) NOT NULL,
    data_nascimento DATE NOT NULL,
    nome_responsaveis VARCHAR(45),
    cpf VARCHAR(45),
    telefone VARCHAR(45),
    TURMAS_id_TURMAS INT NOT NULL,
    PRIMARY KEY (id_ALUNOS),
    FOREIGN KEY (TURMAS_id_TURMAS) REFERENCES TURMAS(id_TURMAS)
);

-- 5. Criação da Tabela DISCIPLINA (com vínculo a PROFESSORES)
CREATE TABLE DISCIPLINA (
    id_DISCIPLINA INT AUTO_INCREMENT,
    nome_disciplina VARCHAR(45) NOT NULL,
    PROFESSORES_id_PROFESSORES INT NOT NULL,
    PRIMARY KEY (id_DISCIPLINA),
    FOREIGN KEY (PROFESSORES_id_PROFESSORES) REFERENCES PROFESSORES(id_PROFESSORES)
);

-- 6. Criação da Tabela NOTAS_FREQUENCIA (com vínculo a DISCIPLINA e ALUNOS)
CREATE TABLE NOTAS_FREQUENCIA (
    id_NOTAS_FREQUENCIA INT AUTO_INCREMENT,
    nota DECIMAL(4,2),
    faltas INT,
    bimestre VARCHAR(45),
    DISCIPLINA_id_DISCIPLINA INT NOT NULL,
    ALUNOS_id_ALUNOS INT NOT NULL,
    PRIMARY KEY (id_NOTAS_FREQUENCIA),
    FOREIGN KEY (DISCIPLINA_id_DISCIPLINA) REFERENCES DISCIPLINA(id_DISCIPLINA),
    FOREIGN KEY (ALUNOS_id_ALUNOS) REFERENCES ALUNOS(id_ALUNOS)
);
-- Inserindo uma Turma
INSERT INTO TURMAS (nome_turma, ano_letivo) VALUES ('1º Ano Fundamental', 2026);

-- Inserindo um Professor
INSERT INTO PROFESSORES (nome, cpf, area_atuacao) VALUES ('Ana Maria', '123.456.789-00', 'Pedagogia');

-- Inserindo um Aluno vinculado à turma 1
INSERT INTO ALUNOS (nome_completo, data_nascimento, nome_responsaveis, cpf, telefone, TURMAS_id_TURMAS) 
VALUES ('Pedro Henrique', '2019-05-10', 'Mariana Silva', '987.654.321-11', '(11) 99999-8888', 1);

-- Inserindo uma Disciplina vinculada ao professor 1
INSERT INTO DISCIPLINA (nome_disciplina, PROFESSORES_id_PROFESSORES) VALUES ('Matemática', 1);

-- Inserindo nota e falta para o aluno 1 na disciplina 1
INSERT INTO NOTAS_FREQUENCIA (nota, faltas, bimestre, DISCIPLINA_id_DISCIPLINA, ALUNOS_id_ALUNOS) 
VALUES (9.50, 2, '1º Bimestre', 1, 1);
