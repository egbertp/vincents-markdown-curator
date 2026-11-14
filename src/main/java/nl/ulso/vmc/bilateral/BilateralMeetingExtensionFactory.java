package nl.ulso.vmc.bilateral;

import jakarta.inject.Inject;
import nl.ulso.curator.addon.journal.Journal;
import nl.ulso.curator.extension.Extension;
import nl.ulso.curator.extension.ExtensionFactory;
import nl.ulso.curator.extension.ServiceRegistry;
import nl.ulso.dictionary.Dictionary;

import java.util.Set;

/// Creates the bilateral meeting extension, which has no settings. It requires the journal.
final class BilateralMeetingExtensionFactory
    implements ExtensionFactory
{
    private final BilateralMeetingExtension.Factory factory;

    @Inject
    BilateralMeetingExtensionFactory(BilateralMeetingExtension.Factory factory)
    {
        this.factory = factory;
    }

    @Override
    public String description()
    {
        return "Tracks bilateral meetings with counterparts in the journal.";
    }

    @Override
    public Set<Class<?>> requires()
    {
        return Set.of(Journal.class);
    }

    @Override
    public Extension create(Dictionary configuration, ServiceRegistry serviceRegistry)
    {
        return factory.create(serviceRegistry.get(Journal.class));
    }
}
