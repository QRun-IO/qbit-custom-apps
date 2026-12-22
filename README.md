# qbit-custom-apps

**Build** 0.3.0 uses Java 21 and QQQ 4.3.1 through `qbit-build-parent` 3.0.0.

**Distribution hold** Review the source notices below before distributing this candidate.

Custom Apps uses `qbit-user-role-permissions` 0.34.0. The permission helper exposes the existing Permission model. A dependency test limits its model access to Permission and PermissionObjectType.

QBit that aims to let qqq apps register **custom application screens** declaratively — pages built from widgets, forms, and table views — without writing dedicated front-end components.

**Type:** Application QBit
**For:** Developers building qqq apps that need bespoke screens beyond standard table CRUD

## Why this exists

qqq's standard dashboard renders auto-generated screens from table metadata. Most apps eventually need pages that *don't* map to a single table — operator dashboards, configurator wizards, multi-step workflows that pull data from several sources, embedded Looker dashboards, etc. `qbit-custom-apps` is intended to let those screens be declared as metadata.

## What it provides

The repository contains the following package layout:

```
src/main/java/com/kingsrook/qbits/customapps/
├── definition/   # CustomAppDefinition and related metadata
├── model/        # Data models backing custom apps
├── metadata/     # Metadata producers and registrators
└── widgets/      # Widget composition utilities
```

## How it relates to other qqq repos

- **Declared dependencies:** `qqq-backend-core`, `qqq-middleware-api` (optional), `qqq-middleware-javalin`, `qbit-user-role-permissions`; test scope: `qqq-backend-module-rdbms`, `qqq-backend-module-postgres`. The parent selects the QQQ BOM.
- **Inherits from:** `qbit-build-parent` (in the `qbit-bom` repo).
- **Frontend pair:** Custom apps render via the standard qqq dashboard; no separate frontend component needed.

## Known gaps

- Integration tests (`CustomAppsPostgresTest`) use a PostgreSQL Testcontainer, so building needs Docker.
- Pre-1.0: the metadata and permission model may still change between release candidates.
- Requires QQQ 4.3.1 and User Role Permissions 0.34.0.

## License

The repository [LICENSE](./LICENSE) contains Apache 2.0. The Maven license declaration and Kingsrook source headers refer to the GNU Affero General Public License. Five files retain ColdTrack all-rights-reserved notices. See [NOTICE](./NOTICE). The owner needs to reconcile these terms before distribution.

## Contributing

See [CONTRIBUTING.md](./CONTRIBUTING.md), [CODE_OF_CONDUCT.md](./CODE_OF_CONDUCT.md), [CODE_STYLE.md](./CODE_STYLE.md), and [SECURITY.md](./SECURITY.md).

## Build and install with QQQ 4.3.1

Use Java 21. Make sure Maven can resolve QQQ 4.3.1, qbit-build-parent 3.0.0 and any required sibling QBits.
Run `mvn -B install` from the repository root to test and install this version locally.
Add `com.kingsrook.qbits:qbit-custom-apps:0.3.0` to a test application. The entry point is `com.kingsrook.qbits.customapps.CustomAppsQBitProducer`.

The release target is the Product tier of KofTwentyTwo standards 1.2.1. Certification is pending.
See [contribution guidelines](CONTRIBUTING.md) and [security reporting and support](SECURITY.md).
