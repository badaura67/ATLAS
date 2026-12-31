---
name: amazon.com
display: Amazon
domains: ["amazon.com", "amazon.sg", "amazon.co.uk", "amazon.de", "amazon.co.jp"]
aliases: ["Amazon", "Yamaxun"]
apps: ["amazon"]
open: amazon.com
mode: desktop
description: Cross-border e-commerce platform to search products, inspect prices/variants/stock, and add to cart.
---
## What it is

A global e-commerce platform. Each regional site (.com, .sg, .co.uk, .de, .co.jp) has its own catalog, pricing, stock, currency, and shipping options.

## Pages and URLs

- Search: Open `/s?k=<keyword>` on the target regional site with a URL-encoded keyword.
- Product detail: Use the clean canonical link keyed by ASIN. Cards on search pages may be wrapped in ad redirect links.
- When no region is specified, the site redirects to a regional store based on visitor location.

## Features

- **Search**: Publicly accessible. Each result includes ASIN, title, price and currency, rating, and review count; sponsored placements are labeled.
- **Product detail**: The buy box shows the primary price, stock, and seller terms; used and third-party offers are listed separately. For items with variants (color, size, etc.), the initial price applies only to the default selection and changes when another variant is selected.
- **Add to cart**: The Add to Cart button on the product detail page; after success, an Added to Cart confirmation appears.

## Known behavior

- Regional redirects may hide prices or show currencies such as SGD or GBP.
- Cart badge counts and button colors update with a delay and may not change immediately.
- Page redesigns or CAPTCHA verification prompts can prevent product details from being read.
