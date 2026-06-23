CREATE TABLE investimentos (
  id             SERIAL PRIMARY KEY,
  usuario_id     INT          NOT NULL REFERENCES usuarios(id),
  banco_id       INT          NOT NULL REFERENCES bancos(id),
  nome           VARCHAR(255) NOT NULL,
  percentual_cdi FLOAT        NOT NULL DEFAULT 100,
  data_aplicacao TIMESTAMP    NOT NULL,
  ativo          BOOLEAN      NOT NULL DEFAULT TRUE,
  criado_em      TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_investimentos_usuario ON investimentos(usuario_id);