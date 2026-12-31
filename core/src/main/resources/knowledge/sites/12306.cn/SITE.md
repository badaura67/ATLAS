---
name: 12306.cn
display: Railway 12306
description: Official China Railway website for train ticket search, booking, waitlisting, and travel services
domains: ["12306.cn", "kyfw.12306.cn"]
aliases: ["12306", "China Railway 12306", "Railway Customer Service Center"]
apps: []
open: www.12306.cn
mode: desktop
---
## What it is
Railway 12306 is the official China Railway customer service website, providing train ticket search and booking, waitlisting, orders, membership, station and onboard services, business travel services, and travel information.

## Pages and URLs
- Home: `https://www.12306.cn/`.
- Ticket search and booking: `https://kyfw.12306.cn/otn/leftTicket/init`.
- Fare lookup: `https://kyfw.12306.cn/otn/leftTicketPrice/init`.

## Features
- **Ticket search**: Search trains by travel date, departure station, and arrival station, with filters for departure time, train type, rolling stock type, departure/arrival stations, and seat class.
- **Search results**: The results table includes train number, departure and arrival stations, departure and arrival times, duration, remaining seats per class, and notes; it also indicates discounts, points redemption, and bookable trains.
- **Fare lookup**: Lists fares per seat class by date, train type, and other criteria.
- **Account services**: My 12306 includes train ticket orders, waitlist orders, personal tickets, e-invoices, passenger profiles, and account security; personal data and order features require signing in.
- **Waitlist**: Sold-out seat classes may offer a waitlist option; waitlist orders track statuses such as pending payment, pending fulfillment, and processed.

## Known behavior
The ticket and fare pages load dynamically, so the initial table may be empty until a search is submitted. Group labels for train types and seat classes may differ between the ticket search page and the fare lookup page. The home page mainly links to service entries, while the full train table lives on the ticket search page.
