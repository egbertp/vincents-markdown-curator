package nl.ulso.vmc.demo;

import dagger.Module;
import dagger.Provides;
import jakarta.inject.Named;
import nl.ulso.curator.CuratorModule;

import java.nio.file.Path;

import static nl.ulso.curator.CuratorModule.CONFIGURATION_DOCUMENT_KEY;
import static nl.ulso.curator.CuratorModule.WATCH_DOCUMENT_KEY;
import static nl.ulso.curator.VaultPaths.pathInUserHome;

@Module(includes = {CuratorModule.class})
public class DemoCuratorModule
{
    @Provides
    static Path vaultPath()
    {
        return pathInUserHome("Code", "markdown-curator-demo", "vault");
    }

    @Provides
    @Named(WATCH_DOCUMENT_KEY)
    static String watchDocument()
    {
        return "WATCHDOC";
    }

    @Provides
    @Named(CONFIGURATION_DOCUMENT_KEY)
    static String configurationDocument()
    {
        return "CONFIG";
    }
}
