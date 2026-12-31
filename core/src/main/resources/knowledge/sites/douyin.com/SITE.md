---
name: douyin.com
display: Douyin
description: Douyin web livestream products, pricing endpoints, lucky bags, and mobile shop entry points
domains: ["douyin.com", "jinritemai.com"]
aliases: ["Douyin", "Douyin Shop", "Douyin E-commerce", "douyin", "douyinshop"]
apps: ["douyin"]
open: douyin.com
mode: desktop
---
## What it is
A short-video platform that also includes an e-commerce mall and livestream shopping. Short videos, shop, and livestreams are three distinct modules. On mobile it maps to the Douyin app; web livestreams live on `live.douyin.com`, and e-commerce products and storefronts live on `jinritemai.com`.

## Pages and URLs
Web livestreams are hosted under `live.douyin.com`.

## Features
- **Livestream products**: Product data comes from API responses; the pinned product card on screen is not always visible.
  - A `promotions/pop` response appears when the featured product changes; the full catalog arrives in `promotions/page`, refreshed by tapping "All products" on the livestream page. Clicking an individual product card navigates away from the livestream.
  - Each item has two IDs: `promotion_id` identifies a specific listing slot in that stream, while `product_id` identifies the underlying product. The same item may be pinned and removed repeatedly.
  - The `min_price` field is in fen (0.01 RMB); `-1`, `0`, or a missing field means no price was provided, not free. The same product can show different prices across pop and page responses.
  - Always use the redirect URL returned in the API response as the canonical product link.
- **Livestream lucky bags**: Requires signing in.
  - The lucky bag widget sits in the top-left corner of the player and displays only a countdown timer without a "Lucky Bag" label; it repaints continuously and shifts position, so locate it by DOM structure.
  - The lucky bag detail endpoint is requested only once upon entering the livestream and does not re-fire on page refresh; appearances and draw results are pushed via the livestream socket.
  - Check the user's own status fields in the response to see whether participation requirements are met; a requirement item's own `status` field does not mean completed. Use the exact passphrase string from the response when a phrase requirement applies. Some conditions spend diamonds.
  - Draw results appear on screen only at the moment of the draw and cannot be queried afterward.

## Known behavior
- An empty API response may indicate risk control or that the request has not been captured yet, not that the stream has no products.
- On-screen product index numbers alone are unreliable; blur or overlays can cause mismatches.
