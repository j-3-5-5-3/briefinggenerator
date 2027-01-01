package com.hotironlogix.briefinggenerator.config;

import com.hotironlogix.briefinggenerator.domain.Foreman;
import com.hotironlogix.briefinggenerator.domain.JobBriefing;
import com.hotironlogix.briefinggenerator.domain.Rule;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;


@Configuration
public class RESTConfig implements RepositoryRestConfigurer {

        @Override
        public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
                RepositoryRestConfigurer.super.configureRepositoryRestConfiguration(config, cors);

                HttpMethod[] readOnlyRepo = { HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE, HttpMethod.PATCH };

                // disable HTTP request methods for JobBriefing, Foreman and Rule entities: PUT, POST, and DELETE.b

                config.getExposureConfiguration().forDomainType(JobBriefing.class)
                        .withItemExposure((metdata, httpMethods) ->
                        httpMethods.disable(readOnlyRepo))
                        .withCollectionExposure((metdata, httpMethods) ->
                        httpMethods.disable(readOnlyRepo));

                config.getExposureConfiguration().forDomainType(Foreman.class)
                        .withItemExposure((metdata, httpMethods) ->
                        httpMethods.disable(readOnlyRepo))
                        .withCollectionExposure((metdata, httpMethods) ->
                        httpMethods.disable(readOnlyRepo));

                config.getExposureConfiguration().forDomainType(Rule.class)
                        .withItemExposure((metdata, httpMethods) ->
                        httpMethods.disable(readOnlyRepo))
                        .withCollectionExposure((metdata, httpMethods) ->
                        httpMethods.disable(readOnlyRepo));
        }
}