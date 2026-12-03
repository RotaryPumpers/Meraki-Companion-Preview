# Meraki Companion

<p align="center">
  <img src="branding/Meraki-Companion-Logo.png" width="124" alt="Meraki Companion cup and flow logo">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Companion-0.4.60-7d987d" alt="Companion version 0.4.60">
  <img src="https://img.shields.io/badge/Android-8.0%2B-454a4d" alt="Android 8.0 or later">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MPL--2.0-454a4d" alt="Mozilla Public License 2.0"></a>
  <img src="https://img.shields.io/badge/status-Developer%20Preview-7d987d" alt="Developer Preview">
</p>

**Meraki Companion** is an independent Android app for Meraki espresso owners. Follow an extraction as it happens, replay and compare your shots, and keep the recipe and tasting notes together so you can dial in your next cup.

## Status update: Meraki display 1.1.1-70 and Companion Beta 5.2

**[Download Meraki Companion Beta 5.2](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/download/v0.4.68-beta.5.2/RP-Meraki-Companion-Beta.5.2.zip)** · [Release notes and checksums](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/tag/v0.4.68-beta.5.2)

Extract the ZIP and open **START-HERE.md**. It contains the signed Android APK, the Mac setup launcher, Secure Link, and machine removal.

### Compatibility

- The Beta 5.2 installer targets US 110 V machines with controller firmware **5.1.4** and display software **1.1.1-70**. Start with **6 Check compatibility** and keep the verified recovery backup.
- The recorder and Android app also recognize **1.1.1-69** on an existing compatible setup. Beta 5.1 was withdrawn after the change to display software 1.1.1-70.

### Owner testing on 1.1.1-70

- Clean install, automatic restart, pairing, and reconnection worked.
- A live shot saved with duration, brew weight, and curve. Recipe settings and Home name and color applied.
- Machine removal and reinstall worked. Backflush was tested with a partial cycle.

### Known issues planned for 5.2.1

- Automatic backflush logging can miss early endings or count pump pulses as separate runs. Use **Care → Backflush → Mark Done** for a missing entry.
- The app retries temporary connection failures while the machine returns to Wi-Fi. The dedicated **Waking your machine…** message is planned for 5.2.1.

Questions? Post in the [Meraki Companion App/Service forum](https://rotarypumpers.com/forums/meraki-companion/).

## Beta Test Kit

**[Download the Beta 5.2 ZIP](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/download/v0.4.68-beta.5.2/RP-Meraki-Companion-Beta.5.2.zip).** The Beta 5.1 download has been pulled. [Beta 5.1 release notes](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/tag/v0.4.60-beta.5.1)

A clean Beta 5.1 install passed on display software 1.1.1-69 on November 29, 2026. See the [live validation notes](BETA-TEST-KIT.md#live-validation--november-29-2026) for the results and test limits. You can try the Android journal and replay offline with bundled recordings.

<p align="center">
  <a href="docs/screenshots/record-offline.webp"><img src="docs/screenshots/record-offline.webp" width="219" alt="Companion Record screen with a saved favourite curve and the current recipe"></a>
  <a href="docs/screenshots/shots-journal.webp"><img src="docs/screenshots/shots-journal.webp" width="219" alt="Companion shot journal with recent shots and recorded usage totals"></a>
  <a href="docs/screenshots/recipes.webp"><img src="docs/screenshots/recipes.webp" width="219" alt="Companion Recipes screen with the selected recipe and saved brew settings"></a>
</p>

<p align="center"><sub>Record · Shot journal · Recipe library</sub></p>

## Demo videos

- [Grind recording](docs/videos/Meraki-Companion-Grind-Demo.mp4) · 19 sec. Watch the live weight climb and the app record the final dose.
- [Espresso extraction](docs/videos/Meraki-Companion-Extraction-Demo.mp4) · 36 sec. Watch the brew weight and cup-flow curves update, then see the saved shot result.

## Contents

- [Display 1.1.1-70 and Beta 5.2 status](#status-update-meraki-display-111-70-and-companion-beta-52)
- [Beta Test Kit](#beta-test-kit)
- [Demo videos](#demo-videos)
- [Features](#features)
- [Requirements](#requirements)
- [Quick start](#quick-start)
- [Using Companion](#using-companion)
- [Visualizer and Beanconqueror](#visualizer-and-beanconqueror)
- [More screenshots](#more-screenshots)
- [Machine setup and recovery](#machine-setup-and-recovery)
- [Troubleshooting](#troubleshooting)
- [Related development](#related-development)
- [Development and feedback](#development-and-feedback)
- [License](#license)
- [Disclaimer](#disclaimer)

## Features

| Area | What you can do |
| --- | --- |
| **Live recording** | Follow grind and brew weight, elapsed time, and calculated cup flow. Save the shot and final yield. |
| **Shot journal** | Review graphs and tasting notes, mark favourites, replay an extraction, and compare recent shots. |
| **Recipes** | Save dose, yield, brew temperature, grind setting, and a target time window. Apply supported settings with an existing compatible machine setup. |
| **Beans and usage** | Track bean bags, roast and opening dates, brand assignments, and measured grind totals. |
| **Backups and sharing** | Back up or import your journal, export shots for Visualizer, and send compatible shots to Beanconqueror. |

See the [full feature reference](docs/FEATURES.md) for details, optional integrations, and limits.

## Requirements

| To do this | You need |
| --- | --- |
| **Build the preview** | Android Studio, Android SDK Platform 35, and a JDK 25 Gradle runtime. See the [build instructions](android/README.md#build). |
| **Run the app** | Android 8.0 or newer. An emulator works for offline features. |
| **Record live** | An existing compatible Secure Link service on the espresso machine, a pairing code, and the phone and machine on the same local Wi-Fi. |
| **Apply recipe settings** | A paired machine with the corresponding settings service enabled. |

## Quick start

1. Open [`android/`](android/) in Android Studio, sync Gradle, and build the debug variant. The [Android notes](android/README.md#build) include the terminal command.
2. Open **Recipes** to create your first recipe. To try the graphs and replay offline, open **Journal & app tools → Load bundled recordings**. This adds demo shots to the journal. You can also import compatible shot or journal JSON. Manual shot entry is planned.
3. If your machine already has a compatible Secure Link setup, open **Machine connection** and scan its pairing QR code. Then open **Record** and pull a shot.

Back up your journal before replacing an existing installation. See the [signing and installation notes](android/README.md#build) if you already have Companion on your phone.

## Using Companion

| I want to… | Where to go |
| --- | --- |
| Follow a live shot | **Record** |
| Replay a pull or write tasting notes | **Shots** → open the shot |
| Compare recent pulls | **Shots** → open the recipe comparison |
| Save a recipe for tomorrow | **Recipes** → create or edit a recipe |
| Export or import a journal | **⋯** → **Journal & app tools** |
| Pair or update the machine connection | **⋯** → **Machine connection** |

## Visualizer and Beanconqueror

Open an eligible complete shot from **Shots** and choose a destination in the shot detail view.

| Destination | What you can do |
| --- | --- |
| **Visualizer** | Save a Visualizer JSON file with the recorded graph and available shot settings. Direct upload is available in developer builds configured with a [registered Visualizer client ID](android/README.md#build). You review and confirm the upload in Companion. |
| **Beanconqueror** | Send the shot directly to the Beanconqueror Android app (8.8.2 or later). Review the transfer and match the bean, grinder, and preparation method before sending. |

See the [Visualizer](docs/FEATURES.md#visualizer) and [Beanconqueror](docs/FEATURES.md#beanconqueror) sections for the data each transfer includes.

<p align="center">
  <a href="docs/screenshots/shot-details.webp"><img src="docs/screenshots/shot-details.webp" height="380" alt="Companion shot details with recorded measurements, weight curve, and sharing buttons"></a>
  <a href="docs/screenshots/visualizer-shot.webp"><img src="docs/screenshots/visualizer-shot.webp" height="380" alt="Visualizer showing the shared shot settings and weight-flow chart"></a>
  <a href="docs/screenshots/beanconqueror-shot-graph.webp"><img src="docs/screenshots/beanconqueror-shot-graph.webp" height="380" alt="Beanconqueror showing the imported brew graph"></a>
</p>

<p align="center"><sub>Companion shot details · Visualizer shot page · Beanconqueror brew graph</sub></p>

See the [Beanconqueror overview](docs/screenshots/beanconqueror-overview.webp) and [imported brew settings](docs/screenshots/beanconqueror-brew-settings.webp) for the same example.

## More screenshots

<p align="center">
  <a href="docs/screenshots/recorded-totals.webp"><img src="docs/screenshots/recorded-totals.webp" width="219" alt="Recorded totals showing shot count, measured grinds, and total coffee ground"></a>
  <a href="docs/screenshots/recipe-library.webp"><img src="docs/screenshots/recipe-library.webp" width="219" alt="Recipe library tools for importing and exporting recipes"></a>
  <a href="docs/screenshots/journal-tools.webp"><img src="docs/screenshots/journal-tools.webp" width="219" alt="Journal and app tools menu with backup, import, and export options"></a>
</p>

<p align="center"><sub>Recorded totals · Recipe import and export · Journal tools</sub></p>

[View the full recipe editor](docs/screenshots/recipe-editor.webp) for dose, yield, brew temperature, pre-infusion, the target time window, and bean bag settings.

## Machine setup and recovery

Companion’s optional machine integration adds a background service and makes a reversible startup change. It preserves the original Meraki display executable and MCU firmware.

The Beta Test Kit includes the machine setup and removal tools. The owner verified stock startup and normal espresso and steam operation after removal, then installed Beta 5.1 from scratch. Pairing, reconnecting, grinder and brew-water recording, recipe settings and the Home screen color, Visualizer, and Beanconqueror all worked. The owner’s machine required one-off cleanup of files left by an unreleased test build before the clean install. Beta 5.1 does not install those files, so first-time installs do not require that cleanup.

## Troubleshooting

**The machine won’t connect.** Check that the phone and espresso machine are on the same local Wi-Fi. Open **Machine connection** to check the saved address or to pair again using your machine’s current code.

**I want to try the app without pairing.** The recipe library and local journal work offline. Import a compatible shot file to try the detail graphs and replay.

**I can export for Visualizer, but direct sign-in is unavailable.** Export is available by default. Direct sign-in uses a developer’s own registered client ID. See the [Android build notes](android/README.md#build).

## Related development

- **Home Assistant:** A separate dashboard prototype is in development for live recording, exploring saved shots, and comparing weight curves. It can import compatible Companion recipe backups. The prototype reads machine data and runs separately from this Android preview.
- **MerakiThing:** Companion can optionally sync shots and recipes over a paired local connection. Development of the separate MerakiThing project continues. See the [sync details](docs/FEATURES.md#merakithing-shot-and-recipe-sync).

## Development and feedback

Companion is maintained by Rotary Pumpers with development and testing assistance from [OpenAI Codex](https://github.com/codex).

Start with the [Android build and test notes](android/README.md) and the [changelog](CHANGELOG.md). The owner-tested Pixel build preserved the existing journal, recipes, bags, and measured grind totals during an update, and recorded a new espresso shot. The test notes include emulator checks and optional integration results.

For a GitHub issue, include the Companion version, Android version, and what you expected to happen. For a live-connection issue, include the machine model and firmware versions if known. Keep pairing credentials and private journal data out of reports.

## Credits

Thanks to **Claude (Anthropic)** for helping investigate the removal failures and review the clean-reinstall test.

## License

Companion’s original source is licensed under the [Mozilla Public License 2.0](LICENSE). Third-party dependencies and fonts retain their own terms.

## Disclaimer

> [!WARNING]
> **Read this before connecting Companion to an espresso machine.** Companion is experimental community software. It can apply supported recipe settings when connected to a compatible machine service. Keep the machine’s own controls available and check its settings before brewing.

- **Know what this preview includes.** The repository contains the Android source and build instructions. The separate [Beta Test Kit](#beta-test-kit) includes the Android APK and experimental Mac machine installer. The shot journal and recipe library work offline. Live recording requires a compatible Secure Link installation. Read [Machine setup and recovery](#machine-setup-and-recovery) before installing.
- **Know what changes on the machine.** Companion’s optional machine integration adds a background service and makes a reversible startup change. It preserves the original Meraki display executable and MCU firmware. Applying a recipe can change supported settings on a paired machine. Verify the settings on the machine before using them.
- **Respect heat, pressure, and electrical hazards.** Follow the manufacturer’s operating and service instructions. Keep the enclosure closed during ordinary setup and use. If a fault requires internal access, stop and contact a qualified technician.
- **Prepare for data loss or recovery.** Export the journal and recipes you want to keep before changing builds. Keep any machine recovery backup private and available before attempting machine-side changes. Incompatible software, interrupted updates, or storage failure can leave a setup unusable. Recovery and data preservation are not guaranteed.
- **Understand the readings.** Shot timing, dose, and yield depend on the readings received. Cup flow is calculated from scale weight. Nominal pressure and pre-infusion settings are not measured pressure curves. Use the graphs as brewing aids and use the manufacturer’s procedures for safety checks.
- **Protect pairing and network access.** Pair only with equipment you own or administer. Use a trusted local network and keep pairing QR codes, keys, and backups private. Keep machine services off the public internet. Review what you share with third-party services, including any tasting notes.
- **Check compatibility after an update.** Android builds, machine firmware, and machine-side services can change independently. Check the [documented test combinations](android/README.md#review-status) and verify basic operation before relying on live recording or recipe application after an update.
- **Check your warranty and service terms.** Ask the seller or manufacturer how third-party software may affect service for your machine. Describe your setup accurately if you request service. Rights protected by applicable law remain in effect.
- **Independent project and third-party rights.** Rotary Pumpers develops Companion independently of MerakiTech. Product names identify equipment and integrations. The release does not distribute manufacturer firmware. Third-party components retain their own licenses. Follow applicable laws and license terms.
- **Warranty, liability, and support.** The software is provided as is under the [Mozilla Public License 2.0](LICENSE). See sections 6 and 7 for the warranty disclaimer and liability limits. Individual support, future compatibility, and recovery are not guaranteed.
