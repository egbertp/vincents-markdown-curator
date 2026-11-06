package nl.ulso.vmc.directory;

import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;
import nl.ulso.curator.extension.ExtensionFactory;

/// Makes the directory available as an extension named `directory`. Include this module in a
/// curator module, and enable the extension in the configuration document.
///
/// @see DirectoryExtensionFactory
@Module(subcomponents = DirectoryExtension.class)
public abstract class DirectoryExtensionModule
{
    @Binds
    @IntoMap
    @StringKey("directory")
    abstract ExtensionFactory bindDirectoryExtensionFactory(DirectoryExtensionFactory factory);
}
