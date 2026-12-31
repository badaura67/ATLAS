---
name: alipay
display: Alipay
packages: ["com.eg.android.AlipayGphone"]
aliases: ["Alipay"]
open: Alipay
description: Payment codes, send/receive payments, transaction bills, balance, and local lifestyle services
---
## Overview
Alibaba's payment and lifestyle services app, Android package name `com.eg.android.AlipayGphone`. Signed-in accounts include balance, Yu'E Bao, bank cards, bills, and membership info, as well as access to local services such as food delivery, transit, and utility bill payments.

## Interface
At the top of the Home tab are quick-access shortcuts such as "Scan", "Pay/Collect", "Transport", and "Pocket", followed by an app grid and recommended content. Bottom tabs typically include Home, Fortune, Life, Messages, and Me. The search bar at the top of the Home tab lets you search by service or merchant name.

## Features
- **Pay/Collect**: Open from "Pay/Collect" on the Home tab to access your payment code and receive code; the payment code screen shows a barcode, QR code, and preferred payment method.
- **Scan**: Open from "Scan" on the Home tab to scan QR codes or pick a QR code image from the photo album.
- **Bills**: "Bills" under the "Me" tab lists income and payment records chronologically. Tapping an entry shows the amount, status, merchant, order number, and payment method; you can filter by month or search by merchant name at the top.
- **Balance and Yu'E Bao**: Check your balance under "Me". The "Yu'E Bao" page displays the total amount, earnings, and transfer-in/transfer-out options.
- **Pocket**: "Pocket" on the Home tab stores coupons, membership cards, IDs, and tickets/vouchers.
- **Transfer**: Open "Transfer" from the Home tab or "More" to transfer funds to an Alipay account, bank card, or recipient found by phone number.

## Known Behaviors
Shortcuts in the Home app grid and bottom tabs sometimes share the same name but lead to different channels. Switching the payment code screen to the background and returning refreshes the barcode and QR code. Bills are displayed per transaction; after a refund, a separate refund record appears alongside the original transaction.
