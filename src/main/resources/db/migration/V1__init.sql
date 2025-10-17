-- PostgreSQL init schema

CREATE TABLE departments
(
    id   BIGINT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE addresses
(
    id          BIGINT PRIMARY KEY,
    street      VARCHAR(255) NOT NULL,
    city        VARCHAR(255) NOT NULL,
    postal_code VARCHAR(255) NOT NULL
);

CREATE TABLE projects
(
    id           BIGSERIAL PRIMARY KEY,
    name         VARCHAR(255) NOT NULL
);

CREATE TABLE employees
(
    id             BIGSERIAL PRIMARY KEY,
    employee_id    VARCHAR(255) NOT NULL UNIQUE,
    name           VARCHAR(255) NOT NULL,
    email          VARCHAR(255) NOT NULL UNIQUE,
    phone          VARCHAR(50)  NOT NULL UNIQUE,
    job_title      VARCHAR(255) NOT NULL,
    hire_date      DATE         NOT NULL,
    salary         FLOAT,
    address_id     BIGINT,
    department_id  BIGINT       NOT NULL,
    manager_id     BIGINT,
    CONSTRAINT fk_employee_address    FOREIGN KEY (address_id)    REFERENCES addresses (id),
    CONSTRAINT fk_employee_department FOREIGN KEY (department_id) REFERENCES departments (id),
    CONSTRAINT fk_employee_manager    FOREIGN KEY (manager_id)    REFERENCES employees (id)
);

CREATE TABLE employee_projects
(
    employee_id BIGINT NOT NULL,
    project_id  BIGINT NOT NULL,
    PRIMARY KEY (employee_id, project_id),
    CONSTRAINT fk_employee_projects_employee FOREIGN KEY (employee_id) REFERENCES employees (id),
    CONSTRAINT fk_employee_projects_project  FOREIGN KEY (project_id)  REFERENCES projects (id)
);

-- Helpful indexes
CREATE INDEX idx_employees_department_id ON employees (department_id);
CREATE INDEX idx_employees_address_id    ON employees (address_id);
CREATE INDEX idx_employees_manager_id    ON employees (manager_id);
CREATE INDEX idx_employees_hire_date     ON employees (hire_date);
CREATE INDEX idx_employee_projects_project_id ON employee_projects (project_id);
