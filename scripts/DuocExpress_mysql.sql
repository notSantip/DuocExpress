DROP DATABASE IF EXISTS duoc_express;
CREATE DATABASE duoc_express CHARACTER SET utfmb4 COLLATE utf8mb4_spanish_ci;
USE duoc_express;

CREATE TABLE tipo_envio (
    id_tipo INT NOT NULL,
    descripcion VARCHAR(30) NOT NULL,
    CONSTRAINT pk_tipo_envio PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipo_envio_descripcion UNIQUE (descripcion)
);
-- nivel_prioridad y retiro_en_tienda para la clase Liviano
-- costo_por_kg y requiere_maquina para la clase Pesado
CREATE TABLE envio (
    id INT NOT NULL AUTO_INCREMENT,
    id_tipo INT NOT NULL,
    costo_base INT NOT NULL,
    peso DECIMAL(10,2) NOT NULL,
    largo DECIMAL(10,2) NOT NULL,
    ancho DECIMAL(10,2) NOT NULL,
    codigo VARCHAR(60) NOT NULL,
    estado VARCHAR(60) NOT NULL,
    nivel_prioridad INT NULL,
    retiro_en_tienda BOOLEAN NULL,
    costo_por_kg INT NULL,
    requiere_maquina BOOLEAN NULL,
    CONSTRAINT pk_envio PRIMARY KEY (id),
    CONSTRAINT fk_envio_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_envio (id_tipo),
    CONSTRAINT ck_envio_costo_base CHECK (costo_base > 2499)
    CONSTRAINT ck_envio_peso CHECK(peso > 0),
    CONSTRAINT ck_envio_largo CHECK(largo > 0),
    CONSTRAINT ck_envio_ancho CHECK(ancho > 0),
    CONSTRAINT ck_envio_nivel_prioridad CHECK(nivel_prioridad BETWEEN 0 AND 10),
    CONSTRAINT ck_envio_costo_por_kg CHECK(costo_por_kg > 0)
),

INSERT INTO tipo_maquina(id_tipo, descripcion) VALUES (1, 'Liviano')
INSERT INTO tipo_maquina(id_tipo, descripcion) VALUES (2, 'Pesado')