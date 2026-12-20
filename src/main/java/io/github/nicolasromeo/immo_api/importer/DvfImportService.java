package io.github.nicolasromeo.immo_api.importer;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

@Service
public class DvfImportService {
    private static final Logger log = LoggerFactory.getLogger(DvfImportService.class);
    private static final int BATCH_SIZE = 5_000;
    private static final String INSERT = """
            INSERT INTO mutation (id_mutation, date_mutation, nature_mutation, valeur_fonciere,
                adresse_numero, adresse_suffixe, adresse_nom_voie, code_postal, code_commune,
                nom_commune, code_departement, id_parcelle, type_local, surface_reelle_bati,
                nombre_pieces_principales, nature_culture, surface_terrain, latitude, longitude)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private final JdbcTemplate jdbcTemplate;

    public DvfImportService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public long importFile(Path file) throws IOException {
        long start = System.nanoTime();
        long total = readFromFile(file);
        logSummary(total, start);
        return total;
    }

    private long readFromFile(Path file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(open(file), StandardCharsets.UTF_8))) {
            reader.mark(65_536);
            char delimiter = reader.readLine().contains("\t") ? '\t' : ',';
            reader.reset();

            CSVFormat format = CSVFormat.DEFAULT.builder()
                    .setDelimiter(delimiter).setHeader().setSkipHeaderRecord(true).get();
            return parseReader(reader, format);
        }
    }

    private InputStream open(Path file) throws IOException {
        InputStream is = Files.newInputStream(file);
        return file.toString().endsWith(".gz") ? new GZIPInputStream(is) : is;
    }

    private long parseReader(BufferedReader reader, CSVFormat format) throws IOException {
        List<Object[]> batch = new ArrayList<>(BATCH_SIZE);
        long total = 0;
        try (CSVParser parser = format.parse(reader)) {
            for (CSVRecord r : parser) {
                batch.add(toRow(r));
                if (batch.size() == BATCH_SIZE) {
                    total += flush(batch);
                    log.info("{} rows imported", total);
                }
            }
        }
        total += flush(batch);
        return total;
    }

    private Object[] toRow(CSVRecord r) {
        return new Object[]{
                text(r, "id_mutation"), date(r), text(r, "nature_mutation"),
                decimal(r, "valeur_fonciere"), integer(r, "adresse_numero"),
                text(r, "adresse_suffixe"), text(r, "adresse_nom_voie"), text(r, "code_postal"),
                text(r, "code_commune"), text(r, "nom_commune"), text(r, "code_departement"),
                text(r, "id_parcelle"), text(r, "type_local"), integer(r, "surface_reelle_bati"),
                integer(r, "nombre_pieces_principales"), text(r, "nature_culture"),
                integer(r, "surface_terrain"), decimal(r, "latitude"), decimal(r, "longitude")
        };
    }

    private int flush(List<Object[]> batch) {
        if (batch.isEmpty()) {
            return 0;
        }
        jdbcTemplate.batchUpdate(INSERT, batch);
        int inserted = batch.size();
        batch.clear();
        return inserted;
    }

    private void logSummary(long total, long startNanos) {
        double seconds = (System.nanoTime() - startNanos) / 1e9;
        log.info("Import done: {} rows in {} s ({} rows/s)", total,
                String.format("%.1f", seconds), Math.round(total / Math.max(seconds, 0.001)));
    }

    private static String text(CSVRecord r, String col) {
        String v = r.get(col);
        return v == null || v.isBlank() ? null : v.trim();
    }

    private static BigDecimal decimal(CSVRecord r, String col) {
        String v = text(r, col);
        return v == null ? null : new BigDecimal(v);
    }

    private static Integer integer(CSVRecord r, String col) {
        BigDecimal d = decimal(r, col);
        return d == null ? null : d.intValue();
    }

    private static LocalDate date(CSVRecord r) {
        String v = text(r, "date_mutation");
        return v == null ? null : LocalDate.parse(v);
    }
}
