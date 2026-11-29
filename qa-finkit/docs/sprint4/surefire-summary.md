# Surefire Test Summary — `finkit` (`v1`)

* **Дата та час запуску:** 29 листопада 2026, 21:14 (`+02:00`)

* **Модуль:** `ua.kpi.tzyapz:finkit-module` (`v1`)

* **Команда запуску:** `mvn clean test -DexcludedGroups=none`

* **Середовище виконання:** Eclipse Temurin JDK `17.0.21.1` (`JAVA_HOME` налаштовано на JDK 17; у всіх XML-звітах Surefire зафіксовано `java.version="17.0.21.1"`)

* **Архів зі звітами:** `surefire-reports-final-jdk17.zip`

* **Всього виконано:** 44 тести у 9 тестових класах (37 пройдено, 6 failures, 1 error, 0 skipped)

## Загальна таблиця результатів

| Клас тесту | Тип | Тестів | Failures | Errors | Skipped | Статус | 
| ----- | ----- | ----- | ----- | ----- | ----- | ----- | 
| `ua.kpi.tzyapz.finkit.AccountLedgerTest` | Unit | 7 | 0 | 1 | 0 | FAILURE | 
| `ua.kpi.tzyapz.finkit.LoanCalculatorTest` | Unit | 13 | 2 | 0 | 0 | FAILURE | 
| `ua.kpi.tzyapz.finkit.TransferValidatorTest` | Unit | 18 | 4 | 0 | 0 | FAILURE | 
| `ua.kpi.tzyapz.finkit.ui.AccountsTest` | UI (Selenium) | 1 | 0 | 0 | 0 | PASSED | 
| `ua.kpi.tzyapz.finkit.ui.ForgotInfoTest` | UI (Selenium) | 1 | 0 | 0 | 0 | PASSED | 
| `ua.kpi.tzyapz.finkit.ui.LoginTest` | UI (Selenium) | 1 | 0 | 0 | 0 | PASSED | 
| `ua.kpi.tzyapz.finkit.ui.NavigationTest` | UI (Selenium) | 1 | 0 | 0 | 0 | PASSED | 
| `ua.kpi.tzyapz.finkit.ui.OpenAccountFormTest` | UI (Selenium) | 1 | 0 | 0 | 0 | PASSED | 
| `ua.kpi.tzyapz.finkit.ui.SecurityUiTest` | UI (Selenium) | 1 | 0 | 0 | 0 | PASSED | 

## Статус вимог модульної перевірки (`AccountLedger`)

* **BL-70 (`AccountLedgerTest.withdrawFullBalanceLeavesZero`, рядок 49) — Підтверджено (Error):** `java.lang.IllegalStateException: Овердрафт заборонено: недостатньо коштів` у `AccountLedger.withdraw` (`AccountLedger.java:40`) під час зняття повного балансу (`300.00`).

* **BL-80 (`AccountLedgerTest.balanceUnchangedAfterRejectedOperation`, `withdrawAboveBalanceThrowsIllegalState`) — Не підтверджено (PASSED):** перевірка стану `AccountLedger.balance()` до та після відхиленої операції (`250.00` до та після спроби списати `250.01`) підтвердила, що баланс залишається незмінним. Issue `BL-80` закрито як непідтверджений.

## Інші зафіксовані відхилення у прогоні

* **LoanCalculatorTest:**

  * `loanTermBoundariesAreAccepted` (рядок 69) — Failure: `IllegalArgumentException: Строк має бути в межах 3..60 місяців`.

  * `monthlyPaymentUsesFullRatePrecision` (рядок 31) — Failure: очікувалось `8884.41`, отримано `8884.88`.

* **TransferValidatorTest:**

  * `dailyLimitIs100000PerSrs11[1]` (рядок 156) — Failure: очікуваний добовий ліміт за SRS 1.1 — `100 000.00` грн (`spent=50000.00, amount=0.01`), очікувалось `false`, отримано `true`.

  * `dailyLimitIs100000PerSrs11[2]` (рядок 156) — Failure: очікуваний добовий ліміт за SRS 1.1 — `100 000.00` грн (`spent=99999.99, amount=0.01`), очікувалось `false`, отримано `true`.

  * `isValidIban_WrongMod97_ReturnsFalse` (рядок 86) — Failure: очікувалось `false`, отримано `true` (`BL-60`).

  * `validate_InvalidToIban_ReturnsInvalidToIban` (рядок 62) — Failure: очікувалось `[INVALID_TO_IBAN]`, отримано `[]` (`BL-50`).

## Примітки

* Зайвий `ExampleTest` та дубль UI-тесту `OpenNewAccountTest` видалено; тести Маші й Антона об'єднано в єдиному класі `TransferValidatorTest` (18 тестів) зі збереженням усіх оригінальних тест-кейсів та вхідних даних.

* Усі 6 Selenium UI-тестів (`AccountsTest`, `ForgotInfoTest`, `LoginTest`, `NavigationTest`, `OpenAccountFormTest`, `SecurityUiTest`) мають XML- та TXT-звіти у складі `surefire-reports-final-jdk17.zip` і виконані без помилок.