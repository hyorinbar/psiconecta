CREATE TABLE usuario (
    id              BIGSERIAL    PRIMARY KEY,
    nome            VARCHAR(120) NOT NULL,
    cpf             VARCHAR(11)  NOT NULL,
    data_nascimento DATE         NOT NULL,
    genero          VARCHAR(30)  NOT NULL,
    email           VARCHAR(120) NOT NULL,
    login           VARCHAR(50)  NOT NULL,
    senha           VARCHAR(100) NOT NULL,
    CONSTRAINT uk_usuario_cpf   UNIQUE (cpf),
    CONSTRAINT uk_usuario_login UNIQUE (login),
    CONSTRAINT uk_usuario_email UNIQUE (email)
);

CREATE TABLE paciente (
    id         BIGSERIAL PRIMARY KEY,
    usuario_id BIGINT    NOT NULL,
    CONSTRAINT uk_paciente_usuario UNIQUE (usuario_id),
    CONSTRAINT fk_paciente_usuario FOREIGN KEY (usuario_id) REFERENCES usuario (id)
);

CREATE TABLE psicologo (
    id         BIGSERIAL   PRIMARY KEY,
    usuario_id BIGINT      NOT NULL,
    crp        VARCHAR(20) NOT NULL,
    CONSTRAINT uk_psicologo_usuario UNIQUE (usuario_id),
    CONSTRAINT uk_psicologo_crp     UNIQUE (crp),
    CONSTRAINT fk_psicologo_usuario FOREIGN KEY (usuario_id) REFERENCES usuario (id)
);