---
name: uber
display: Uber
packages: ["com.ubercab"]
aliases: ["Uber", "uber"]
sites: []
open: Uber
description: Ride types, fares, and trips
---
## Overview
Uber is a ride-hailing app, package name `com.ubercab`.

## Interface
Bottom tabs include Home, Services, Activity, and Account. Enter a trip via "Where to?" on Home; use Later and similar entries to schedule a ride for a specific time.

## Features
- **Fare Estimates**: After entering pickup and destination, the app lists ride types with vehicle name, estimated price in local currency, ETA, passenger capacity, and surge pricing. Prices usually require signing in.
- **Trips**: Activity shows past and active trips; booked rides display the driver, license plate, and arrival time.

## Known Behaviors
- The default pickup location uses device GPS, though it can be changed to an address in another city via the "Search another city" option.
- Address input fields have an `X` clear button; after typing, pick the matching entry from the autocomplete suggestions.
- Airport destinations prompt follow-up questions such as "Which airline", which can be bypassed with "Skip".
- Input field contents may mutate while typing, so re-read the field after entering text.
