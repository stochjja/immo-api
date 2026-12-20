ALTER TABLE mutation RENAME COLUMN nombre_pieces TO nombre_pieces_principales;
ALTER TABLE mutation ADD COLUMN id_mutation      VARCHAR(30);
ALTER TABLE mutation ADD COLUMN adresse_numero   INTEGER;
ALTER TABLE mutation ADD COLUMN adresse_suffixe  VARCHAR(5);
ALTER TABLE mutation ADD COLUMN adresse_nom_voie VARCHAR(100);
ALTER TABLE mutation ADD COLUMN id_parcelle      VARCHAR(14);
ALTER TABLE mutation ADD COLUMN nature_culture   VARCHAR(50);
ALTER TABLE mutation ADD COLUMN latitude         DOUBLE PRECISION;
ALTER TABLE mutation ADD COLUMN longitude        DOUBLE PRECISION;