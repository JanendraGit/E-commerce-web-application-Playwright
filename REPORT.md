# Test Report — SauceDemo_site

Summary
-------

- **Total tests:** 25
- **Errors:** 4
- **Failures:** 0
- **Skipped:** 0
- **Total runtime:** 297.44s

Per-suite breakdown
-------------------

- `org.example.saucedemo_site.SauceDemoSiteApplicationTests` — tests: 1, errors: 0, time: 5.11s ([report](target/surefire-reports/TEST-org.example.saucedemo_site.SauceDemoSiteApplicationTests.xml))
- `org.example.saucedemo_site.tests.CartTest` — tests: 4, errors: 0, time: 43.10s ([report](target/surefire-reports/TEST-org.example.saucedemo_site.tests.CartTest.xml))
- `org.example.saucedemo_site.tests.EndToEndTest` — tests: 3, errors: 0, time: 36.23s ([report](target/surefire-reports/TEST-org.example.saucedemo_site.tests.EndToEndTest.xml))
- `org.example.saucedemo_site.tests.InfoTest` — tests: 2, errors: 0, time: 28.03s ([report](target/surefire-reports/TEST-org.example.saucedemo_site.tests.InfoTest.xml))
- `org.example.saucedemo_site.tests.InventoryTest` — tests: 4, errors: 1, time: 35.71s ([report](target/surefire-reports/TEST-org.example.saucedemo_site.tests.InventoryTest.xml))
- `org.example.saucedemo_site.tests.LoginTest` — tests: 3, errors: 1, time: 17.12s ([report](target/surefire-reports/TEST-org.example.saucedemo_site.tests.LoginTest.xml))
- `org.example.saucedemo_site.tests.NegativeLoginTest` — tests: 4, errors: 0, time: 37.98s ([report](target/surefire-reports/TEST-org.example.saucedemo_site.tests.NegativeLoginTest.xml))
- `org.example.saucedemo_site.tests.SortingAndFilteringTest` — tests: 4, errors: 2, time: 94.15s ([report](target/surefire-reports/TEST-org.example.saucedemo_site.tests.SortingAndFilteringTest.xml))

Details & next steps
--------------------

- The detailed TestNG/Surefire XML reports and console logs are in `target/surefire-reports`.
- Errors (4) are from Playwright strict-mode / timeout exceptions — inspect the linked XMLs for stack traces and console output.
- Suggested next steps: capture screenshots on failure, increase Playwright timeouts, or re-run failing suites locally.

Generated on: 2026-05-19
