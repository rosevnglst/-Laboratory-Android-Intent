# TODO 12 · Test Log and Reflection

Name: ____________________  Section: ________  Date: ____________

Device or emulator used (name and API level): Yes
Does it have a map app? (yes / no / tested both): Yes

## Self-check result

LabSelfCheckTest: 8/ 8 passed. If any failed, write the test name and what you think caused it:

## Manual tests

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|------|-----------------|-----------------|---------------|-------|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo · Seats: 40 · National University Manila | Display the correct event details. | Event details were displayed correctly. | Yes
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 | Display 0 seats. | The screen displayed 0 seats. | Yes
| 3 | Blank title | (spaces), 40 | Error on title, stays on form |Show a title error and stay on the form. | Title error appeared, and the form remained open. | Yes
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form |Show a seats error and stay on the form. |Seats error appeared, and the form remained open. | Yes
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form |Reject the large number and show an error. |Input was rejected, and an error appeared. | Yes
| 6 | Missing data | SEATS and VENUE putExtra lines commented out | Seats unavailable · Venue unavailable · map button disabled |Display seats and venue as unavailable and disable the map button. |Missing data was displayed as unavailable, and the map button was disabled. | Yes
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and the screen stays open | Open the map app or display a fallback message. |The map request was handled correctly without crashing. | Yes

Screenshots attached (file names): ______________________

## Reflection (3–5 sentences)

Explain:
1. Why does opening Event Details use an **explicit** Intent?\
   - I used an explicit Intent because I already know which activity the app needs to open. 
   It directly opens EventDetailsActivity from MainActivity. 
   It also allows me to pass the event title, seat count, and venue to the next screen

2. Why does opening the venue use an **implicit** Intent?
   - I used an implicit Intent because the venue needs to be opened in an external map application. 
   Instead of specifying a particular app, I let Android find an available application that can display the location. 
   This makes the feature more flexible.
   
3. How does the receiver tell **0 seats** apart from **missing** seat data?
   - I used -1 as the default value when receiving the seat count because zero is a valid input. 
   If the received value is zero, the app displays Seats: 0. 
   If the seat data is missing, the app receives the default value of -1 and displays "Seats unavailable."
> 
