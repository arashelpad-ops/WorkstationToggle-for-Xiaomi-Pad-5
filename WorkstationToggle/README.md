# Workstation Toggle — Xiaomi Pad 5 (root)

A small Android Quick Settings Tile that toggles `settings system miui_dkt_mode` between `1` and `0` using Magisk `su`.

## Build an APK with GitHub Actions (no Android Studio required)

1. Sign in to GitHub and create a **new public or private repository** named `WorkstationToggle`.
2. Extract this ZIP on your computer. Upload the **contents** of the `WorkstationToggle` folder to the repository root (do not upload the ZIP itself). Keep the `.github/workflows/build-apk.yml` path intact. On GitHub, use **Add file → Upload files**; include hidden `.github` folder. If the browser does not show hidden folders, create `.github/workflows/build-apk.yml` using **Add file → Create new file** and paste the workflow from this project.
3. Commit the files to the `main` branch. The workflow should start automatically. Alternatively open **Actions → Build Workstation Toggle APK → Run workflow**.
4. Wait for the workflow to finish with a green check.
5. Open that workflow run, scroll to **Artifacts**, and download `WorkstationToggle-debug-apk`.
6. Extract the downloaded artifact ZIP. Install `app-debug.apk` on the Xiaomi Pad 5.
7. Open the app once if needed, add the **Workstation** tile from the Quick Settings tile editor, then tap it. Approve the Magisk superuser prompt for Workstation Toggle.

## Notes
- This is an unsigned **debug APK**; Android can install it normally after allowing installation from the browser/file manager used.
- Requires a rooted device with Magisk `su` access and Android 7.0+.
- The tile reads `miui_dkt_mode` when Quick Settings starts listening and toggles it on tap.
- This is unofficial and may behave differently on other MIUI/HyperOS builds. Test carefully.
