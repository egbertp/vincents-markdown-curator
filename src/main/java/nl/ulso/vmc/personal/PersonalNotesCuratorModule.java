package nl.ulso.vmc.personal;

import dagger.*;
import dagger.Module;
import dagger.multibindings.IntoSet;
import jakarta.inject.Named;
import nl.ulso.curator.CuratorModule;
import nl.ulso.curator.addon.alfred.AlfredExtensionModule;
import nl.ulso.curator.addon.journal.JournalExtensionModule;
import nl.ulso.curator.addon.omnifocus.OmniFocusExtensionModule;
import nl.ulso.curator.addon.project.ProjectExtensionModule;
import nl.ulso.curator.addon.projectjournal.ProjectJournalExtensionModule;
import nl.ulso.curator.query.Query;
import nl.ulso.vmc.backlink.BacklinkModule;
import nl.ulso.vmc.hook.HooksQuery;
import nl.ulso.vmc.personal.gaming.GamingModule;
import nl.ulso.vmc.personal.reading.ReadingModule;
import nl.ulso.vmc.personal.writing.WritingModule;

import java.nio.file.Path;
import java.util.Locale;

import static java.util.Locale.ENGLISH;
import static nl.ulso.curator.CuratorModule.CONFIGURATION_DOCUMENT_KEY;
import static nl.ulso.curator.CuratorModule.WATCH_DOCUMENT_KEY;
import static nl.ulso.curator.VaultPaths.pathInUserHome;

@Module(includes = {
    CuratorModule.class,
    ProjectExtensionModule.class,
    JournalExtensionModule.class,
    ProjectJournalExtensionModule.class,
    AlfredExtensionModule.class,
    OmniFocusExtensionModule.class,
    WritingModule.class,
    ReadingModule.class,
    GamingModule.class,
    BacklinkModule.class
})
abstract class PersonalNotesCuratorModule
{
    @Provides
    static Path provideVaultPath()
    {
        return pathInUserHome("Personal", "Notes");
    }

    @Provides
    static Locale provideLocale()
    {
        return ENGLISH;
    }

    @Provides
    @Named(WATCH_DOCUMENT_KEY)
    static String watchDocument()
    {
        return "WATCHDOC";
    }

    /// The configuration document enables and configures the extensions.
    @Provides
    @Named(CONFIGURATION_DOCUMENT_KEY)
    static String configurationDocument()
    {
        return "CONFIG";
    }

    @Binds
    @IntoSet
    abstract Query bindHooksQuery(HooksQuery HooksQuery);
}
