-- create application user & db
DO $$
BEGIN
  IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'bizflex') THEN
    CREATE ROLE bizflex LOGIN PASSWORD 'bizflex';
  END IF;
END$$;

CREATE DATABASE bizflex OWNER bizflex;
GRANT ALL PRIVILEGES ON DATABASE bizflex TO bizflex;

-- create keycloak user & db
DO $$
BEGIN
  IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'keycloak') THEN
    CREATE ROLE keycloak LOGIN PASSWORD 'keycloak';
  END IF;
END$$;

CREATE DATABASE keycloak OWNER keycloak;
GRANT ALL PRIVILEGES ON DATABASE keycloak TO keycloak;
