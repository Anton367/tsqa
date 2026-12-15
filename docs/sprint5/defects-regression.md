# Регресійні та нові дефекти — Спринт 5 (ФінКит v2.0.0)

Статус: **на рецензії (оновлено 15.12.2026).** Джерела: `docs/sprint5/regression-log.xlsx`, описи ручних кейсів TC-SRS-023…044 від Даші (2026-12-09), повторна перевірка дефектів демо-застосунку на v2 (2026-12-14), звіти Surefire v1/v2, SRS 1.1. Формат карток — як у `docs/sprint3/bug-reports.docx`. Номери GitHub Issues: BUG-010…018 — #11…#19 (створив Антон). Скриншоти підготовлено Дашею, залито в `docs/sprint5/evidence/` (файли `BUG-014-1/2`, `BUG-015-1`, `BUG-016-1`, `BUG-017-1/2`, `BUG-018-1`). Остаточні Severity / Priority затверджує КТ.

## Підсумок

| ID | Назва | Тип | Вимога | Severity / Priority | Статус |
|---|---|---|---|---|---|
| Issue #10 | [регресія v2] Переказ суми, що дорівнює балансу, відхиляється з INSUFFICIENT_FUNDS (`balanceBoundaryValidation[2]`) | Регресійний | F-80 | Major / P2 | Open |
| BUG-010 | Transfer Funds не має поля для вводу IBAN (TC-SRS-004) | Новий | F-40 | Major / P2 | New; Issue #11 |
| BUG-011 | Open New Account відкриває рахунок попри нестачу коштів на внесок (TC-SRS-006) | Новий | F-60 | Major / P2 | New; Issue #12 |
| BUG-012 | Денний ліміт переказів ігнорується (TC-SRS-007, TC-SRS-036) | Новий | F-70 | Major / P2 | New; Issue #13 |
| BUG-013 | Account Info не має сортування (TC-SRS-022) | Новий | GUI-60 | Minor / P3 | New; Issue #14 |
| BUG-014 | Час відкриття Accounts Overview перевищує пороги P-10 у профілях Fast 4G і 3G (TC-SRS-026) | Новий | P-10 | Minor / P3 | New (підтверджено); Issue #15 |
| BUG-015 | Розмір шрифту полів входу менший за 14 px (TC-SRS-029) | Не виправлено з v1 | U-10 | Minor / P3 | Open; Issue #16 |
| BUG-016 | Форма Register містить 11 полів замість 7 (TC-SRS-033) | Новий | GUI-20 | Minor / P3 | New; Issue #17 |
| BUG-017 | Request Loan не перевіряє діапазон суми (TC-SRS-037, TC-SRS-040) | Новий | F-110 | Major / P2 | New; Issue #18 |
| BUG-018 | Відновлення логіна розкриває пароль і виконує вхід (TC-SRS-032) | Новий | F-30 | Critical / P1 | New; Issue #19 |

Регресією вважається лише перехід Passed → Failed: у Спринті 5 це один дефект (Issue #10). Решта нових дефектів — кейси, які вперше виконано (Not Run → Failed). BUG-010…013 детально описано у `docs/sprint5/bug-reports.docx`.

## 1. Регресійний дефект v2: переказ суми, що дорівнює балансу, відхиляється

| Поле | Значення |
|---|---|
| Заголовок Issue | `[регресія v2] Переказ суми, що дорівнює балансу, відхиляється з INSUFFICIENT_FUNDS` |
| Вимога | F-80 (SRS 1.1): перед переказом перевіряється достатність коштів на рахунку списання. Сума, що дорівнює балансу, не перевищує його і має бути дозволена. Примітка: у назві тесту вимогу позначено BL-40, але в SRS 1.1 BL-40 — це денний ліміт 100 000 грн, тому прив'язку тесту варто уточнити |
| Тест | `TransferValidatorTest.balanceBoundaryValidation(String, boolean)[2]` (`amount=5000.00`, `balance=5000.00`, очікується `INSUFFICIENT_FUNDS=false`) |
| Результат v1 | **Passed** (звіт Спринту 4, 2026-11-29) |
| Результат v2 | **Failed** (`expected: <false> but was: <true>`); JDK 27 — 2026-12-07, повторно JDK 17.0.21.1 — 2026-12-09 |
| Тип | Регресія: Passed → Failed |
| Версія | v2.0.0, `v2` |
| Виявив | Антон М'якенький (прогін автонабору) |
| Severity / Priority | Major / P2 |

**Кроки:** (1) відкрити `v2`; (2) виконати `mvn -q -B test -Dtest=TransferValidatorTest` на JDK 17; (3) переглянути результат `balanceBoundaryValidation[2]`; (4) або викликати `validator.validate(fromIban, toIban, new BigDecimal("5000.00"), new BigDecimal("5000.00"), BigDecimal.ZERO)`.

**Очікуваний результат:** список помилок не містить `INSUFFICIENT_FUNDS`. **Фактичний:** містить.

**Гіпотеза причини (перевіряє розробник):** у `TransferValidator.java` (v2, рядок 45) умова `amount.compareTo(balance) >= 0`; для відхилення «понад баланс» потрібне строге `> 0`.

**Докази:** `docs/sprint5/surefire-v2/TEST-ua.kpi.tzyapz.finkit.TransferValidatorTest.xml` і `ua.kpi.tzyapz.finkit.TransferValidatorTest.txt`.

**Оцінка.** Дефект регресійний, тому за критерієм К4 відкритий регресійний дефект порушує поріг (К4 = 0). Severity і Priority визначено за наслідком для користувача (відхилення коректного переказу всієї суми), а не за впливом на метрику К3.

## 2. Нові дефекти за ручними кейсами TC-SRS-023…044

Виконавець: Даша, стенд ParaBank Demo; дата прогону за виконавцем 07.12.2026 (повторні заміри BUG-014 і прогін BUG-018 — 13.12.2026); описи кейсів — 2026-12-09. Кейси, що вперше виконано й упали, регресією не є.

### BUG-014. Час відкриття Accounts Overview перевищує пороги P-10 у профілях Fast 4G і 3G

| Поле | Значення |
|---|---|
| Тест / вимога | TC-SRS-026 / P-10: повне відображення сторінки кабінету ≤ 1,0 с (Wi-Fi/4G), ≤ 3,0 с (2G/3G) |
| Результат v1 → v2 | Not Run → Failed |
| Кроки | DevTools → Network, Disable cache, профіль Fast 4G; 6 разів поспіль оновити Accounts Overview, записати Finish, DOMContentLoaded і Load; окремо те саме для 3G |
| Очікуваний результат | У межах порогів P-10 |
| Фактичний результат | Fast 4G (Accounts Overview, Disable cache, 13.12.2026): Finish 1,19 с, 2,07 с, 2,07 с, 6,11 с, 1,31 с, 1,38 с — усі шість вище порога 1,0 с (DOMContentLoaded 581–615 мс, Load 848–892 мс). 3G (чистий замір без перерваних запитів): Finish 9,22 с, DOMContentLoaded 4,76 с, Load 9,22 с — вище порога 3,0 с за будь-якою метрикою. Раніше (07.12.2026): Fast 4G Finish 1,21 с, 3G Finish 2,15 с. |
| Обмеження | Емуляція DevTools, а не реальна мережа. Для 3G надано один чистий вимір (кейс вимагає шість); кадр з перерваними запитами (Finish 6,56 с) не враховується; попередній замір 3G (2,15 с) сильно відрізняється, тож потрібна серія. Виконавець фіксувала Finish; кейс не визначає, чи «повний час відображення» це Finish чи Load: за Load поріг Fast 4G не перевищено, а поріг 3G перевищено за будь-якої метрики. Шість вимірів — діагностична вибірка, остаточний висновок за затвердженим протоколом. |
| Severity / Priority | Minor / P3 |
| Докази | `docs/sprint5/evidence/BUG-014-1.png`, `BUG-014-2.png`. Скриншоти Network (Disable cache, Accounts Overview): Fast 4G — Finish 6,11 с (Load 855 мс), Finish 1,31 с (Load 892 мс), Finish 1,38 с (DOMContentLoaded 611 мс, Load 848 мс); 3G — Finish 9,22 с, DOMContentLoaded 4,76 с, Load 9,22 с. Кадр 3G з Finish 6,56 с містить запити canceled і не враховується. Скриншот Finish 952 мс зроблено на сторінці lookup.htm, до доказів не належить. |

### BUG-015. Розмір шрифту менший за 14 px

| Поле | Значення |
|---|---|
| Тест / вимога | TC-SRS-029 / U-10: розмір основного тексту ≥ 14 px |
| Результат v1 → v2 | Failed → Failed (не виправлено) |
| Кроки | Сторінка входу ParaBank; DevTools → Elements → Computed; виміряти font-size полів Username, Password і тексту |
| Фактичний результат | Поля вводу ≈ 12 px, текст ≈ 13 px |
| Примітка | Контрастність (WCAG AA) не вимірювалась — окрема перевірка |
| Severity / Priority | Minor / P3 |
| Докази | `docs/sprint5/evidence/BUG-015-1.png` (Computed) |

### BUG-016. Форма Register містить 11 полів замість 7

| Поле | Значення |
|---|---|
| Тест / вимога | TC-SRS-033 / GUI-20: форма реєстрації та відновлення доступу містить 7 полів (ідентично F-30) |
| Результат v1 → v2 | Not Run → Failed |
| Кроки | Відкрити головну сторінку ParaBank → Register; порахувати поля |
| Фактичний результат | 11 полів: First Name, Last Name, Address, City, State, Zip Code, Phone #, SSN, Username, Password, Confirm. Під час реєстрації також виникає помилка «An internal error has occurred and has been logged» |
| Примітка | Кейс застерігає: якщо SRS вимагає «рівно 7 полів» для всієї реєстрації, не позначати Passed до рішення Антона. Внутрішню помилку реєстрації за потреби оформити окремим дефектом |
| Severity / Priority | Minor / P3 |
| Докази | `docs/sprint5/evidence/BUG-016-1.png` (форма Register) |

### BUG-018. Відновлення логіна розкриває пароль і виконує вхід

| Поле | Значення |
|---|---|
| Тест / вимога | TC-SRS-032 / F-30: для підтвердженого профілю система показує логін клієнта; пароль не відображається |
| Результат v1 → v2 | Not Run → Failed |
| Передумови | Контрольний профіль `dasha_mal` зареєстровано і підтверджено до запуску (повідомлення «Welcome dasha_mal», «Your account was created successfully. You are now logged in.») |
| Кроки | Log Out; Forgot login info?; ввести дані профілю; Find My Login Info |
| Очікуваний результат | Показано лише логін; пароль не розкривається |
| Фактичний результат | Профіль знайдено, на екран у відкритому вигляді виведено `Username: dasha_mal` і `Password: 1234`, одразу виконано вхід у кабінет |
| Дата повторного прогону | 13.12.2026 (за словами виконавця) |
| Історія | Перший прогін (`mariia_test`) завершився помилкою «The customer information provided could not be found». Його не враховано: профіль не був підтверджений, як вимагає кейс. Дефект стосується результату повторного прогону |
| Severity / Priority | Critical / P1: розкриття пароля і автоматичний вхід порушують S-20 (як і в `bug-reports.docx`) |
| Докази | `docs/sprint5/evidence/BUG-018-1.png` (вивід `Username: dasha_mal`, `Password: 1234`, прогін 13.12.2026); скриншот реєстрації `dasha_mal` також є |

## 3. BUG-017. Request Loan не перевіряє діапазон суми

| Поле | Значення |
|---|---|
| Тест / вимога | TC-SRS-037 (999,99) і TC-SRS-040 (1 000 000,01) / F-110: сума кредиту від 1 000 до 1 000 000 |
| Результат v1 → v2 | Not Run → Failed |
| Кроки | Кабінет `mariia_test`, рахунок #33324; Request Loan; Loan Amount = 999.99 (окремо 1000000.01), Down Payment = 100; Apply Now |
| Очікуваний результат | Заявки поза діапазоном відхиляються (Denied); новий кредит не створюється |
| Фактичний результат | Обидві заявки Approved, створено кредитні рахунки: #37320 (999.99) і #39096 (1000000.01) |
| Severity / Priority | Major / P2 |
| Докази | `docs/sprint5/evidence/BUG-017-1.png`, `BUG-017-2.png`. Скриншоти схвалених заявок із підписами сум (дата на сторінці 12-8-2026): 999.9 → #37320, 1000.00 → #37875, 1000000.00 → #38430, 1000000.01 → #39096. Заявки на межі діапазону схвалено правильно; дефект у схваленні 999.99 і 1000000.01. За словами виконавця, введено 999.99 (за кейсом), підпис «999.9» — одруківка; підпис на скриншоті слід виправити |

Супутній результат: TC-SRS-036 (переказ 100000.01 пройшов замість відхилення) — Failed, дефект BUG-012 (додати TC-SRS-036 у поле Linked TC-ID).

## 4. Статуси раніше відкритих дефектів і Issues модуля

Статуси — за журналом регресії та коментарям в Issues. Дефекти демо-застосунку BUG-001, 002, 005…009 повторно перевірено на v2 **14.12.2026** («Підтверджено у v2. Дата: 14.12.2026»). Для кожного створено Issue у Спринті 5. Для Issues модуля #2, #3, #8 — «Виправлення у v2 підтверджено, дата: 14.12.2026»; #4, #5, #7 — «Не виправлено у v2. Дата: 14.12.2026».

| Дефект / Issue | Кейс або тест | v1 → v2 | Severity / Priority | Статус |
|---|---|---|---|---|
| BUG-001 (#34) | TC-SRS-019 | Failed → Failed | Critical / P1 | Open |
| BUG-002 (#35) | TC-SRS-020 | Failed → Failed | Major / P2 | Open |
| BUG-003 (#36) | TC-SRS-025, 027 | Failed → Blocked | Major / P2 | Blocked (повторної перевірки на v2 немає) |
| BUG-005 (#37) | TC-SRS-005 | Failed → Failed | Minor / P3 | Open |
| BUG-006 (#38) | TC-SRS-009 | Failed → Failed | Minor / P3 | Open |
| BUG-007 (#39) | TC-SRS-014 | Failed → Failed | Minor / P3 | Open |
| BUG-008 (#40) | TC-SRS-016 | Failed → Failed | Major / P2 | Open |
| BUG-009 (#41) | TC-SRS-021, TC-SRS-024 | Failed → Failed | Major / P2 | Open |
| Issue #2 | `LoanCalculatorTest.loanTermBoundariesAreAccepted` | Failed → Passed | Major / P2 | Closed |
| Issue #3 | `TransferValidatorTest.validate_InvalidToIban_ReturnsInvalidToIban` | Failed → Passed | Major / P1 | Verified |
| Issue #4 | `TransferValidatorTest.isValidIban_WrongMod97_ReturnsFalse` | Failed → Failed | Major / P1 | Reopened |
| Issue #5 | `AccountLedgerTest.withdrawFullBalanceLeavesZero` | Error → Error | Major / P1 | Reopened |
| Issue #7 | `TransferValidatorTest.dailyLimitIs100000PerSrs11` | Failed → Failed | Major / P1 | Reopened |
| Issue #8 | `LoanCalculatorTest.monthlyPaymentUsesFullRatePrecision` | Failed → Passed | Major / P2 | Closed |

Підсумок за статусами (24 унікальні дефекти): New 8, Open 9, Reopened 3 (#4, #5, #7), Closed 2 (#2, #8), Verified 1 (#3), Blocked 1 (BUG-003). Priority: P1 — 6, P2 — 11, P3 — 7.

Примітки: (1) у журналі BUG-009 пов'язано з TC-SRS-021 і 024, а в `bug-reports.docx` Спринту 3 — з іншими кейсами; прив'язку слід звірити. (2) BUG-004 не використовувався. (3) Issue #3 закрито в GitHub, у документах статус Verified. (4) Дата на сторінках BUG-017 (12-8-2026) відрізняється від дати прогону 07.12.2026 — зафіксовано як ризик у звіті.
