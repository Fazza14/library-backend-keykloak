//package com.fifgroup.restfifsetupntmc.security;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Import;
//import springfox.documentation.builders.*;
//import springfox.documentation.service.*;
////import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spi.service.contexts.SecurityContext;
//import springfox.documentation.spring.data.rest.configuration.SpringDataRestConfiguration;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger.web.SecurityConfiguration;
//import springfox.documentation.swagger.web.SecurityConfigurationBuilder;
//import springfox.documentation.swagger2.annotations.EnableSwagger2WebMvc;
//
//import java.util.*;
//
//@Configuration
//@EnableSwagger2WebMvc
//@Import(SpringDataRestConfiguration.class)
//public class SwaggerConfig {
//
//    @Value("${keycloak.realm:Keycloak Realm}")
//    private String keycloakRealm;
//
//    private String keycloakClientId;
//
//    private String keycloakClientSecret;
//
//    @Value("${keycloak.auth-server-url:Keycloak Auth Server URL}")
//    private String keycloakURL;
//
//    @Value("${api-info.title:API Info Title}")
//    private String apiInfoTitle;
//
//    @Value("${api-info.description:API Info Description}")
//    private String apiInfoDescription;
//
//    @Value("${api-info.version:API Info Version}")
//    private String apiInfoVersion;
//
//    @Value("${api-info.terms-of-service-url:API Info Terms Of Service URL}")
//    private String apiInfoTermsOfServiceURL;
//
//    @Value("${api-info.contact.name:Contact Name}")
//    private String contactName;
//
//    @Value("${api-info.contact.url:Contact URL}")
//    private String contactURL;
//
//    @Value("${api-info.contact.email:Contact Email}")
//    private String contactEmail;
//
//    @Value("${api-info.license:API Info License}")
//    private String apiInfoLicense;
//
//    @Value("${api-info.license-url:API Info License URL}")
//    private String apiInfoLicenseURL;
//
//    @Value("${rest.prefix}")
//    private String endpointPrefix;
//
//    private String getKeycloakURL() {
//        return this.getKeycloakURL("auth");
//    }
//
//    private String getKeycloakURL(String suffix) {
//        return keycloakURL + "realms/" + keycloakRealm + "/protocol/openid-connect/" + suffix;
//    }
//
//    private String processEndpointPrefix(String prefix) {
//        if (prefix.endsWith("/"))
//            return prefix + "**";
//        else
//            return prefix + "/**";
//    }
//
//    private String getEndpointPrefix() {
//        return endpointPrefix;
//    }
//
//    private String getControllerPackage() {
//        return "id.co.astra.fifgroup.project.AccountPayable.controller";
//    }
//
//    private String getAppName() {
//        return "API ACCOUNT PAYABLE";
//    }
//
//    @Bean
//    public SecurityConfiguration getSecurityConfiguration() {
//        Map<String, Object> securityParams = new HashMap<>();
//        securityParams.put("nonce", this.getAppName().hashCode());
//
//        return SecurityConfigurationBuilder.builder().realm(keycloakRealm).appName(getAppName()).clientId(keycloakClientId)
//                .clientSecret(keycloakClientSecret).additionalQueryStringParams(securityParams).build();
//    }
//
//    @Bean
//    public Docket getDocket() {
//        String controllerPackage = getControllerPackage();
//        String endpointPrefix = processEndpointPrefix(this.getEndpointPrefix());
////		LoggerHelper.log(logger,
////				String.format("Swagger will be configured for package %s for endpoint prefix: %s", controllerPackage, endpointPrefix));
//
//        return new Docket(DocumentationType.SWAGGER_2).apiInfo(getApiInfo()).securityContexts(getSecurityContext())
//                .securitySchemes(getSecurityScheme()).select().apis(RequestHandlerSelectors.basePackage(controllerPackage))
//                .paths(PathSelectors.any()).build();
//    }
//
//    private ApiInfo getApiInfo() {
//        return new ApiInfo(apiInfoTitle, apiInfoDescription, apiInfoVersion, apiInfoTermsOfServiceURL,
//                new Contact(contactName, contactURL, contactEmail), apiInfoLicense, apiInfoLicenseURL, new Vector<>());
//    }
//
//    private List<SecurityContext> getSecurityContext() {
//        List<SecurityContext> contexts = new Vector<SecurityContext>();
//        contexts.add(SecurityContext.builder().securityReferences(this.getSecurityReference()).build());
//
//        return contexts;
//    }
//
//    private List<AuthorizationScope> getAuthScopes() {
//        List<AuthorizationScope> authScopes = new Vector<>();
//
//        for (String scope : Arrays.asList("openid=Open ID", "profile=Profile")) {
//            String[] scopes = scope.split("=");
//            if (scopes.length == 2) {
//                authScopes.add(new AuthorizationScopeBuilder().scope(scopes[0]).description(scopes[1]).build());
//            }
////			else {
////				LoggerHelper.log(logger, String.format("Scope '%s' is not valid [Format is 'scope=description']", scope), LogLevel.WARN);
////			}
//        }
//
//        return authScopes;
//    }
//
//    private List<SecurityReference> getSecurityReference() {
//        List<SecurityReference> references = new ArrayList<SecurityReference>();
//
//        references.addAll(Arrays.asList(
//
//                SecurityReference.builder().reference("Bearer Token").scopes(new AuthorizationScope[] {}).build()));//,
////				SecurityReference.builder().reference("Keycloak - SSO").scopes(getAuthScopes().stream().toArray(AuthorizationScope[]::new))
////						.build(),
////				SecurityReference.builder().reference("Keycloak - Password")
////						.scopes(getAuthScopes().stream().toArray(AuthorizationScope[]::new)).build(),
////				SecurityReference.builder().reference("Keycloak - Client Credentials")
////						.scopes(getAuthScopes().stream().toArray(AuthorizationScope[]::new)).build()));
//
//        return references;
//    }
//
//    private List<SecurityScheme> getSecurityScheme() {
//        LoginEndpoint loginEndpoint = new LoginEndpointBuilder().url(getKeycloakURL()).build();
//        List<AuthorizationScope> authScopes = getAuthScopes();
//        String tokenKeycloakURL = getKeycloakURL("token");
//
//        List<SecurityScheme> schemes = new ArrayList<SecurityScheme>();
//        schemes.addAll(Arrays.asList(new ApiKey("Bearer Token", "Authorization", "header")));
////				new OAuthBuilder().name("Keycloak - SSO").scopes(authScopes)
////						.grantTypes(Arrays.asList(new ImplicitGrant(loginEndpoint, "access_token"))).build(),
////				new OAuthBuilder().name("Keycloak - Client Credentials").scopes(authScopes)
////						.grantTypes(Arrays.asList(new ClientCredentialsGrant(tokenKeycloakURL))).build(),
////				new OAuthBuilder().name("Keycloak - Password").scopes(authScopes)
////						.grantTypes(Arrays.asList(new ResourceOwnerPasswordCredentialsGrant(tokenKeycloakURL))).build()));
//
//        return schemes;
//    }
//
//}
