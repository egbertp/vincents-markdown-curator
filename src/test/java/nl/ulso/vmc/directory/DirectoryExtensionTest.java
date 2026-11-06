package nl.ulso.vmc.directory;

import dagger.Component;
import dagger.Module;
import dagger.Provides;
import jakarta.inject.Named;
import jakarta.inject.Singleton;
import nl.ulso.curator.Curator;
import nl.ulso.curator.CuratorModule;
import nl.ulso.curator.RunMode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static nl.ulso.curator.CuratorModule.CONFIGURATION_DOCUMENT_KEY;
import static org.assertj.core.api.Assertions.assertThat;

/// Runs a complete curator on a temporary vault, with the directory loaded as an extension.
class DirectoryExtensionTest
{
    private static final String QUERY = "<!--query:%s-->\n<!--/query-->\n";

    @TempDir
    static Path vaultPath;

    @Test
    void directoryIsLoadedFromConfiguration()
        throws IOException
    {
        write("CONFIG.md", """
            ---
            extensions:
              directory:
                teams-folder: Groups
            ---
            """);
        write("Groups/Team A.md", "");
        write("Contacts/Alice.md", "");
        write("Status.md", QUERY.formatted("extensions"));
        var curator = DaggerDirectoryExtensionTest_TestCurator.create().curator();
        curator.run(RunMode.ONCE);
        assertThat(curator.query("roles").description())
            .isNotEqualTo(curator.query("unknown").description());
        assertThat(Files.readString(vaultPath.resolve("Status.md")))
            .contains("- ✅ directory");
    }

    private static void write(String path, String content)
        throws IOException
    {
        var file = vaultPath.resolve(path);
        Files.createDirectories(file.getParent());
        Files.writeString(file, content);
    }

    @Singleton
    @Component(modules = TestModule.class)
    interface TestCurator
    {
        Curator curator();
    }

    @Module(includes = {CuratorModule.class, DirectoryExtensionModule.class})
    abstract static class TestModule
    {
        @Provides
        static Path provideVaultPath()
        {
            return vaultPath;
        }

        @Provides
        @Named(CONFIGURATION_DOCUMENT_KEY)
        static String provideConfigurationDocument()
        {
            return "CONFIG";
        }
    }
}
