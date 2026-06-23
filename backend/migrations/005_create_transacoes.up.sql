CREATE TABLE transacoes (
  id                   SERIAL PRIMARY KEY,
  usuario_id           INT       NOT NULL REFERENCES usuarios(id),
  banco_id             INT       NOT NULL REFERENCES bancos(id),
  categoria_id         INT       NOT NULL REFERENCES categorias(id),
  investimento_id      INT       REFERENCES investimentos(id),
  transferencia_par_id INT       REFERENCES transacoes(id),
  valor                FLOAT     NOT NULL,
  tipo                 VARCHAR(10) NOT NULL CHECK (tipo IN ('ENTRADA', 'SAIDA')),
  is_investimento      BOOLEAN   NOT NULL DEFAULT FALSE,
  data                 TIMESTAMP NOT NULL,
  texto_original       TEXT,
  criado_em            TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_transacoes_usuario ON transacoes(usuario_id);
CREATE INDEX idx_transacoes_data    ON transacoes(data);
CREATE INDEX idx_transacoes_banco   ON transacoes(banco_id);