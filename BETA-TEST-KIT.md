# Meraki Companion Beta Test Kit

**The Beta 5.1 download has been pulled.** See the [display update compatibility notice](README.md#meraki-display-update-111-70--companion-status) before updating your machine. [Beta 5.1 release notes](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/tag/v0.4.60-beta.5.1)

Beta 5.1 includes **7 Remove Companion from Machine** for machines still on display software 1.1.1-69. If you already have a local copy of the kit, follow the removal steps in `START-HERE.md` before updating the display software.

## Live validation — November 29, 2026

The owner confirmed a clean install of Beta 5.1 on one US 110 V Meraki with MCU 5.1.4 after removing Companion, Secure Link, and the Go-based setup and verifying stock operation.

| Check | Observed result |
| --- | --- |
| Removal and return to stock | The verified backup and removal workflow completed across two restarts. The final check confirmed stock startup and no Companion files or processes. The owner pulled an espresso shot and steamed milk in stock mode. |
| Clean Beta 5.1 install | Staging, backup, activation, and **Check after restart** passed. The launcher confirmed the running services. Phone pairing reached **READY**, and disconnect and reconnect worked. |
| Recording | Secure Link recorded a grinder run and a short brew-water run over certificate-verified TLS. |
| Recipe and Home screen | The owner applied a recipe and confirmed that all selected settings and the assigned grey Home screen color applied. |
| Integrations | The owner confirmed Visualizer and Beanconqueror sync. |

Removal took about 18 minutes including two restarts. The clean install took about 8–10 minutes from starting the kit to **READY**. These are timings from one run.

### Known limitations

- Before the clean install, a private helper cleared files left by an unreleased test build on the owner’s machine. Beta 5.1 does not install those files, so first-time installs do not require that cleanup. The public removal helper still stops on unknown files.
- The Mac launcher is ad hoc signed and lacks Apple notarization. After each restart, wait at least 90 seconds before choosing **7** again, and allow more time if Wi-Fi is still reconnecting.
- This run leaves full espresso-shot recording on the clean install, rollback and backup restoration, a clean APK install on a fresh phone, and first use on a fresh Mac to be tested. Other machine voltages and MCU versions remain unverified.

### Credits

Thanks to **Claude (Anthropic)** for helping investigate the removal failures and review the clean-reinstall test.
