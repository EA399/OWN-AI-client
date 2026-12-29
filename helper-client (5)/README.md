# Helper Client — Minecraft 26.4 (Fabric)

Client-Side Utility Client mit Modul-System.

## Voraussetzungen

- Minecraft **26.4**
- Fabric Loader **≥ 0.20.1**
- Fabric API
- Java **25** (nur zum Bauen)

## GitHub Actions

1. Alle Dateien in ein GitHub-Repo legen
2. **Actions** → Workflow **build** startet automatisch
3. Artefakt **helper-client** herunterladen
4. JAR (ohne `-sources`) + Fabric API in den `mods`-Ordner

## Bedienung

- **Right Shift** → Module-GUI (änderbar im GUI)
- Module an/aus klicken
- Zoom: **C** halten

## Module

Combat, Movement, Render, Player, Legal
