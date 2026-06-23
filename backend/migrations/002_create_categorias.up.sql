CREATE TABLE categorias (
  id     SERIAL PRIMARY KEY,
  nome   VARCHAR(100) NOT NULL,
  codigo VARCHAR(50)  NOT NULL UNIQUE
);

INSERT INTO categorias (nome, codigo) VALUES
  ('Alimentação',  'ALIMENTACAO'),
  ('Transporte',   'TRANSPORTE'),
  ('Delivery',     'DELIVERY'),
  ('Lazer',        'LAZER'),
  ('Saúde',        'SAUDE'),
  ('Educação',     'EDUCACAO'),
  ('Salário',      'SALARIO'),
  ('Freelance',    'FREELA'),
  ('Investimento', 'INVESTIMENTO'),
  ('Transferência','TRANSFERENCIA'),
  ('Outro',        'OUTRO');