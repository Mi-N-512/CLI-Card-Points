# CLI-Card-Points

Loads card stats and calculates faction-adjusted scores.

This is a revision exercise. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Loads card stats and calculates faction-adjusted scores.

## Stack and structure

Java SE; Java SE Swing/AWT. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant jar
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" CardUI
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `CardUI`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

Dataset layouts and preparation:

- Cards.txt: 14 lines: name;type;basic;special;leader;unique; optional trailing delimiter. Invented fantasy card labels and numeric scores, not personal records.

Bundled text records are synthetic examples replacing original records; they are not real people or production data. Some exercises write to these files, so use a disposable local copy for runs.

## Verification

Build passed. Interactive application flow was not exercised. 

## Known limitations

- String identity and substring error in light faction; insertion omits size update.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
