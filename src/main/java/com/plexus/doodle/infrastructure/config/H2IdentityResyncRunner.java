package com.plexus.doodle.infrastructure.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.Locale;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Do incremental in h2 ID to MAX(id)+1.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class H2IdentityResyncRunner implements ApplicationRunner {

	private final JdbcTemplate jdbcTemplate;
	private final DataSource dataSource;
	private final Environment environment;

	@Override
	public void run(ApplicationArguments args) {
		if (!this.isH2()) {
			return;
		}

		// Ojo: en H2 algunas versiones no aceptan subquery en RESTART WITH. Hacemos 2
		// pasos.
		this.resyncIdentity("users");
		this.resyncIdentity("meetings");
		this.resyncIdentity("slots");
	}

	private boolean isH2() {
		try {
			final String url = this.dataSource.getConnection().getMetaData().getURL();
			if (url != null && url.toLowerCase(Locale.ROOT).contains(":h2:")) {
				return true;
			}
		} catch (final Exception e) {
			// fallback
		}

		final String configured = this.environment.getProperty("spring.datasource.url", "");
		return configured.toLowerCase(Locale.ROOT).contains(":h2:");
	}

	private void resyncIdentity(String table) {
		try {
			Long nextId = this.jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM " + table, Long.class);
			if (nextId == null) {
				nextId = 1L;
			}

			// H2 syntax:
			// ALTER TABLE <table> ALTER COLUMN id RESTART WITH <n>
			this.jdbcTemplate.execute("ALTER TABLE " + table + " ALTER COLUMN id RESTART WITH " + nextId);
			log.info("Resync identity for table {} to next id {}", table, nextId);
		} catch (final Exception e) {
			// No queremos tumbar el arranque por esto; si falla, la app seguirá pero podría
			// reaparecer el error.
			log.warn("Couldn't resync H2 identity for table {}: {}", table, e.getMessage());
		}
	}
}
