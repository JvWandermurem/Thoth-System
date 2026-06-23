CREATE TABLE saldos_iniciais (
  id         SERIAL PRIMARY KEY,
  usuario_id INT       NOT NULL REFERENCES usuarios(id),
  banco_id   INT       NOT NULL REFERENCES bancos(id),
  valor      FLOAT     NOT NULL,
  referencia DATE      NOT NULL,
  criado_em  TIMESTAMP NOT NULL DEFAULT NOW(),
  UNIQUE(usuario_id, banco_id, referencia)
);

CREATE INDEX idx_saldos_usuario_banco_ref 
  ON saldos_iniciais(usuario_id, banco_id, referencia);