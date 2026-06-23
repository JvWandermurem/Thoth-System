CREATE TABLE usuarios (
  id               SERIAL PRIMARY KEY,
  nome             VARCHAR(100) NOT NULL,
  email            VARCHAR(255) NOT NULL UNIQUE,
  senha_hash       VARCHAR(255) NOT NULL,
  telegram_chat_id VARCHAR(100),
  dia_resumo       INT          NOT NULL DEFAULT 0,
  hora_resumo      VARCHAR(5)   NOT NULL DEFAULT '20:00',
  ativo            BOOLEAN      NOT NULL DEFAULT TRUE,
  criado_em        TIMESTAMP    NOT NULL DEFAULT NOW()
);