package nl.ulso.vmc;

import dagger.Component;
import dagger.Module;
import dagger.Provides;
import jakarta.inject.Singleton;
import nl.ulso.curator.CuratorModule;
import nl.ulso.curator.addon.alfred.AlfredExtensionModule;
import nl.ulso.curator.addon.journal.JournalExtensionModule;
import nl.ulso.curator.addon.omnifocus.OmniFocusExtensionModule;
import nl.ulso.curator.addon.project.ProjectExtensionModule;
import nl.ulso.curator.addon.projectjournal.ProjectJournalExtensionModule;
import nl.ulso.curator.extension.ExtensionFactory;
import nl.ulso.vmc.bilateral.BilateralMeetingExtensionModule;
import nl.ulso.vmc.directory.DirectoryExtensionModule;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

import static nl.ulso.dictionary.Dictionary.yamlDictionary;
import static org.assertj.core.api.Assertions.assertThat;

/// Verifies that the configuration documents in `vault-configs` only use extensions and settings
/// that exist.
class VaultConfigurationTest
{
    @ParameterizedTest
    @ValueSource(strings = {"personal", "rabobank", "tweevv", "demo"})
    void configurationIsValid(String vault)
        throws IOException
    {
        var factories = DaggerVaultConfigurationTest_TestCurator.create().extensionFactories();
        var path = Paths.get("vault-configs", vault, "CONFIG.md");
        var frontMatter = Files.readString(path).split("---")[1];
        var extensions = yamlDictionary(frontMatter).getProperty("extensions").orElseThrow();
        assertThat(extensions).isInstanceOf(Map.class);
        ((Map<?, ?>) extensions).forEach((name, settings) -> {
            assertThat(factories).as("Extension in %s", vault).containsKey((String) name);
            if (settings != null)
            {
                var supported = factories.get(name).supportedConfiguration().keySet();
                assertThat(supported).as("Settings of %s in %s", name, vault)
                    .containsAll(((Map<?, ?>) settings).keySet().stream()
                        .map(String.class::cast).toList());
            }
        });
    }

    @Singleton
    @Component(modules = TestModule.class)
    interface TestCurator
    {
        Map<String, ExtensionFactory> extensionFactories();
    }

    @Module(includes = {
        CuratorModule.class,
        ProjectExtensionModule.class,
        JournalExtensionModule.class,
        ProjectJournalExtensionModule.class,
        AlfredExtensionModule.class,
        OmniFocusExtensionModule.class,
        BilateralMeetingExtensionModule.class,
        DirectoryExtensionModule.class
    })
    abstract static class TestModule
    {
        @Provides
        static Path provideVaultPath()
        {
            return Paths.get("").toAbsolutePath();
        }
    }
}
