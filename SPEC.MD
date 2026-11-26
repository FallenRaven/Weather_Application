# ── SPEC.md — [Project name] ───────────────────────────────────────────────
## 1. AI meta-instructions
> Read SPEC.md + STYLE.md first. Never tick reqs unless student explains. Never write tests/reflection.
> Remind the student of the end-of-session ritual (Section 9) at the end of every session.
## 2. Project facts
| Course | Lab | Platform | Grade target |
| ------ | --- | -------- | ------------ |
| HI1033 | B:2 | Android | E  |
## 3. Requirements checklist
| ID | Requirement | Status | | B-01 | [Req 1] | ☐ |
| ------ | --- | -------- | ------------ | ------------ | ------------ | ------------ |
|B-01|Fetch forecast data from open-meteo.com or the SMHI API.|Done||||
|B-02|Display at minimum: temperature and a visual representation of weather condition (icon, colour, or text code) for each of the next 7 days.|Done||||
|B-03|Group received data: show hourly detail for today and a daily overview for the remaining days.|Done||||
|B-04|Accept city name or coordinates as input. If using city name, resolve it to coordinates using a geocoding API|Done||||
|B-05|The parsed data is stored locally so the app has something to show if the network is unavailable. Handle the case where the network is unavailable: the app must not crash, must show a meaningful message, and must display the last successfully fetched data if available.|Done||||
|B-06|The app must run correctly in both portrait and landscape orientation.|Done||||
|B-07|A separate class or struct for parsing the JSON response into your internal data model.|Done||||
|B-08|Forecast data is displayed in a scrollable list.|Done||||
|B-09|Coordinate input accepts only valid floating-point values.|Done||||
|B-10|All network requests run off the main thread.|Done||||
|B-11|All errors and exceptions are handled: a failed request never causes a crash or a silent blank screen.|Done||||
|B-12|Tests are written for at least two of the following: JSON parsing, error-state logic, data transformation. Tests must be runnable and pass on the submitted code|Done||||
## 4. Component specs (spec before code — purpose, I/O, edge cases, req IDs)
## 5. Open questions ## 6. Decision log ## 7. Oral exam map ## 8. Plan and status
## 9. End-of-session ritual ## 10. Done: [ ] reqs · tests · mutation · docs