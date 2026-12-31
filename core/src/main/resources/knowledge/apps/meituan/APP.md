---
name: meituan
display: Meituan
packages: ["com.sankuai.meituan"]
aliases: ["Meituan"]
sites: ["meituan.com"]
open: Meituan
description: Food delivery, in-store group buying, hotels & travel, and local lifestyle services
---
## Overview
Meituan's local lifestyle services app, Android package name `com.sankuai.meituan`. The Home screen organizes services into channels such as Food Delivery, In-Store Deals, Hotels & Travel, Movies, and Pharmacy. The account stores orders, addresses, coupons, and membership details.

## Interface
The top of Home has the city selector and search bar. The middle shows service shortcuts such as Food Delivery, Food, Hotels, and Movies, followed by a recommendation feed. The bottom navigation bar typically has Home, Orders, and Me. The Food Delivery channel lists merchants; tapping a merchant opens its menu page and cart.

## Features
- **Food Delivery**: The Food Delivery channel ranks merchants by distance, rating, and sales volume. Each merchant page displays the menu, minimum order amount, delivery fee, estimated delivery time, and spend-and-save promotions.
- **Orders**: The bottom "Orders" tab lists food delivery orders separately from in-store group-buy orders. A food delivery order detail page shows the order number, items, actual amount paid, delivery address, and courier information.
- **Group Buying & In-Store**: Combo deals and vouchers on merchant pages generate voucher codes upon purchase, grouped under "To Use" and "Used" in "Orders".
- **Hotels & Travel**: Search hotels by city, dates, and location; listings display prices, ratings, and room types.
- **Search**: The Home search bar searches merchant names, dish names, and categories.

## Known Behaviors
The "Food Delivery" shortcut in the Home grid and the "Food Delivery" entry in the bottom bar or channel page may follow different navigation paths. Delivery fees and estimated delivery times on a merchant page change with the selected address. The same merchant maintains separate orders for group buying and food delivery, so they do not appear in the same list.
