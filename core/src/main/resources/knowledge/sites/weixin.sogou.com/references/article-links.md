# Card and Link Structure

Article cards sit inside `.news-list li` (falling back to `ul li` if unavailable); each card contains an Official Account name and a redirect `href`.

Within a batch of results, if at least two non-empty links are distinct, those links can serve as identifiers separating cards. If links repeat or only one result is present, links cannot distinguish cards; use the search page URL, keyword, and card text instead.

Redirect `href` values are encrypted, short-lived, and may be reused across multiple cards. Displayed account names are self-chosen labels and do not prove a verified legal entity.
