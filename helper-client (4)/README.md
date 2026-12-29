# Helper Client (Fabric 1.21.1)

Client-Side Utility Client mit Modul-System.

## GitHub Actions (empfohlen)

1. Neues Repository auf GitHub erstellen
2. **Alle Dateien** hochladen (inkl. `.github`, `gradlew`, `src`, …)
3. Tab **Actions** → Workflow **Build** (läuft automatisch nach dem Push)
4. Grünen Haken abwarten → Artefakt **helper-client** herunterladen
5. JAR (ohne `-sources`) + **Fabric API** in den Minecraft-`mods`-Ordner

Falls Actions nicht startet: Repo → Settings → Actions → General → "Allow all actions" aktivieren.

## Lokal bauen

Voraussetzung: **Java 21**

```bash
chmod +x gradlew
./gradlew build
```

JAR liegt in: `build/libs/helper-client-2.1.0.jar`

## Bedienung

- **Right Shift** (änderbar im GUI) → Module-GUI
- Im GUI Module an/aus + GUI-Key ändern
- Zoom: **C** halten

## Module

Combat, Movement, Render, Player, **Legal**, Misc – siehe GUI.
