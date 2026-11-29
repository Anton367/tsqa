# «ФінКит» — автоматизоване тестування, спринт 4

**Команда:** Finkitiky  
**Продукт:** «ФінКит» (бізнес-логіка v1) та демонстраційний вебзастосунок ParaBank  
**Репозиторій:** `Anton367/tsqa`  
**Технології:** Java 17, Maven, JUnit 5, Selenium WebDriver 4, Selenium IDE, GitHub Issues.

## 1. Мета спринту

Створити відтворюваний набір JUnit 5 для правил `BL-10`–`BL-80` зі специфікації SRS 1.1 і автоматизувати шість UI-сценаріїв зі спринту 3. Зафіксувати відхилення реалізації модуля **v1** через GitHub Issues, зберегти результати Surefire та підготувати набір для регресійної перевірки у спринті 5.

> **Важливо:** тести виконуються на **вихідному коді модуля v1**, у якому є закладені дефекти. Не замінюйте його виправленою реалізацією v2 і не «підганяйте» очікувані результати під фактичну поведінку. Номер версії у `pom.xml` сам по собі не доводить, яку реалізацію підключено; перевіряйте файли `src/main/java`.

## 2. Команда та внесок

| Учасник | Роль | Основні артефакти |
|---|---|---|
| Ліза | КТ — керівник тестування | `LoanCalculatorTest`, `SecurityUiTest`, підтвердження дефектів, README, досьє й демо |
| Антон | ТА — тест-аналітик | Тести `TransferValidator`, `ForgotInfoTest`, `NavigationTest`, матриця BL та UI-сценарії |
| Маша | СМ — скрам-майстер | Тести `TransferValidator`, рецензування, організація роботи й ретроспектива |
| Даша | ІТ — інженер тестування | `AccountLedgerTest`, `LoginTest`, `AccountsTest`, `OpenAccountFormTest`, Selenium IDE та протокол Surefire |

У спільному `TransferValidatorTest.java` збережено методи Антона й Маші; авторство позначено в коді. Внесок кожного учасника має підтверджуватися історією комітів.

## 3. Нормативи та результат

| Показник | Вимога для 4 учасників | Факт за підсумковими матеріалами |
|---|---:|---:|
| JUnit 5 **тестові методи** | ≥16 | **20** (по 5 на учасника) |
| Внесок кожного | ≥3 JUnit-методи | **5 методів** за розподілом авторства; коміти — окремий доказ |
| WebDriver UI-сценарії | ≥6 | **6**, усі PASSED |
| Дефекти модуля з тестом і GitHub Issue | ≥4 | **6 оформлених Issues** для BL-10/30/40/50/60/70; для BL-40 збережено застереження щодо уточнення SRS |
| Selenium IDE | 1–2 сценарії | 1 записаний сценарій і Java-експорт за матеріалами команди |

**Різниця між методами та виконаннями:** параметризований JUnit-метод зараховується до нормативу як **один метод**, але Surefire запускає його окремо для кожного набору вхідних даних. Тому у фінальному прогоні — **20 JUnit-методів, 38 їхніх виконань і 6 UI-виконань**, усього 44.

## 4. Вимоги до середовища

- Eclipse Temurin **JDK 17** або сумісний OpenJDK 17;
- Apache Maven (3.8/3.9 або сумісна версія);
- Google Chrome для Selenium WebDriver;
- доступ до Інтернету для ParaBank і завантаження залежностей Maven;
- Selenium IDE для відтворення записаного сценарію.

Перевірка:

```bash
java -version
mvn -version
```

У виводі Maven має використовуватися **Java 17**.

## 5. Отримання й підготовка проєкту

```bash
git clone https://github.com/Anton367/tsqa.git
cd tsqa/qa-finkit
```

Команди Maven потрібно виконувати саме у **`qa-finkit/`**, де міститься `pom.xml`.

У `src/main/java/ua/kpi/tzyapz/finkit/` перевірте наявність `LoanCalculator.java`, `TransferValidator.java`, `AccountLedger.java`, `TransferError.java` та `LedgerEntry.java`. Це має бути версія **v1** для спринту 4. У `src/test/java/ua/kpi/tzyapz/finkit/` розміщено JUnit-тести, а в дочірній папці `ui/` — Selenium WebDriver-тести.

## 6. Структура артефактів

```text
tsqa/
└── qa-finkit/
    ├── pom.xml
    ├── README.md
    ├── docs/
    │   └── sprint4/
    │       ├── README.md                 # досьє «Автоматизація»
    │       ├── coverage-matrix.md        # BL-вимога → правило → тести
    │       ├── ui-scenarios.md           # 6 сценаріїв WebDriver
    │       ├── surefire-summary.md       # зведення запуску
    │       ├── task-board.xlsx
    │       ├── retro-sprint4.md
    │       └── evidence/                 # XML/TXT-докази Surefire
    ├── selenium-ide/                     # файл .side і Java-експорт
    └── src/
        ├── main/java/ua/kpi/tzyapz/finkit/
        └── test/java/ua/kpi/tzyapz/finkit/
            ├── LoanCalculatorTest.java
            ├── TransferValidatorTest.java
            ├── AccountLedgerTest.java
            └── ui/
                ├── AccountsTest.java
                ├── ForgotInfoTest.java
                ├── LoginTest.java
                ├── NavigationTest.java
                ├── OpenAccountFormTest.java
                └── SecurityUiTest.java
```

Демонстраційний `ExampleTest` і дубль `OpenNewAccountTest` вилучені з останнього набору. Java-експорт Selenium IDE зберігається **поза** основними тестами Maven.

## 7. Покриття вимог і UI-сценаріїв

### Бізнес-логіка JUnit 5

| Клас | Вимоги | Методи |
|---|---|---:|
| `LoanCalculatorTest` | BL-10, BL-20, BL-30 | 5 |
| `TransferValidatorTest` | BL-40, BL-50, BL-60 | 10 (Антон + Маша) |
| `AccountLedgerTest` | BL-70, BL-80 | 5 |
| **Усього** | BL-10–BL-80 | **20** |

Повна простежуваність наведена у файлі `docs/sprint4/coverage-matrix.md`. Вимога **BL-80** перевіряється тестом `balanceUnchangedAfterRejectedOperation` (і додатково `withdrawAboveBalanceThrowsIllegalState`); видаленого `historyPreservesExecutionOrderAndBalances` у фінальному наборі немає.

### Інтерфейс Selenium WebDriver

| TC-ID зі спринту 3 | Клас UI-тесту | Сценарій |
|---|---|---|
| TC-SRS-001 | `LoginTest` | Успішний вхід і вихід |
| TC-SRS-002 | `AccountsTest` | Перелік рахунків і звірка балансу |
| TC-SRS-003 | `ForgotInfoTest` | Поля форми відновлення даних |
| TC-SRS-017 | `NavigationTest` | Навігація основними розділами |
| TC-SRS-018 | `OpenAccountFormTest` | Форма відкриття рахунку |
| TC-SRS-028 | `SecurityUiTest` | HTTPS і маскування пароля |

Усі шість UI-тестів пройшли. Кроки, локатори, очікування та рецензування наведені у файлі `docs/sprint4/ui-scenarios.md`.

## 8. Запуск тестів

```bash
# 1. Перевірити середовище
java -version
mvn -version

# 2. Юніт-тести (UI-група виключена налаштуванням Surefire)
mvn clean test

# 3. Увесь набір: JUnit + Selenium WebDriver
mvn clean test -DexcludedGroups=none

# 4. Окремі модульні класи
mvn test -Dtest=LoanCalculatorTest
mvn test -Dtest=TransferValidatorTest
mvn test -Dtest=AccountLedgerTest

# 5. Один UI-клас
mvn test -Dtest=SecurityUiTest -DexcludedGroups=none
```

**Очікувано для v1:** Maven може завершити запуск із `BUILD FAILURE`, оскільки **коректні тести фіксують відомі дефекти модуля**. Це не помилка інструкції. Не виправляйте вихідний код v1 та не прибирайте червоні тести заради `BUILD SUCCESS`.

Після запуску Surefire створює `target/surefire-reports/`: `TEST-*.xml` і `*.txt`. Зафіксовані підсумкові докази зберігаються у папці `docs/sprint4/evidence/`.

## 9. Результат фінального Surefire

**Звітний запуск:** 29.11.2026, 21:14 (+02:00), Eclipse Temurin **17.0.21.1**, команда `mvn clean test -DexcludedGroups=none`.

| Показник | Значення |
|---|---:|
| Тестових класів | 9 (3 unit + 6 UI) |
| Усього виконань | **44** |
| PASSED | **37** |
| FAILURES | **6** |
| ERRORS | **1** |
| SKIPPED | **0** |
| UI-сценарії PASSED | **6/6** |

Деталі: файл `docs/sprint4/surefire-summary.md` та папка `docs/sprint4/evidence/`. Результати характеризують саме наданий прогін; їх відповідність остаточному коміту в `main` підтверджується окремою перевіркою репозиторію.

## 10. Дефекти й GitHub Issues

**Трекер дефектів:** `GitHub Issues` репозиторію `Anton367/tsqa`. За повідомленням команди, усі нижченаведені Issues створені, мають номери в тестах і коментарі рецензентів.

| Вимога | Issue | Тест, що фіксує проблему |
|---|---|---|
| BL-10 | `#10` | `monthlyPaymentUsesFullRatePrecision` |
| BL-30 | `#2` | `loanTermBoundariesAreAccepted` |
| BL-40 | `#7` | `dailyLimitIs100000PerSrs11` (2 набори даних) |
| BL-50 | `#3` | `validate_InvalidToIban_ReturnsInvalidToIban` |
| BL-60 | `#4` | `isValidIban_WrongMod97_ReturnsFalse` |
| BL-70 | `#5` | `withdrawFullBalanceLeavesZero` |

Для **BL-40** у SRS 1.1 ліміт 100 000 грн позначено `[ПІДТВ.]`: розбіжність із v1 зафіксована, але остаточне затвердження самого ліміту залишається питанням вимог. **BL-80** — `PASSED`, дефект зміни балансу після відхиленої операції не підтвердився; відповідний Issue закрито як непідтверджений за підсумковим протоколом.

## 11. Уточнення вимог

Робочий еталон — **SRS 1.1**, а не фактична поведінка v1. Для BL-40 зберігається позначка `[ПІДТВ.]` щодо денного ліміту 100 000 грн; для BL-70 у SRS також передбачено уточнення. Технічні відхилення й статус погодження описані у файлі `docs/sprint4/README.md`, розділ «Уточнення вимог бізнес-логіки».

## 12. Рецензування, внесок та підготовка до демо

Рецензування тестів підтверджується позначками в матриці або схваленнями Pull Request; перевірка баг-репортів — коментарями в GitHub Issues. Історія комітів має показувати щонайменше три власні JUnit-методи кожного учасника.

Під час демонстрації команда показує `mvn clean test` на v1, пояснює червоні тести та відповідні Issues, запускає один WebDriver-тест у видимому браузері, відтворює запис у Selenium IDE і показує матрицю та історію Git.

## 13. Матеріали до здачі

- `docs/sprint4/README.md` — шість складових розділу «Автоматизація» і висновок КТ.
- `docs/sprint4/coverage-matrix.md` — `BL-вимога → правило → тести`, рецензенти.
- `docs/sprint4/ui-scenarios.md` — шість тест-кейсів, кроки, локатори та очікування.
- `docs/sprint4/surefire-summary.md` — дані запуску та відхилення.
- `docs/sprint4/evidence/` — дев'ять XML і дев'ять TXT останнього запуску.
- `docs/sprint4/task-board.xlsx` та `docs/sprint4/retro-sprint4.md`.
- `selenium-ide/` — `.side` та Java-експорт.
- `GitHub Issues` репозиторію `Anton367/tsqa` — звіти про дефекти з міткою `module`.

**Висновок:** норматив за кількістю JUnit-методів, UI-сценаріїв і оформлених дефектів виконано за матеріалами команди. Модуль **v1 не є бездефектним**; червоні перевірки зберігаються для регресії на v2 у спринті 5.
