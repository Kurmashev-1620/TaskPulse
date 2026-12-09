# TaskPulse
Android task manager. 0.2.1 security review candidate. No automatic publication while Play Protect warning is unresolved.

## Security review
- APK updates require HTTPS, matching package, increasing version, SHA-256 and matching installed signing certificate.
- CI verifies APK signature with apksigner and produces a checksum for the review candidate.
- Previous signing key was shared outside the secret store; do not use it for new releases.
- Generate a new PKCS12 locally with alias taskpulse and a strong unique password. Keep a private backup. Add TASKPULSE_NEW_KEYSTORE_B64 and TASKPULSE_SIGNING_PASSWORD as Actions secrets. Never upload private keys to the repository or chat.
- Review candidate is not a public release. Obtain independent APK review and submit the Play Protect appeal if appropriate before distribution. Do not disable Play Protect.
- Future releases must publish both TaskPulse.apk and TaskPulse.apk.sha256 under the numeric version tag after review.

## 0.3.0
Calendar day filter; daily, weekly and monthly task recurrence. Completion advances a recurring task to its next future scheduled occurrence (missed occurrences are skipped); no separate history of occurrences yet. Ordinary notification channel only. Security-review publishing restrictions remain in force.
