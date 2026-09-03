package com.wwhy.config;

import org.junit.Test;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.support.PropertiesLoaderUtils;

import java.io.IOException;
import java.util.Properties;

import static org.junit.Assert.assertNotNull;

public class DruidConfigurationTest {

    @Test
    public void testProfileDefinesEveryPropertyRequiredByDruidConfiguration() throws IOException {
        Properties properties = PropertiesLoaderUtils.loadProperties(new ClassPathResource("application-test.properties"));

        String[] requiredKeys = {
                "jdbc.datasource.timeBetweenEvictionRunsMillis",
                "jdbc.datasource.minEvictableIdleTimeMillis",
                "jdbc.datasource.testWhileIdle",
                "jdbc.datasource.testOnBorrow",
                "jdbc.datasource.testOnReturn",
                "jdbc.datasource.poolPreparedStatements",
                "jdbc.datasource.filters",
                "jdbc.datasource.connectionProperties",
                "stat.servlet",
                "stat.allow",
                "stat.deny",
                "stat.loginUsername",
                "stat.loginPassword",
                "stat.resetEnable",
                "stat.urlPatterns",
                "stat.exclusions"
        };

        for (String key : requiredKeys) {
            assertNotNull("Missing Druid configuration: " + key, properties.getProperty(key));
        }
    }
}
