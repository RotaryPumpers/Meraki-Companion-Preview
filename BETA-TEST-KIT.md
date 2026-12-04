# Meraki Companion Beta Test Kit

**Current kit: Beta 5.3 (build 106)** — for Meraki display software **1.1.1-70**.

➡️ **Download:** [Meraki Companion Beta 5.3](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/tag/v0.4.70-beta.5.3)
Download `RP-Meraki-Companion-Beta.5.3-Build.106.zip`, extract it, and open **START-HERE.md**.

## Who it's for
- US 110 V Meraki with controller firmware **5.1.4** and display software **1.1.1-70**
- A Mac and an Android phone on the same home network as the machine

## What setup does
1. **Check compatibility** (menu 6). Changes nothing.
2. **Install** (menu 1). Saves a verified recovery backup on your Mac, then restarts the machine for you.
3. **Pair your phone** (menu 2). Scan the QR code in Companion and wait for READY.
4. **Remove Companion** (menu 7) at any time. Restores the original Meraki startup.

## Update from Beta 5.2 or 5.2.1

Open the new APK on your phone and choose **Update**. You keep your journal, machine installation and pairing. No Mac setup is needed.

If you installed with the 5.2 Owner Test kit, run this kit's Mac setup and choose **1 Install** to update the machine, then **2 Pair phone**.

## Kit files

- `Mac/`
- `SHA256SUMS`
- `START-HERE.md`
- `Source/`
- `Start-Setup.command`
- `VERIFY.json`
- `machine/`
- `phone/`
- `validation/`

Android 0.4.70 (version code 106).

## Owner testing on 1.1.1-70 — December 2–3, 2026
Tested on one US 110 V Meraki (MCU 5.1.4) and a Pixel 8 Pro.
- Clean install to READY on the phone: about 4 minutes. Machine back after each automatic restart in under 25 seconds.
- Shots recorded and saved with time, weight and curve.
- Recipes applied dose, yield, temperature and pre-infusion, plus Home color and name.
- Water-tank-removed detection; backflush no longer disconnects Companion or saves as a shot.
- Removal restored the original startup with no Companion files left; reinstall worked.
- A full 139-shot journal backup imported completely (5.2.1).

## Known limitations
- Two backflush programs started within 90 seconds of each other may be logged as one. Add one by hand in **Care → Backflush → Mark Done**.
- The Mac launcher isn't notarized. The first time, macOS may block it; see START-HERE for how to open it.
- Tested on one machine and one phone. Other voltages, firmware and phones are untested.
- Machines still on display 1.1.1-69: Beta 5.2.1 won't install. Update the machine to 1.1.1-70 first.

## Older kits
- **Beta 5.2:** withdrawn, it crashes on a fresh install. Use Beta 5.3.
- **Beta 5.1 and earlier:** pulled or superseded, built for display 1.1.1-69 only.

## Credits
Thanks to Claude (Anthropic) for help investigating removal failures, reviewing release kits, and testing support.