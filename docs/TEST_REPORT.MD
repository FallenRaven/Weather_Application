I tested the Json parsing and the data transformation since it happens in the same functions

User interaction scenarios

Searching by place name
Starting state: Not supported
Action taken: No action
Expected result: No result

Searching by coordinates
Starting state: On the homescreen
Action taken: Enter coordinates and press a button
Expected result: Current weather information and more details button appear

Switching from homescreen to detailscreen
Starting state: On homescreen efter successfully searching by coordinates
Action taken: Press “More Details” button
Expected result: Arriving on detailscreen

Switching from detailscreen to homescreen
Starting state: On detailscreen
Action taken: Press back button or use back swipe gesture
Expected result: Arriving on homescreen

Pulling to refresh
Starting state: On any screen
Action taken: Pull from the top of the screen
Expected result: No update

Recovering from API error
Starting state: Not supported
Action taken: No action
Expected result: User searches again
