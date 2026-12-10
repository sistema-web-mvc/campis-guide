CREATE TABLE local (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    tipo VARCHAR(100) NOT NULL,
    andar INT NOT NULL,
    coordenada_x DOUBLE,
    coordenada_y DOUBLE
);

CREATE TABLE caminho (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    origem BIGINT NOT NULL,
    destino BIGINT NOT NULL,
    distancia INT NOT NULL CHECK (distancia >= 0),
    CONSTRAINT fk_caminho_origem FOREIGN KEY (origem) REFERENCES local(id),
    CONSTRAINT fk_caminho_destino FOREIGN KEY (destino) REFERENCES local(id),
    CONSTRAINT chk_caminho_locais_diferentes CHECK (origem <> destino)
);

CREATE TABLE estudante (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    matricula VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    curso VARCHAR(100) NOT NULL
);


CREATE TABLE qrcode (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(100) NOT NULL UNIQUE,
    local_id BIGINT NOT NULL,
    CONSTRAINT fk_qrcode_local FOREIGN KEY (local_id) REFERENCES local(id)
);

CREATE TABLE caminho_ponto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    caminho_id BIGINT NOT NULL,
    ordem INT NOT NULL,
    coordenada_x DOUBLE NOT NULL,
    coordenada_y DOUBLE NOT NULL,
    CONSTRAINT fk_caminho_ponto FOREIGN KEY (caminho_id) REFERENCES caminho(id),
    CONSTRAINT uk_caminho_ponto_ordem UNIQUE (caminho_id, ordem),
    CONSTRAINT chk_caminho_ponto_x CHECK (coordenada_x >= 0 AND coordenada_x <= 100),
    CONSTRAINT chk_caminho_ponto_y CHECK (coordenada_y >= 0 AND coordenada_y <= 100)
);
