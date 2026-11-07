package nl.ulso.vmc.rabobank;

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
import nl.ulso.vmc.bilateral.BilateralMeetingExtensionModule;
import nl.ulso.vmc.directory.DirectoryExtensionModule;
import nl.ulso.vmc.graph.*;
import nl.ulso.vmc.hook.HooksQuery;

import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;

import static java.util.Locale.ENGLISH;
import static nl.ulso.curator.CuratorModule.CONFIGURATION_DOCUMENT_KEY;
import static nl.ulso.curator.CuratorModule.WATCH_DOCUMENT_KEY;
import static nl.ulso.curator.VaultPaths.pathInUserHome;
import static nl.ulso.vmc.graph.Shape.HEXAGON;
import static nl.ulso.vmc.graph.Shape.RECTANGLE;
import static nl.ulso.vmc.graph.Shape.STADIUM;

@Module(includes = {
    CuratorModule.class,
    ProjectExtensionModule.class,
    JournalExtensionModule.class,
    ProjectJournalExtensionModule.class,
    AlfredExtensionModule.class,
    OmniFocusExtensionModule.class,
    BilateralMeetingExtensionModule.class,
    DirectoryExtensionModule.class,
    MermaidGraphModule.class,
    BacklinkModule.class
})
abstract class RabobankNotesCuratorModule
{
    private static final String PROJECT_FOLDER = "Projects";
    private static final String CONTACTS_FOLDER = "Contacts";
    private static final String TEAMS_FOLDER = "Teams";

    @Provides
    static Path provideVaultPath()
    {
        return pathInUserHome("Rabobank", "Notes");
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
    abstract Query bindArticlesQuery(ArticlesQuery articlesQuery);

    @Binds
    @IntoSet
    abstract Query bindSystemsQuery(SystemsQuery systemsQuery);

    @Binds
    @IntoSet
    abstract Query bindArchitectureDecisionRecordsQuery(
        ArchitectureDecisionRecordsQuery architectureDecisionRecordsQuery);

    @Binds
    @IntoSet
    abstract Query bindHooksQuery(HooksQuery systemsQuery);

    @Binds
    abstract MermaidNodeClassifier bindProjectNodeClassifier(
        ProjectNodeClassifier projectNodeClassifier);

    @Provides
    static MermaidGraphSettings provideMermaidGraphSettings(
        MermaidNodeClassifier projectNodeClassifier)
    {
        return new MermaidGraphSettings(Set.of(
            new Type("project", PROJECT_FOLDER, RECTANGLE, projectNodeClassifier),
            new Type("contact", CONTACTS_FOLDER, STADIUM),
            new Type("team", TEAMS_FOLDER, HEXAGON)
        ));
    }
}
