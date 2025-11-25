-- Table: construction_orders (see entity: com.company.ciudadela.domain.ConstructionOrder)

-- Completed yesterday (CASA)
MERGE INTO construction_orders (type, coord_x, coord_y, status, requested_date, start_date, end_date)
KEY(coord_x, coord_y)
VALUES ('CASA', 1, 1, 'COMPLETED', DATEADD('DAY', -10, CURRENT_DATE), DATEADD('DAY', -9, CURRENT_DATE), DATEADD('DAY', -1, CURRENT_DATE));

-- In progress spanning today (LAGO)
MERGE INTO construction_orders (type, coord_x, coord_y, status, requested_date, start_date, end_date)
KEY(coord_x, coord_y)
VALUES ('LAGO', 2, 2, 'IN_PROGRESS', DATEADD('DAY', -2, CURRENT_DATE), DATEADD('DAY', -1, CURRENT_DATE), CURRENT_DATE);
MERGE INTO construction_orders (type, coord_x, coord_y, status, requested_date, start_date, end_date)
KEY(coord_x, coord_y)
VALUES ('LAGO', 5, 5, 'IN_PROGRESS', DATEADD('DAY', -2, CURRENT_DATE), DATEADD('DAY', -1, CURRENT_DATE), CURRENT_DATE);

-- Pending starting tomorrow (EDIFICIO)
MERGE INTO construction_orders (type, coord_x, coord_y, status, requested_date, start_date, end_date)
KEY(coord_x, coord_y)
VALUES ('EDIFICIO', 3, 3, 'PENDING', CURRENT_DATE, DATEADD('DAY', 1, CURRENT_DATE), DATEADD('DAY', 15, CURRENT_DATE));
MERGE INTO construction_orders (type, coord_x, coord_y, status, requested_date, start_date, end_date)
KEY(coord_x, coord_y)
VALUES ('EDIFICIO', 4, 4, 'PENDING', CURRENT_DATE, CURRENT_DATE, DATEADD('DAY', 15, CURRENT_DATE));

-- Initial inventory snapshot
MERGE INTO inventory (material, quantity) KEY(material) VALUES ('CE', 1000);
MERGE INTO inventory (material, quantity) KEY(material) VALUES ('GR', 1000);
MERGE INTO inventory (material, quantity) KEY(material) VALUES ('AR', 1000);
MERGE INTO inventory (material, quantity) KEY(material) VALUES ('MA', 1000);
MERGE INTO inventory (material, quantity) KEY(material) VALUES ('AD', 1000);

-- Users are seeded by UserSeeder (reactive) with bcrypt; no user rows here
-- Default users (plain passwords; AuthController accepts plain or bcrypt)
MERGE INTO users (username, password, roles) KEY(username) VALUES ('admin', '$2a$10$43TKdd7qWN/1ycsgnK9IrebSgOx0ZyOof385HcKc6/1Vj9rfOmwmq', 'ADMIN');
MERGE INTO users (username, password, roles) KEY(username) VALUES ('employer', '$2a$10$fNX6aiDUn17Rb8PKqPlAluJYbcCcwTis.wuZzO9/EDIGkbV2NL7Si', 'EMPLOYER');
MERGE INTO users (username, password, roles) KEY(username) VALUES ('client', '$2a$10$hBf2SInY2zfZYRferwbbHeV0eEQL4Su17Usi1/E73iN3FKO7sZZma', 'CLIENT');
