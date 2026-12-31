---
name: uber-eats
display: Uber Eats
packages: ["com.ubercab.eats"]
aliases: ["Uber Eats", "UberEats", "uber eats", "ubereats"]
sites: []
open: Uber Eats
description: "Food delivery: restaurants, menus, and orders"
---
## Overview
Uber Eats is a food delivery app, package name `com.ubercab.eats`.

## Interface
Includes Home/Search, restaurant menus, Cart, and Orders. Restaurant delivery is in a separate channel from Grocery, Convenience, Retail, etc.

## Features
- **Restaurants**: Browse by delivery address to see name, rating, reviews, estimated delivery time, delivery fee, promotions, open/closed status, and links. Both Delivery and Pickup modes are available. Closed restaurants do not show an ETA.
- **Menus**: Item name, category, local-currency price, customization options, and sold-out status. Usually viewable without signing in.
- **Cart**: Shows selected options, quantity, minimum order threshold, fee breakdown, delivery address and unit details, and total. Each tap on Add increments quantity by one.
- **Orders**: Lists past orders and live delivery progress for active orders.

## Known Behaviors
- Restaurants and grocery/retail items live in separate channels.
- Sign-in or verification prompts may appear during browsing.
