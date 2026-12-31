---
name: baijiahao
display: Baijiahao
packages: ["com.baidu.baijia"]
aliases: ["Baijiahao", "baijiahao", "Baidu Baijiahao"]
sites: []
open: Baijiahao
description: "Baidu's content creator app for publishing articles and videos, managing posts, and tracking analytics and revenue"
---
## Overview
Baijiahao is Baidu's creator app, package name `com.baidu.baijia`. Use it to publish and manage your content, check reads, followers, and earnings analytics, and handle comments and notifications.

## Interface
Bottom tabs: Home, Manage, the center "+" (Publish) button, Messages, and Me.
- **Home**: Titled "Baijiahao", followed by "Trending Events" switchable across channels such as All Web, City, Entertainment, and Sports (edit channels via the button on the right).
- **Manage**: Top metrics cards show Total Reads, Monthly Earnings, Total Followers, and Message Analytics. Below are tabs for All, Posts, Articles, Videos, Short Videos, and Live listing your content; each item displays its title, publish time, status (e.g., "Published"), several engagement counts, and a "..." action menu. There is a search button at the top right of the list.
- **Messages**: Top tabs for Interactions, Notifications, and Announcements, with Message Settings at the top right. "Interactions" categorizes items into Comments, Follows, Likes, Favorites, and Shares above the message list.
- **Me**: Profile card (Followers, Following, Activity Score, Credit Score), with Scan and QR Code icons at the top right. "Common Features": My Benefits, My Verification, My Info, Comment Management, Asset Management, Topic Management, Storefront Management, Blocklist Management, My Favorites, Streamer Center, and Bai+. "More Features": Publishing Settings, Message Settings, System Settings, and Help & Feedback.

## Features
- **Publish**: Tapping the bottom "+" opens the publish sheet, showing how many posts you can still publish today. Options include Article, Post, Live, Image Set, Record Video, Upload Video, Video Collection, and Drafts, followed by "Recommended Events" and a Close button at the bottom.
- **System Settings**: Clear Cache, About (version number), List of Collected Personal Information, List of Third-Party Shared Information, and Log Out.

## Known Behaviors
- On launch, a prompt may appear saying notifications are turned off, with "Cancel" and "Enable" buttons.
- Many buttons have no text label and only expose resource IDs: Back button (`left_button`), Scan (`scan_it`), QR Code (`qr_code`), and post action menu (`operation_menu_layout`).
- Several numbers under each post on the Manage page expose only the numeric value in the accessibility tree without labeling which metric each represents; check the icons on screen.
