package nl.ulso.vmc.directory;

import jakarta.inject.Inject;
import nl.ulso.curator.extension.Extension;
import nl.ulso.curator.extension.ExtensionFactory;
import nl.ulso.dictionary.Dictionary;

/// Creates the directory extension from its configuration. All settings are optional:
///
/// ```yaml
/// extensions:
///   directory:
///     teams-folder: Teams
///     contacts-folder: Contacts
///     third-parties-folder: 3rd Parties
///     contacts-section: Contacts
/// ```
final class DirectoryExtensionFactory
    implements ExtensionFactory
{
    static final String TEAMS_FOLDER = "teams-folder";
    static final String CONTACTS_FOLDER = "contacts-folder";
    static final String THIRD_PARTIES_FOLDER = "third-parties-folder";
    static final String CONTACTS_SECTION = "contacts-section";

    private final DirectoryExtension.Factory factory;

    @Inject
    DirectoryExtensionFactory(DirectoryExtension.Factory factory)
    {
        this.factory = factory;
    }

    @Override
    public Extension create(Dictionary configuration)
    {
        return factory.create(new DirectorySettings(
            configuration.string(TEAMS_FOLDER, "Teams"),
            configuration.string(CONTACTS_FOLDER, "Contacts"),
            configuration.string(THIRD_PARTIES_FOLDER, "3rd Parties"),
            configuration.string(CONTACTS_SECTION, "Contacts")
        ));
    }
}
