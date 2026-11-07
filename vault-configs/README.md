# Vault configurations

The configuration documents for the vaults of the curators in this project. Each curator loads its extensions from a document named `CONFIG` in the root of its vault. Copy the matching `CONFIG.md` into the root of the vault:

| Curator  | Vault               | Configuration           |
|----------|---------------------|-------------------------|
| Personal | `~/Personal/Notes`  | `personal/CONFIG.md`    |
| Rabobank | `~/Rabobank/Notes`  | `rabobank/CONFIG.md`    |
| TweeVV   | `~/TweeVV/Notes`    | `tweevv/CONFIG.md`      |
| Demo     | `~/Code/markdown-curator-demo/vault` | `demo/CONFIG.md` |

The `VaultConfigurationTest` verifies that every extension and every setting in these files exists.
