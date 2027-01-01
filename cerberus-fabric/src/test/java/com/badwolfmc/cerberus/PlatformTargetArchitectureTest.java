package com.badwolfmc.cerberus;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlatformTargetArchitectureTest {
    @Test
    void targetsTheReviewedMinecraft2641PlatformSet() throws Exception {
        Properties properties = loadProperties(Path.of("../gradle.properties"));

        assertEquals("26.4.1", properties.getProperty("minecraft_version"));
        assertEquals("26.4.1.build.+", properties.getProperty("paper_api_version"));
        assertEquals("0.20.1", properties.getProperty("fabric_loader_version"));
        assertEquals("0.170.1+26.4.1", properties.getProperty("fabric_api_version"));
        assertEquals("1.20.2", properties.getProperty("fabric_loom_version"));
        assertEquals("4.4.1", properties.getProperty("velocity_api_version"));
        assertEquals("2.13.0-SNAPSHOT", properties.getProperty("geyser_api_version"));
        assertEquals("2.2.5-SNAPSHOT", properties.getProperty("floodgate_api_version"));
        assertEquals("5.5", properties.getProperty("luckperms_api_version"));
    }

    @Test
    void platformMetadataAdvertisesMinecraft2641WithoutCompatibilityShims() throws Exception {
        String paperMetadata = Files.readString(Path.of("../guardian-paper/src/main/resources/plugin.yml"));
        String fabricMetadata = Files.readString(Path.of("src/main/resources/fabric.mod.json"));

        assertTrue(paperMetadata.contains("api-version: '26.4.1'"));
        assertTrue(fabricMetadata.contains("\"minecraft\": \"~26.4.1\""));
        assertTrue(fabricMetadata.contains("\"fabricloader\": \">=0.20.1\""));
        assertTrue(fabricMetadata.contains("\"java\": \">=25\""));
    }

    @Test
    void platformPortKeepsReleaseVersionCentralized() throws Exception {
        String rootBuild = Files.readString(Path.of("../build.gradle"));
        assertTrue(rootBuild.contains("providers.gradleProperty('guardianVersion')"),
            "root Gradle must own the shared release version");
        assertTrue(rootBuild.contains("version = guardianVersion"),
            "all Guardian modules must inherit the centrally validated release version");
    }

    private static Properties loadProperties(Path path) throws IOException {
        Properties properties = new Properties();
        properties.load(new StringReader(Files.readString(path)));
        return properties;
    }
}
