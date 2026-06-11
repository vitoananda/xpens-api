package com.xpens.springboot.configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import lombok.Getter;
import lombok.Setter;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Created on Ağustos, 2020
 *
 * @author Faruk
 */
@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "swagger")
public class SwaggerConfiguration {

	private String appName;

	private String appDescription;

	private String appVersion;

	private String appLicense;

	private String appLicenseUrl;

	private String contactName;

	private String contactUrl;

	private String contactMail;
	private String apiKeyVal = "X-API-KEY";

	@Bean
	public OpenAPI openAPI() {

		Components components = new Components()
				.addSecuritySchemes(
						apiKeyVal,
						new SecurityScheme()
								.name(apiKeyVal)
								.type(SecurityScheme.Type.APIKEY)
								.in(SecurityScheme.In.HEADER)
				);

		return new OpenAPI()
				.info(getApiInformation())
				.components(components)
				.addSecurityItem(
						new SecurityRequirement()
								.addList(apiKeyVal)
				);
	}

	private Info getApiInformation() {

		final License license = new License();
		license.setName(appLicense);
		license.setUrl(appLicenseUrl);

		final Contact contact = new Contact();
		contact.setName(contactName);
		contact.setUrl(contactUrl);
		contact.setEmail(contactMail);

		final Info info = new Info();
		info.setTitle(appName);
		info.setVersion(appVersion);
		info.setDescription(appDescription);
		info.setLicense(license);
		info.setContact(contact);

		return info;
	}

	@Bean
	GroupedOpenApi managementApi() {
		return GroupedOpenApi.builder().pathsToMatch("/actuator/**").group("Management Api").build();
	}

	@Bean
	GroupedOpenApi defaultApi() {
		return GroupedOpenApi.builder().pathsToExclude("/actuator/**").group("Default Api").build();
	}

}
