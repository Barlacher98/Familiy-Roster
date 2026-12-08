# Family Roster

A small app for family to follow the pilot's roster. It is linked to the **Pilot Logbook** Android app: every time the roster changes there, this app shows the change too.

Works on Android and iPhone. Open the link in the browser and choose **Add to Home screen** to keep it as an app.

## What family see

- **Right now:** in the air (from → to, landing time), on the ground between flights, on standby, day off or leave, with a progress bar through the duty and "back home about…" when the last flight ends at home base.
- **Next duty:** when it is and the check-in time.
- **Upcoming:** day by day, with every flight, times and city names.
- **Month:** a colour-coded calendar (swipe or ‹ › to change month). Tap a day to see its details.
- **Changes:** when the roster changes, a banner says how many days changed and those days are marked until someone taps "Got it".
- **Times:** shown in the phone's own time zone. UTC is available in ⚙.
- **Language:** English, German or Italian, chosen from the phone's language. It can be changed in ⚙.
- **Updates:** checks for changes every time it is opened and every 5 minutes while open. It also works offline with the last copy.

Try it without a roster: open the app with `#demo` at the end of the address.

## How the link works

```
Pilot Logbook (Android)  ──writes──▶  Firebase (rosters/<random id>)  ◀──reads──  Family Roster (web or Android app)
```

- **Pilot:** in Pilot Logbook, go to More → Roster settings → Share roster with family → **Start sharing** → **Send link**. No account is needed: the app signs in anonymously, and only that sign-in can change or delete its roster.
- **Family:** tap the link (`…/Familiy-Roster/#r=<id>`) and the roster opens in the browser. On Android the page offers **Open in app**. If the app isn't installed, the APK downloads; once it's installed, tapping the link again opens the roster in the app. On iPhone, use "Add to Home screen".
- **Updates:** every roster change in the logbook updates the shared copy, and the app picks it up when opened and every 5 minutes.
- **What is shared:** first name, home base (optional) and duties. The flight log, crew names and keys are never shared.
- **Privacy:** anyone with the link can see the roster. **Stop sharing** deletes it.
- Links from the first version (`#g=<gist>`) still work.

## Publishing (one-time)

The app is plain HTML hosted free on GitHub Pages:

1. Keep this repository **public**. It holds no roster data. GitHub Pages on a private repository needs a paid plan.
2. Go to **Settings → Pages → Build and deployment → Source** and choose **GitHub Actions**.
3. Every push to `main` publishes to `https://barlacher98.github.io/Familiy-Roster/`.

If the repository is renamed, update `FAM_APP` in the logbook's `index.html`.

## Android app

`android/` is a small app that shows this page full screen and opens `familyroster://open?r=<id>` links. It is built by `.github/workflows/android.yml` and published as **FamilyRoster.apk** under Releases ([latest](https://github.com/Barlacher98/Familiy-Roster/releases/latest/download/FamilyRoster.apk)). The page loads live, so changes to the web app reach the Android app without a new APK.

Signing: choose a password and save it as the repository secret `FAMILY_KEY_PASSWORD`. The first build creates `android/keystore/family.p12` with it and commits it. Never change the key or the password, or installed apps can't update.

## Firebase

The project's `apiKey` and `projectId` go in `FB` in `index.html` (and in Pilot Logbook). Firestore rules allow reading one roster by its id, never listing rosters, and writing only by the anonymous user who created it.

## Files

- `index.html` – the whole app
- `airports.js` – city names for airport codes (OurAirports, public domain)
- `sw.js`, `manifest.webmanifest`, `icon-*.png` – install to home screen and work offline
- `.github/workflows/pages.yml` – publishing the web app
- `android/`, `.github/workflows/android.yml` – the Android app
