---
name: taobao
display: Taobao
packages: ["com.taobao.taobao"]
aliases: ["Taobao", "Mobile Taobao"]
sites: ["taobao.com"]
open: Taobao
description: Shopping app for product search, stores, cart, orders, and logistics tracking
---
## Overview
Alibaba's shopping app, Android package name `com.taobao.taobao`. Products come from both Taobao stores and Tmall stores. The account holds the shopping cart, favorites, orders, addresses, and coupons.

## Interface
The top of Home has a search bar, followed by category shortcuts and a recommendation feed. Bottom tabs typically include Home, Explore, Messages, Cart, and My Taobao. Search result pages allow sorting by Overall, Sales, Price, etc., and filtering by price range, shipping origin, and other criteria.

## Features
- **Search Products**: Enter keywords in the Home search bar; results display product image, title, price, sales volume, store name, and shipping origin.
- **Product Details**: Opening a product shows variant selection, price, review count, store entry, "Add to Cart", and "Buy Now".
- **Cart**: The bottom "Cart" tab groups items by store, allowing selection, quantity changes, viewing totals, and selecting an address at checkout.
- **Orders**: "My Orders" inside "My Taobao" groups orders into Unpaid, To Ship, To Receive, and To Review. Detail pages include order number, amount, tracking number, and shipping address.
- **Logistics**: "Track Package" inside order details shows the carrier company, tracking number, and step-by-step transit events.
- **Favorites**: Products and stores are favorited separately under two distinct entries in "My Taobao".

## Known Behaviors
Identical products often have many listings from different stores with widely varying prices. Product cards in the Home feed look similar to search result cards, but tapping them follows different navigation paths. Unavailable items in the cart are automatically grouped together and excluded from the subtotal.
