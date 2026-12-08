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
Pilot Logbook (Android)  ──writes──▶  secret GitHub gist (roster.json)  ◀──reads──  Family Roster (this app)
```

- In the logbook: **More → Roster settings → Share roster with family**.
  - Paste a GitHub token that has only the **gist** permission. You can [create one here](https://github.com/settings/tokens/new?scopes=gist&description=Family%20roster).
  - Then tap **Start sharing** and **Send link**.
- After that, the logbook updates the gist each time the roster changes: on import, on edit, or when it is removed.
- **Stop sharing** deletes the gist, and the family link stops working.
- What is shared: your first name, home base (optional) and the duties (dates, codes, times, airports). Your flight log, crew names and keys are never shared.
- The gist is *secret*: it isn't listed or searchable, but anyone with the link can open it.

## Publishing (one-time)

The app is plain HTML hosted free on GitHub Pages:

1. Keep this repository **public**. It holds no roster data. GitHub Pages on a private repository needs a paid plan.
2. Go to **Settings → Pages → Build and deployment → Source** and choose **GitHub Actions**.
3. Every push to `main` publishes to `https://<user>.github.io/family-roster/`.

If the repository name or GitHub user changes, update `FAM_APP` in the logbook's `index.html`.

## Files

- `index.html` – the whole app
- `airports.js` – city names for airport codes (OurAirports, public domain)
- `sw.js`, `manifest.webmanifest`, `icon-*.png` – install to home screen and work offline
- `.github/workflows/pages.yml` – publishing
