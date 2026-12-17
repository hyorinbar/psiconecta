
CREATE TABLE registro_humor (
    id BIGSERIAL PRIMARY KEY,
    paciente_id BIGINT NOT NULL,
    humor VARCHAR(20) NOT NULL,
    descricao TEXT,
    data_registro TIMESTAMP NOT NULL,

    CONSTRAINT fk_registro_humor_paciente
        FOREIGN KEY (paciente_id)
        REFERENCES paciente (id)
);


