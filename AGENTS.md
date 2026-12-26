# qbit-redis

Level: Installed by others

## Before editing

Read [README.md](README.md), [CONTRIBUTING.md](CONTRIBUTING.md) for setup and conventions on this branch.
For vulnerability reports, follow [SECURITY.md](SECURITY.md).

## Where to work

Start in `src/`. Check dependencies and build plugins in `pom.xml`.
Review `docs/` when changing public behavior or configuration.
Use a disposable Redis instance for integration tests. Keep test keys out of shared databases.

## Checks

Run `./mvnw verify` from the Maven project root.
Update `CHANGELOG.md` for user-visible changes.
Run `git diff --check` and report failed or skipped checks, including any missing prerequisites.

## Differences

Check `.gitea/workflows/` and `.github/workflows/` separately before changing automation.
