-- Sequence: seq_test_table
DROP SEQUENCE seq_test_table;

CREATE SEQUENCE seq_test_table
  INCREMENT 1
  MINVALUE 1
  MAXVALUE 9223372036854775807
  START 1
  CACHE 1;
ALTER TABLE seq_test_table OWNER TO postgres;

-- Sequence: seq_test_lob

DROP SEQUENCE seq_test_lob;

CREATE SEQUENCE seq_test_lob
  INCREMENT 1
  MINVALUE 1
  MAXVALUE 9223372036854775807
  START 1
  CACHE 1;
ALTER TABLE seq_test_lob OWNER TO postgres;
