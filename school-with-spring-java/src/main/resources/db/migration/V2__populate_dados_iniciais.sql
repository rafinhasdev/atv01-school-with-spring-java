INSERT INTO Cursos (nome, codigo) VALUES
('Ciência da Computação', 'CC001'),
('Engenharia de Software', 'ES001'),
('Sistemas de Informação', 'SI001');

INSERT INTO Professores (nome, matricula) VALUES
('Carlos Silva', 1001),
('Ana Souza', 1002),
('Marcos Lima', 1003);

INSERT INTO Alunos (nome, id_curso) VALUES
('João Pedro', 1),
('Maria Clara', 1),
('Lucas Oliveira', 2),
('Fernanda Alves', 3);

INSERT INTO Disciplinas (nome, codigo, id_curso) VALUES
('Banco de Dados', 'BD101', 1),
('Programação Orientada a Objetos', 'POO101', 1),
('Engenharia de Requisitos', 'ER201', 2),
('Governança de TI', 'GT301', 3);

INSERT INTO Alunos_Disciplinas (id_disciplinas, id_alunos) VALUES
(1, 1),
(1, 2),
(2, 1),
(3, 3),
(4, 4);

INSERT INTO Disciplinas_Professores (id_disciplinas, id_professores) VALUES
(1, 1),
(2, 1),
(3, 2),
(4, 3);
