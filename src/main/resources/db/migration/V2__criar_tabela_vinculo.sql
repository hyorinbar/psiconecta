CREATE TABLE vinculo (
    id               BIGSERIAL   PRIMARY KEY,
    paciente_id      BIGINT      NOT NULL,
    psicologo_id     BIGINT      NOT NULL,
    status           VARCHAR(20) NOT NULL,
    data_solicitacao TIMESTAMP   NOT NULL,
    data_resposta    TIMESTAMP,
    CONSTRAINT fk_vinculo_paciente  FOREIGN KEY (paciente_id)  REFERENCES paciente (id),
    CONSTRAINT fk_vinculo_psicologo FOREIGN KEY (psicologo_id) REFERENCES psicologo (id)
);

-- última barreira no banco: um paciente só tem 1 vínculo ativo
CREATE UNIQUE INDEX uk_vinculo_ativo_por_paciente
    ON vinculo (paciente_id) WHERE status = 'ATIVO';

-- e não repete o mesmo par com vínculo pendente ou ativo
CREATE UNIQUE INDEX uk_vinculo_par_em_aberto
    ON vinculo (paciente_id, psicologo_id) WHERE status IN ('PENDENTE', 'ATIVO');