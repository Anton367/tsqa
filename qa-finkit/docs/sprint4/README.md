# «ФінКит» — досьє якості, спринт 4

**Команда:** Finkitiky  
**Продукт:** «ФінКит» (модуль бізнес-логіки v1) / демонстраційний інтерфейс ParaBank  
**Тема:** Автоматизація — JUnit 5, Selenium WebDriver, Selenium IDE  
**Відповідальна за досьє:** Ліза, КТ  
**Рецензент:** Антон, ТА  
**Репозиторій:** Anton367/tsqa · **GitHub Issues**  
**Підстава для результатів:** Maven Surefire, 29.11.2026, 21:14 (+02:00), JDK 17.0.21.1.

> У цьому документі наведені результати **конкретного перевіреного прогону v1**. Дані щодо створення Issues, рецензування та розміщення актуальних доказів у GitHub надані командою.

## Уточнення вимог бізнес-логіки

### BL-40 — денний ліміт переказів

У **SRS 1.1** (BL-40 / F-70) зазначено денний ліміт **100 000,00 грн включно**, але вимога має позначку **`[ПІДТВ.]`**. У модулі v1 реалізовано ліміт **50 000 грн**. Тести `dailyLimitIs100000PerSrs11` на значеннях `todaySpent=50000.00, amount=0.01` і `todaySpent=99999.99, amount=0.01` повернули `DAILY_LIMIT_EXCEEDED` всупереч очікуванню за поточним текстом SRS.

**Рішення команди для тестування:** використовувати значення 100 000 грн із SRS 1.1, зафіксувати технічну розбіжність у Issue #7. **Статус вимоги:** остаточне зовнішнє підтвердження позначки `[ПІДТВ.]` не наведено; пріоритет дефекту залежить від погодження бізнес-правила.

### BL-50 і BL-60 — перевірка IBAN

**BL-50** описує формат `UA` + 27 цифр (довжина 29 символів). **BL-60** вимагає перевіряти контрольні цифри за **MOD-97** без мережевих викликів. У наданій реалізації v1 тест з некоректним MOD-97 не пройшов: `isValidIban_WrongMod97_ReturnsFalse` очікував `false`, отримав `true` — Issue #4. Окремо зафіксовано неправильний результат `validate()` для некоректного IBAN одержувача — Issue #3.

### BL-70 і BL-80 — залишок рахунку

За **BL-70** зняття суми, що дорівнює залишку, повинно бути допустимим (без овердрафту); реалізація v1 натомість кидає `IllegalStateException` — Issue #5. Вимога BL-70 у SRS 1.1 також містить позначку `[ПІДТВ.]`.

**BL-80** стосується **незмінності балансу після відхиленої операції**, а не порядку записів історії. Останній тест `balanceUnchangedAfterRejectedOperation` — **PASSED**: баланс `250.00` не змінився після відхилення зняття `250.01`. Повідомлений раніше дефект BL-80 закрито як непідтверджений; `historyPreservesExecutionOrderAndBalances` вилучено з остаточного тестового набору.

## Автоматизація

**Мета:** відтворювано перевірити вимоги `BL-10`–`BL-80` на v1, забезпечити простежуваність тестів до SRS і UI-кейсів спринту 3, задокументувати відхилення та зберегти регресійні тести для v2.

### 1. Нормативи — план / факт

| Показник | Норматив для 4 осіб | План | Факт |
|---|---:|---:|---|
| JUnit 5 тестові **методи** | ≥16 | 20 | **20**: 5 Ліза + 5 Антон + 5 Маша + 5 Даша |
| JUnit 5 на кожного учасника | ≥3 | 5 | **5 методів за розподілом авторства**; підтвердження особистих комітів перевіряється в Git |
| WebDriver UI-сценарії | ≥6 | 6 | **6/6 PASSED** |
| Дефекти з тестом і GitHub Issue | ≥4 | ≥4 | **6 Issues** для BL-10/30/40/50/60/70 (BL-40 — за поточною SRS 1.1 із позначкою `[ПІДТВ.]`) |
| Selenium IDE | 1–2 | 1–2 | **1 сценарій** та Java-експорт за матеріалами команди |

Усього **20 JUnit-методів**, але **38 виконань unit-тестів** у Surefire через параметризацію. Додатково виконано 6 WebDriver-тестів. Разом — **44 виконання**. Стартовий `ExampleTest` і дубль `OpenNewAccountTest` не включені до останнього прогону.

### 2. Матриця покриття BL

Детальний обов'язковий артефакт: **`coverage-matrix.md`** — матриця формату `BL-вимога → правило → тести` з позначками рецензентів. Номери GitHub Issues та результати Surefire **не є обов'язковими стовпцями матриці**: їх наведено нижче в досьє і протоколі.

| Вимога | Суть перевірки | JUnit-метод(и), які представляють покриття |
|---|---|---|
| BL-10 | Ануїтетний платіж без передчасного округлення ставки | `LoanCalculatorTest.monthlyPaymentUsesFullRatePrecision` |
| BL-20 | Переплата за кредитом | `LoanCalculatorTest.totalInterestMatchesPaymentSchedule` |
| BL-30 | Межі суми, ставки та строку кредиту | `principalBoundariesAreAccepted`, `invalidLoanParametersAreRejected`, `loanTermBoundariesAreAccepted` |
| BL-40 | Додатна сума, баланс, добовий ліміт, переказ на власний рахунок | `validTransferReturnsNoErrors`, `nonPositiveAmountBoundary`, `balanceBoundaryValidation`, `dailyLimitIs100000PerSrs11`, `sameFromAndToIbanReturnsSameAccountError` |
| BL-50 | Формат IBAN і помилки відправника/одержувача | `validate_InvalidFromIban_ReturnsInvalidFromIban`, `validate_InvalidToIban_ReturnsInvalidToIban`, `isValidIban_GibberishIban_ReturnsFalse` |
| BL-60 | Контрольні цифри IBAN за MOD-97 | `isValidIban_ValidIban_ReturnsTrue`, `isValidIban_WrongMod97_ReturnsFalse` |
| BL-70 | Поповнення, зняття, заборона овердрафту | `depositIncreasesBalanceWithTwoDecimals`, `nonPositiveAmountThrowsIllegalArgument`, `withdrawFullBalanceLeavesZero`, `withdrawAboveBalanceThrowsIllegalState` |
| BL-80 | Збереження балансу після відхиленої операції | `balanceUnchangedAfterRejectedOperation`, `withdrawAboveBalanceThrowsIllegalState` |


### 3. UI-сценарії WebDriver та Selenium IDE

Повний опис локаторів, кроків, очікувань і перевірок: **`ui-scenarios.md`**.

| TC-ID | Сценарій | Java-тест | Підсумок |
|---|---|---|---|
| TC-SRS-001 | Успішний вхід і вихід | `LoginTest` | PASSED |
| TC-SRS-002 | Перелік рахунків і звірка балансу | `AccountsTest` | PASSED |
| TC-SRS-003 | Форма відновлення облікових даних | `ForgotInfoTest` | PASSED |
| TC-SRS-017 | Навігація до основних розділів | `NavigationTest` | PASSED |
| TC-SRS-018 | Форма Open New Account | `OpenAccountFormTest` | PASSED |
| TC-SRS-028 | HTTPS і маскування поля пароля | `SecurityUiTest` | PASSED |

**Разом: 6/6 PASSED.** Усі шість класів мають окремі XML/TXT звіти. За матеріалами ретроспективи, сценарій Selenium IDE збережено у `selenium-ide/` як `.side` і Java-експорт; сам експорт не повинен збиратися як незалежний Maven UI-тест.

### 4. Протокол Maven / Surefire

**Основне джерело:** `surefire-summary.md`. **Докази:** `evidence/` (останній комплект із 9 XML та 9 TXT). Вказаний нижче прогін — 29.11.2026, **21:14 (+02:00)**, Eclipse Temurin **JDK 17.0.21.1**, `ua.kpi.tzyapz:finkit-module` (протестований код **v1**).

```bash
cd tsqa/qa-finkit
mvn clean test -DexcludedGroups=none
```

| Клас / група | Виконано | PASSED | FAILURES | ERRORS |
|---|---:|---:|---:|---:|
| `AccountLedgerTest` | 7 | 6 | 0 | 1 |
| `LoanCalculatorTest` | 13 | 11 | 2 | 0 |
| `TransferValidatorTest` (Антон + Маша) | 18 | 14 | 4 | 0 |
| 6 UI-класів Selenium WebDriver | 6 | 6 | 0 | 0 |
| **Усього** | **44** | **37** | **6** | **1** |

**Skipped:** 0. **Тестових класів:** 9 (3 модульні та 6 UI). `BUILD FAILURE` на v1 очікуваний через зафіксовані дефекти, тому виправляти очікувані значення або вимикати тести заради зеленого запуску заборонено.

**Невдалі перевірки:**

- **BL-10:** `monthlyPaymentUsesFullRatePrecision` — 11,99 %; очікувано `8884.41`, фактично `8884.88` (1 Failure).
- **BL-30:** `loanTermBoundariesAreAccepted` — допустимі 3 міс. відхилені `IllegalArgumentException` (1 Failure).
- **BL-40:** `dailyLimitIs100000PerSrs11` — 2 параметризовані випадки, для яких повернуто `DAILY_LIMIT_EXCEEDED` (2 Failures; вимога `[ПІДТВ.]`).
- **BL-50:** `validate_InvalidToIban_ReturnsInvalidToIban` — очікувано `[INVALID_TO_IBAN]`, отримано `[]` (1 Failure).
- **BL-60:** `isValidIban_WrongMod97_ReturnsFalse` — очікувано `false`, фактично `true` (1 Failure).
- **BL-70:** `withdrawFullBalanceLeavesZero` — `IllegalStateException` при знятті повного балансу (1 Error).

**BL-80 PASSED:** баланс після відхиленої операції не змінився. Падіння історії операцій з минулих прогонів **не входить** до остаточного набору.

### 5. Дефекти модуля v1 — GitHub Issues

Звіти оформлено у трекері з міткою `module`, описом вимоги, очікуваного й фактичного результатів, доказом Surefire та коментарями рецензентів (за повідомленням команди).

| BL-ID | GitHub Issue | Тест, що відтворює відхилення | Severity |
|---|---|---|---|
| **BL-10** | #10 | `LoanCalculatorTest.monthlyPaymentUsesFullRatePrecision` | Major |
| **BL-30** | #2 | `LoanCalculatorTest.loanTermBoundariesAreAccepted` | Major |
| **BL-40** | #7 | `TransferValidatorTest.dailyLimitIs100000PerSrs11` | Major; ліміт у SRS має `[ПІДТВ.]` |
| **BL-50** | #3 | `TransferValidatorTest.validate_InvalidToIban_ReturnsInvalidToIban` | Major |
| **BL-60** | #4 | `TransferValidatorTest.isValidIban_WrongMod97_ReturnsFalse` | Major |
| **BL-70** | #5 | `AccountLedgerTest.withdrawFullBalanceLeavesZero` | Major |

Ці шість вимог охоплено **шістьма оформленими Issues**; умова DoD — щонайменше **чотири дефекти** для команди з чотирьох осіб. Для BL-40 не слід видавати неузгоджене значення ліміту за остаточно схвалену бізнес-вимогу. **BL-80** до підтверджених дефектів **не входить**: тест пройшов, відповідний Issue закритий як непідтверджений.

### 6. Висновок щодо якості модуля v1

**Висновок КТ:** модуль **«ФінКит» v1 не готовий до випуску без виправлень**. Тести виявили відтворювані відхилення у формулах кредитування (BL-10, BL-30), валідації переказів та IBAN (BL-40, BL-50, BL-60) і логіці зняття коштів (BL-70). Для BL-40 остаточне затвердження денного ліміту ще необхідно відокремлювати від технічно підтвердженого падіння.

Водночас команда виконала норматив за кількістю тестових методів і UI-сценаріїв: **20 JUnit-методів, 6 UI-сценаріїв**, 44 виконання Surefire. Шість UI-сценаріїв — успішні. Правильні «червоні» тести залишаються в наборі для повторного запуску на виправленому модулі v2 під час спринту 5. BL-80 відповідає SRS у перевіреному сценарії.

## Рецензування, артефакти та демонстрація

- **Code review:** проведено за повідомленням команди; позначки рецензентів є в `coverage-matrix.md`, а коментарі щодо дефектів — у GitHub Issues. Персональний внесок кожного учасника додатково перевіряється історією Git.
- **Task Board:** `task-board.xlsx` — задачі, виконавці та статуси.
- **Ретроспектива:** `retro-sprint4.md` — протокол Start / Stop / Continue.
- **Докази:** `evidence/` — XML/TXT із того самого звітного прогону.

**Під час демо:** показати чисту копію `qa-finkit/`, запуск Maven із відомими червоними тестами, відкриті Issues та відповідні XML, один WebDriver-тест у видимому Chrome, сценарій Selenium IDE, матрицю і коміти учасників.
