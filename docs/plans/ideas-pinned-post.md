# Read this first: how ideas work

This category is where you can suggest Android TV apps and patches, and vote on what other people have suggested. Phone ideas go to the [phone patch source's discussions](https://github.com/semicoloncolonel/mobile-enhancement-patches/discussions/categories/ideas).

## How to suggest and vote

1. Search the ideas first. If your idea is already here, upvote it with the arrow on the first post. A comment that says only "+1" does not count as a vote.
2. If it is not here, post it with the form. One app or patch per post, so each idea gets its own votes.
3. If you can add something new, such as a screenshot, a newer version, or a project that already patches the app, add it as a comment.

## How I decide

Votes tell me what people want most, but they are not the only thing I weigh. I also look at whether the app can be patched at all, whether I can install and test it myself, and how much work the patch would take. A popular idea can still wait, and a small idea with few votes can still ship.

When I start work on an idea, I turn it into an issue and link it here. The issue then tracks the work through testing and release.

## What the labels mean

| Label | Meaning |
|-------|---------|
| `planned` | I plan to work on it. |
| `in development` | I am working on it, and the linked issue tracks it. |
| `released` | It is in a release. |
| `duplicate` | Someone posted it first. Vote on the original instead. |
| `not patchable` | The app blocks patched copies, for example with Play Integrity or App Check. |
| `out of scope` | It is outside what the project does. See the next section. |

## Out of scope

- **Paywalls and premium features.** I do not take requests to bypass a paywall or unlock premium features. In almost every app, the server decides what you have paid for, so a patch on the phone cannot change it. A few apps make that decision on the phone itself. For those, I found and tested the patch myself and ship it off by default, and [What the patches do](https://github.com/semicoloncolonel/tv-stream-patches/blob/main/docs/patches.md) lists them.
- **Accepting terms for you.** A patch can decline tracking and consent prompts, but it will not accept a terms of service or license agreement on your behalf.
- **Phone apps.** These go to the phone patch source.
- **Bug reports.** A problem with a patch that already exists goes in an [issue](https://github.com/semicoloncolonel/tv-stream-patches/issues/new/choose).
