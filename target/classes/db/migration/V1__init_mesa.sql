CREATE TABLE IF NOT EXISTS mesa (
    id_mesa      BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_mesa  INT         NOT NULL UNIQUE,
    capacidad    INT         NOT NULL,
    estado       VARCHAR(20) NOT NULL,
    ubicacion    VARCHAR(100)
);
