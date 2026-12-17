# Database migrations

Liquibase is enabled by default and reads `db.changelog-master.yaml`.

Add each migration as a separate file and include it from the master changelog. A
recommended filename is:

```text
YYYYMMDD-<short-description>.yaml
```

Every changeset must have a stable `id` and `author`. Never edit a changeset that
has already been applied in a shared environment; add a new changeset instead.
