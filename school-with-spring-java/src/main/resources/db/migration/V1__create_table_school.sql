CREATE TABLE IF NOT EXISTS Cursos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    codigo VARCHAR(100) UNIQUE
);

CREATE TABLE IF NOT EXISTS Cursos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    codigo VARCHAR(100) UNIQUE
);

CREATE TABLE IF NOT EXISTS Professores (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    matricula INT UNIQUE
);

CREATE TABLE IF NOT EXISTS Alunos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    id_curso BIGINT,
    FOREIGN KEY (id_curso) REFERENCES Cursos(id)
);

CREATE TABLE IF NOT EXISTS Disciplinas (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    codigo VARCHAR(100) UNIQUE,
    id_curso BIGINT,
    FOREIGN KEY (id_curso) REFERENCES Cursos(id)
);

CREATE TABLE IF NOT EXISTS Alunos_Disciplinas (
    id_disciplinas BIGINT,
    id_alunos BIGINT,
    PRIMARY KEY (id_disciplinas, id_alunos),
    FOREIGN KEY (id_disciplinas) REFERENCES Disciplinas(id),
    FOREIGN KEY (id_alunos) REFERENCES Alunos(id)
);

CREATE TABLE IF NOT EXISTS Disciplinas_Professores (
    id_disciplinas BIGINT,
    id_professores BIGINT,
    PRIMARY KEY (id_disciplinas, id_professores),
    FOREIGN KEY (id_disciplinas) REFERENCES Disciplinas(id),
    FOREIGN KEY (id_professores) REFERENCES Professores(id)
);
