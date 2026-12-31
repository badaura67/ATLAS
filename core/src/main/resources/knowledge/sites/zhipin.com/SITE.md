---
name: zhipin.com
display: BOSS Zhipin
domains: ["zhipin.com"]
aliases: ["BOSS Zhipin", "Boss Zhipin", "boss zhipin", "Zhipin", "zhipin"]
apps: ["boss-zhipin"]
open: www.zhipin.com
mode: desktop
pace: careful
description: Job-hunting site to search listings by city, keyword, and filters, and view job details and salaries
---
## What it is
The web version of BOSS Zhipin, where job seekers search openings and view job details. Also has a mobile app of the same name (see `boss-zhipin`).

## Pages and URLs
- Home: Opening `https://www.zhipin.com/` redirects to a city home page such as `/shenzhen/?seoRefer=index`; click `<city> [Switch]` at the top to change cities.
- Search: `https://www.zhipin.com/web/geek/jobs?query=<url-encoded-keyword>&city=<city-code>` opens directly (`/web/geek/job?...` redirects to `/web/geek/jobs`). The page title shows the selected city (e.g., `Shanghai Jobs - ...`), which can be used to verify the city.
- City codes are 9 digits, such as Nationwide `100010000`, Beijing `101010100`, and Shanghai `101020100`; see `references/cities.md` for all cities.
- Filters: Selecting filters adds query parameters such as 3-5 years experience (`experience=105`), Bachelor's degree (`degree=203`), salary 20-50K (`salary=406`), and company size 100-499 (`scale=303`); see `references/filters.md` for all codes.
- Recommended jobs: When signed in, opening `/web/geek/jobs` without a search term shows recommendations based on job preferences; `/web/geek/job-recommend` and the home page "More" link under featured jobs also redirect here. Above the list are tabs for Recommended, each saved job preference (role + city), and a `+` button to add one; below are filter chips (city, job type, salary, experience, degree, industry, company size, Clear).
- Job detail: `/job_detail/<job-id>.html`, where the ID is an alphanumeric string of 20+ characters. Every card link in the list points to this URL.

## Features
- **Job list**: Signing in is required to see all results. Each listing shows title, salary, location, experience, degree, company name, funding stage, size, industry, tags, benefits, and recruiter.
- **List API payload**: The list fetches `POST /wapi/zpgeek/search/joblist.json` in batches of 15, firing twice on initial load (items 1-15 and 16-30). `zpData` returns `resCount` (total matches), `hasMore`, `lid`, and `jobList`; see `references/joblist-fields.md` for item fields. Plaintext salary is in `salaryDesc` (e.g., `40-70K x 15 months`). These responses can be inspected with `web_capture`.
- **Job detail**: Clicking a job card opens details in the right pane without changing the URL; navigating directly to the detail URL renders a full page. It includes job title, hiring status, salary, location, experience, degree, company metadata (stage, size, industry), recruiter (name, title, online status), benefits, tags, description, company intro, registration info, office address, and update time. Salary text on the full detail page is normal plain text.
- **Start chat**: Starts a chat with the job's recruiter. The job card itself has no chat button (only the job title and company name are links; clicking elsewhere on the card loads the right pane). In the right pane on search and recommendation pages, the button sits under the job title alongside Save, Report, and WeChat share; on the full detail page it sits near the top next to Interested.
- **Sign in**: `https://www.zhipin.com/web/user/` supports phone + SMS code, WeChat, or scanning via the mobile app.

## Endpoints
- Filter definitions: `https://www.zhipin.com/wapi/zpgeek/search/job/condition.json` returns JSON containing `experienceList`, `degreeList`, `salaryList`, `scaleList`, `stageList`, `jobTypeList`, etc., each item shaped `{code, name}`.
- Cities: `https://www.zhipin.com/wapi/zpgeek/search/job/hot/city.json` (hot cities) and `https://www.zhipin.com/wapi/zpCommon/data/cityGroup.json` (all cities grouped by pinyin initial), also plain JSON.

## Known behavior
- Salary digits in the list and right-hand detail pane are rendered using a custom obfuscation font, so extracted DOM text drops digits (leaving fragments like `-K` or bare units). The same listing inside `joblist.json` contains plaintext `salaryDesc`.
- When signed out: the header shows Sign in / Register, the list shows only the first few listings (4 observed), and a prompt below asks you to sign in for more jobs.
- On first load of a search page, the URL may briefly carry `_security_check=1_<timestamp>`, which disappears once the page finishes loading.
- Headhunter listings are tagged as headhunters and show anonymized company names (e.g., "a well-known listed manufacturer").
- Recommendation feeds mix in loosely related roles (such as sales or business development).
- The right-hand detail pane shows prompts encouraging users to chat in the mobile app.
- Salary filters match overlapping ranges: filtering `20-50K` may still include `11-22K` listings.
- After hitting the daily outreach limit and clicking Start chat, a modal titled "Daily chat limit reached" appears saying you have already contacted 150 recruiters today (150 observed) with a single OK button, overlaying the same URL.
- Excessive request frequency or unusual environments trigger anti-bot controls: API responses report an abnormal environment (observed risk codes `31` and `37`), and pages may show a CAPTCHA.
