CREATE TABLE mutation
(
    id                  BIGSERIAL PRIMARY KEY,
    date_mutation       DATE         NOT NULL,
    nature_mutation     VARCHAR(50),
    valeur_fonciere     NUMERIC(14, 2),
    code_postal         VARCHAR(5),
    code_commune        VARCHAR(5)   NOT NULL,
    nom_commune         VARCHAR(100) NOT NULL,
    code_departement    VARCHAR(3)   NOT NULL,
    type_local          VARCHAR(50),
    surface_reelle_bati INTEGER,
    nombre_pieces       INTEGER,
    surface_terrain     INTEGER
);