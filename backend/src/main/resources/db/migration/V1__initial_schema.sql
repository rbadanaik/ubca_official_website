-- Initial POC schema placeholder.
-- Deliberately contains no finance, member, family, District/Region, or general membership entities.
-- Organization, leader, committee, and appointment entities will be added only after final schema approval.
CREATE TABLE IF NOT EXISTS application_migration_marker (
    id SMALLINT PRIMARY KEY,
    description VARCHAR(255) NOT NULL
);

INSERT INTO application_migration_marker (id, description)
VALUES (1, 'UBCA POC foundation initialized');

