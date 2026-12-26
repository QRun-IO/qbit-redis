# qbit-redis

Level: Installed by others

## Before editing

Read [README.md](README.md) for setup and conventions on this branch.

## Where to work

Start in `src/`. Check dependencies and build plugins in `pom.xml`.
Review `docs/` when changing public behavior or configuration.
Use a disposable Redis instance for integration tests. Keep test keys out of shared databases.

## Checks

On Windows, run `mvnw.cmd test` from the project root.
Run `git diff --check` and report failed or skipped checks, including any missing prerequisites.

## Differences

Use the Maven wrapper in this branch so local Maven upgrades cannot change the build.
