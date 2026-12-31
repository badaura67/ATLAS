---
name: jd
display: JD
packages: ["com.jingdong.app.mall"]
aliases: ["JD", "JD.com", "Jingdong", "JD Mall"]
sites: ["jd.com"]
open: JD
description: Shopping app for product search, first-party and third-party stores, orders, and logistics
---
## Overview
JD's shopping app, Android package name `com.jingdong.app.mall`. Products are sold either as JD Self-Operated (first-party) or by third-party stores. Signed-in accounts include cart, orders, addresses, coupons, and Plus membership info.

## Interface
The Home tab has a search bar at the top, followed by channel shortcuts and a recommendation feed. Bottom tabs typically include Home, Categories, Discover, Cart, and Me. Search results can be sorted by Relevance, Sales, or Price, and filtered by options such as "JD Self-Operated" and "JD Logistics".

## Features
- **Product Search**: Enter keywords in the Home search bar; results display product image, title, price, review count, store name, and "Self-Operated" badge where applicable.
- **Product Details**: Variant selector, price, reviews, store link, "Add to Cart", and "Buy Now"; self-operated items indicate fulfillment and after-sales provider.
- **Cart**: Bottom "Cart" tab groups items by store and promotion, letting you select items, adjust quantities, and view the discounted total.
- **Orders**: "My Orders" under "Me" groups orders by status; detail pages include order number, actual paid amount, payment method, invoice info, and tracking number.
- **Logistics**: "Track Logistics" on the order detail page shows the courier, waybill number, and step-by-step tracking timeline.
- **Price Protection**: Eligible self-operated orders allow requesting price protection from the order detail page.

## Known Behaviors
The same product often has separate listings for self-operated and third-party sellers, with different pricing and delivery times. Promotions inside the cart can cause the total amount to change depending on which items are checked. A "JD Logistics" badge in search results does not mean the item is "JD Self-Operated".
