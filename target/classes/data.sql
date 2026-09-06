-- Optional seed data. Enable by adding:
--   spring.sql.init.mode=always
-- to application.properties (with ddl-auto=update, run this manually the first time
-- if you don't want Spring re-running it every start).

INSERT INTO categories (name, type) VALUES
  ('Salary', 'INCOME'),
  ('Freelance', 'INCOME'),
  ('Other Income', 'INCOME'),
  ('Groceries', 'EXPENSE'),
  ('Rent', 'EXPENSE'),
  ('Utilities', 'EXPENSE'),
  ('Entertainment', 'EXPENSE'),
  ('Transport', 'EXPENSE'),
  ('Healthcare', 'EXPENSE'),
  ('Miscellaneous', 'EXPENSE');
