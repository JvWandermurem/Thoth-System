CREATE TABLE bancos (
  id     SERIAL PRIMARY KEY,
  nome   VARCHAR(100) NOT NULL,
  codigo VARCHAR(50)  NOT NULL UNIQUE
);

INSERT INTO bancos (nome, codigo) VALUES
  ('Itaú',        'ITAU'),
  ('Santander',   'SANTANDER'),
  ('Bradesco',    'BRADESCO'),
  ('XP Investimentos', 'XP'),
  ('Wize',        'WIZE'),
  ('iFood',       'IFOOD'),
  ('Caixa',       'CAIXA'),
  ('BTG Pactual', 'BTG'),
  ('Nubank',      'NUBANK');