package com.vipersfc.vipersfc.config;

import javax.sql.DataSource;
import java.net.URI;
import java.nio.charset.StandardCharsets;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.web.util.UriUtils;

@Configuration(proxyBeanMethods = false)
public class NeonDataSourceConfiguration {

	@Bean
	DataSource dataSource(Environment environment) {
		String databaseUrl = environment.getRequiredProperty("DATABASE_URL");
		URI uri;
		try {
			uri = URI.create(databaseUrl);
		} catch (IllegalArgumentException exception) {
			throw new IllegalStateException("DATABASE_URL must be a valid PostgreSQL URI", exception);
		}

		String scheme = uri.getScheme();
		if (!"postgres".equalsIgnoreCase(scheme) && !"postgresql".equalsIgnoreCase(scheme)) {
			throw new IllegalStateException("DATABASE_URL must use the postgres or postgresql scheme");
		}

		String host = uri.getHost();
		String rawUserInfo = uri.getRawUserInfo();
		int credentialsSeparator = rawUserInfo == null ? -1 : rawUserInfo.indexOf(':');
		if (host == null || credentialsSeparator < 0) {
			throw new IllegalStateException("DATABASE_URL must include a host, username, and password");
		}

		String username = UriUtils.decode(rawUserInfo.substring(0, credentialsSeparator), StandardCharsets.UTF_8);
		String password = UriUtils.decode(rawUserInfo.substring(credentialsSeparator + 1), StandardCharsets.UTF_8);
		String jdbcUrl = "jdbc:postgresql://" + host
				+ (uri.getPort() < 0 ? "" : ":" + uri.getPort())
				+ (uri.getRawPath() == null ? "" : uri.getRawPath())
				+ (uri.getRawQuery() == null ? "" : "?" + uri.getRawQuery());

		return DataSourceBuilder.create()
				.driverClassName("org.postgresql.Driver")
				.url(jdbcUrl)
				.username(username)
				.password(password)
				.build();
	}
}

