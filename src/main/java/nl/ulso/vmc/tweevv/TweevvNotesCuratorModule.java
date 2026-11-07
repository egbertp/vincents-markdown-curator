package nl.ulso.vmc.tweevv;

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
import nl.ulso.curator.change.ChangeProcessor;
import nl.ulso.curator.query.Query;
import nl.ulso.vmc.backlink.BacklinkModule;
import nl.ulso.vmc.hook.HooksQuery;
import nl.ulso.vmc.tweevv.trainers.*;
import nl.ulso.vmc.tweevv.volunteers.VolunteeringModule;

import java.nio.file.Path;
import java.util.Locale;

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
    VolunteeringModule.class,
    BacklinkModule.class
})
abstract class TweevvNotesCuratorModule
{
    @Provides
    static Path provideVaultPath()
    {
        return pathInUserHome("TweeVV", "Notes");
    }

    @Provides
    static Locale provideLocale()
    {
        return Locale.forLanguageTag("nl");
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
    abstract ChangeProcessor bindTrainerModel(TrainerModel trainerModel);

    @Binds
    @IntoSet
    abstract Query bindHooksQuery(HooksQuery hooksQuery);

    @Binds
    @IntoSet
    abstract Query bindQualificationQuery(QualificationQuery qualificationQuery);

    @Binds
    @IntoSet
    abstract Query bindTariffGroupQuery(TariffGroupQuery tariffGroupQuery);

    @Binds
    @IntoSet
    abstract Query bindTrainingGroupQuery(TrainingGroupQuery trainingGroupQuery);

    @Binds
    @IntoSet
    abstract Query bindTrainerQuery(TrainerQuery trainerQuery);

    @Binds
    @IntoSet
    abstract Query bindTrainerCsvQuery(TrainerCsvQuery trainerCsvQuery);
}
