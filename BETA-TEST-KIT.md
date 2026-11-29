# Meraki Companion Beta Test Kit

**[Download the Meraki Companion 0.4.60 Beta 5.1 Test Kit (ZIP)](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/download/v0.4.60-beta.5.1/RP-Meraki-Companion-0.4.60-Beta.5.1-Test-Kit.zip)** · [Prerelease notes and warnings](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/tag/v0.4.60-beta.5.1)

The ZIP includes the Companion Android APK and the Mac launcher for installing Secure Link, pairing your phone, rolling back, and removing the machine service. Extract it and open `START-HERE.md`.

This experimental prerelease is for the documented US 110 V machine profile with MCU 5.1.4 and a compatible display build. Run **Check compatibility** before installing.

Beta 5.1 fixes **7 Remove Companion from Machine**. If you already installed Beta 5, open `Start-Setup.command` from the new ZIP on the same Mac and choose **7** directly. Discard downloaded copies of the withdrawn Beta 1 ZIP.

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
