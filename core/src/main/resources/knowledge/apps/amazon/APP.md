---
name: amazon
display: Amazon
packages: ["com.amazon.mShop.android.shopping"]
aliases: ["Amazon", "amazon"]
sites: ["amazon.com"]
open: Amazon
description: "Global e-commerce shopping: product search, price comparison, cart, and order tracking"
---
## Overview
Amazon is a global cross-border e-commerce shopping app, package name `com.amazon.mShop.android.shopping`. See `amazon.com` for website knowledge. It supports searching for products, checking out, and tracking deliveries across regional storefronts.

## Interface
The bottom navigation bar has four tabs: "Home", "You", "Cart", and "Menu" (three horizontal lines).
- **Home**: Full-width search bar at the top with camera scan (for barcodes or objects) and microphone icons; a persistent "Deliver to..." address pill below the search bar; the main feed displays flash deals, recommendations based on browsing history, and category guides.
- **Search Results Page**: Top bar offers Filters (brand, Prime-exclusive, price range, rating, seller qualifications) and sorting (Featured, Price low to high, Avg. customer review). Promotional cards marked "Sponsored" are mixed into the product feed.
- **Product Detail Page**: Image carousel at the top; full product name, star rating and review count, price, and discount in the middle; variant selectors (size, color, capacity), fulfillment/seller info (Ships from / Sold by), yellow "Add to Cart" button, and orange "Buy Now" button below.
- **Account Page ("You")**: Top row persistently shows "Your Orders", "Buy Again", "Your Account", and "Your Lists".

## Features
- **Search and Filtering Out Ads**:
  - Type the full product name or model number in the top search bar. Prioritize organic results in the list and watch for ad placements labeled with small "Sponsored" text.
- **Add to Cart and Safe Price Comparison**:
  - After opening a product, verify that the correct color or size variant is selected and check stock status (In Stock / Only X left).
  - For procurement or price-comparison tasks, prefer tapping the yellow "Add to Cart" button; **avoid tapping the orange "Buy Now" button casually**, as it may trigger 1-Click ordering and charge the default credit card immediately.
- **Order Tracking**:
  - Open the bottom "You" tab and tap "Your Orders" to view recent order details and live shipping progress ("Track Package").

## Known Behaviors
- **Country and Storefront Switching**: Amazon regional storefronts are independent. If the currency or inventory looks unexpected, check the "Country & Language" setting in the Menu, since different regions use different shipping addresses and delivery fees.
- **1-Click Purchase Pitfall**: When 1-Click ordering is enabled, tapping "Buy Now" immediately completes payment and places an order—exercise extra caution during automated tasks.
- **Prime Membership Popups**: Checkout or browsing frequently displays Prime subscription or free-trial prompts; tap "No, thanks" to dismiss them.
