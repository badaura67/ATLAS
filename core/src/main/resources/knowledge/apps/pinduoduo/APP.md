---
name: pinduoduo
display: Pinduoduo
packages: ["com.xunmeng.pinduoduo"]
aliases: ["Pinduoduo", "PDD"]
open: Pinduoduo
description: Shopping app for product search, group buying, orders, and logistics tracking
---
## Overview
Pinduoduo's shopping app, Android package name `com.xunmeng.pinduoduo`. Products display two prices: a group-buy price and an individual-purchase price. The account stores orders, addresses, favorites, and coupons.

## Interface
The top of Home has a search bar, followed by channel shortcuts and a product feed. The bottom navigation bar typically has Home, Categories, Duoduo Video, Chat, and Personal Center. Search result pages show product images, titles, group-buy prices, individual-purchase prices, units sold via group buy, and shop names.

## Features
- **Search Products**: Enter keywords in the Home search bar; the results page provides sorting and filters such as Overall, Sales, and Price.
- **Product Details**: Opening a product shows variant selection, group-buy price, individual-purchase price, group-buy units sold, reviews, shop entry, and "Start Group Buy" / "Buy Alone" buttons.
- **Group Buying**: Product detail pages display ongoing group buys; after joining one, you wait for the group to fill. If it does not fill, the order is refunded.
- **Orders**: "My Orders" inside "Personal Center" groups orders under Unpaid, To Share, To Ship, To Receive, and To Review. Detail pages include order number, actual amount paid, tracking number, and shipping address.
- **Logistics**: "Track Package" inside order details shows the carrier name and step-by-step tracking history.
- **Chat**: The bottom "Chat" tab contains the list of message threads with merchants.

## Known Behaviors
On the same product page, the "Group-Buy Price" and "Individual Price" are two different amounts, and prices also change when switching variants. Prices shown in the Home feed, search results, and product detail page may differ due to coupons. Orders in the "To Share" status are already paid for, awaiting more participants to complete the group buy.
