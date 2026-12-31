---
name: boss-zhipin
display: BOSS Zhipin
packages: ["com.hpbr.bosszhipin"]
aliases: ["BOSS Zhipin", "Boss Zhipin", "boss zhipin", "BOSS", "Zhipin", "bosszhipin"]
sites: ["zhipin.com"]
open: BOSS Zhipin
pace: careful
description: "Job hunting app: search positions, view details, message recruiters directly, and send resumes"
---
## Overview
BOSS Zhipin is a recruitment and job-hunting app, package name `com.hpbr.bosszhipin`. Job seekers search openings, view job details, greet and chat directly with recruiters, and share their online resume. Web version: `zhipin.com`.

## Interface
The main layout typically uses bottom tabs such as "Jobs", "Messages", and "Me", varying slightly by version.
- Jobs page: Search bar at the top and a list of job cards below (one card per job: title, salary, location, experience, education, company). You can tap Filter or open a job card for details.
- Job details: Job title, salary, location, experience, education, company (funding stage, size, industry), recruiter (name, title, online status), benefits, tags, job description, company overview, and work address.
- Messages page: Conversation list with recruiters; chats started via "Chat Now" appear here.
- Me page: Online resume, job preferences, plus "Who Viewed Me", "Saved Jobs", and more.

## Features
- **Search Jobs / Filter**: Keyword + city, then filter by salary, experience, education, company size, industry, etc., matching the web version's filter set.
- **Job Details**: View salary, requirements, company, recruiter, and job description.
- **Chat Now**: Send an initial greeting to a job's recruiter and open a chat thread with them.
- **Chat**: Exchange text messages with the recruiter; the recruiter can view your online resume. Image/file attachment support varies by version.
- **Online Resume**: Maintained under "Me"; after tapping "Chat Now" or "Interested", the recruiter can view this resume directly without uploading a separate file.
- **Login**: Phone number + SMS verification code, WeChat, or one-tap login.

## Known Behaviors
- Opening while signed out goes straight to the login page: "WeChat Login", "One-Tap Login", and "Other Login Methods", with checkboxes below for the user agreement and privacy policy. Tapping Back at the top left opens the phone number login page (phone number, "Next", "Can't receive SMS", plus WeChat, QQ, and other options); pressing Back again exits the app. There is no guest browsing entry.
- Excessive request frequency triggers anti-bot controls: a CAPTCHA or messages like "Frequent access" / "Unusual environment". Wait a while or switch networks before retrying.
- There is a daily cap on how many recruiters you can contact (observed at 150 people); once reached, "Chat Now" shows "You have reached the communication limit".

## Common Workflows
- **Job Hunting**: Search jobs -> Filter -> View details -> Tap "Chat Now" to greet -> Chat and let the recruiter view your resume. See `references/job-application.md` for detailed steps.
