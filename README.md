# Лаб 15 - B222270044 - Г. Оргилсайхан

**Сэдэв:** Git workflow, PR review ба CI (F.CSA313, 2026). Ганцаарчилсан хувилбар.

```
$ java -version
openjdk version "25.0.5.1" 2026-11-17
OpenJDK Runtime Environment (build 25.0.5.1+2-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 25.0.5.1+2-1-26.04.1-Ubuntu, mixed mode, sharing)

$ mvn -version
Apache Maven 3.9.12
Maven home: /usr/share/maven
Java version: 25.0.5.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-25-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "7.0.0-48-generic", arch: "amd64", family: "unix"
```

Локал build OpenJDK 25 дээр (`maven.compiler.release` = 17), CI нь Temurin 17 дээр ажилласан.

## Товч үр дүн

| Үзүүлэлт | Утга | Нотолгоо |
|---|---|---|
| Starter | 4 тест, Checkstyle-ийн зөрчил 0, хамралтын хаалга биелсэн | `results/mvn-verify-start.txt` |
| main руу шууд push | Татгалзсан (GH013) | `results/direct-push-rejected.txt` |
| [PR #1](https://github.com/Orgilsaikhan/lab15-sqat/pull/1) | `multiply`, `divide`; review-ийн өмнө 13, дараа нь 16 тест | `results/mvn-verify-pr1.txt`, `results/mvn-verify-pr1-review.txt` |
| [PR #2](https://github.com/Orgilsaikhan/lab15-sqat/pull/2) | Checkstyle улаан → JaCoCo улаан → ногоон | `results/pr2-1-checkstyle.txt`, `pr2-2-coverage.txt`, `pr2-3-green.txt` |
| Эцсийн тестийн тоо | 20 | `results/pr2-3-green.txt` |

## Хэсэг 1: Хамгаалагдсан main

Ruleset `main-protection`, Target: `main`, Enforcement: Active, Bypass list хоосон:

- Require a pull request before merging — Required approvals: 0 (ганцаараа хийсэн, GitHub авторыг өөрийн PR-ыг approve хийлгэдэггүй)
- Require status checks to pass — `build`
- Require branches to be up to date before merging
- Block force pushes

main руу шууд push хийсэн оролдлогын хариу:

```
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

## Хэсэг 2-3: PR #1 ба review

[PR #1](https://github.com/Orgilsaikhan/lab15-sqat/pull/1): `multiply(a, b)`, `divide(a, b)` ба `b == 0` үеийн `IllegalArgumentException`. CI ногоон болсны дараа PR нээснээс хойш нэг цаг өнгөрөөд review хийж, олдворуудыг засаад squash merge хийсэн.

| № | Олдвор | Checklist-ийн чиглэл | Эх | Авторын хариу |
|---|---|---|---|---|
| 1 | `divide(Integer.MIN_VALUE, -1)` халиад сөрөг тоо буцаана, тест ба Javadoc алга | 1. Зөв байдал | Self + AI | **Зассан** — Javadoc ба тест нэмсэн |
| 2 | `divideByZeroThrows` exception-ий мессежийг шалгадаггүй | 2. Тестүүд | Self + AI | **Зассан** — `getMessage()`-ийг яг утгаар шалгана |
| 3 | `multiply` халихад чимээгүй буруу тоо буцаана, `multiplyExact` хэрэгтэй юу? | 1. Зөв байдал | Self + AI | **Няцаасан** — `add`, `subtract` мөн адил халидаг, ганц методыг өөрчилбөл класс дотроо зөрчилдөнө. Дүрмийг классын Javadoc-д бичсэн |
| 4 | Классын Javadoc-ийн «PR #1-ээр ... нэмнэ» өгүүлбэр хуучирна | 3. Уншигдах байдал | Self | **Зассан** — халилтын дүрмээр сольсон |
| 5 | Хуваагч сөрөг үеийн тест алга | 2. Тестүүд | AI | **Зассан** — `divide(7, -2)`, `divide(-7, -2)` нэмсэн |
| 6 | Төлөвгүй методууд instance хэвээр | 5. Дизайн | AI | **Няцаасан** — худал дохио: AI өөрөө өөрчлөх шаардлагагүй гэсэн |
| 7 | Commit мессеж харагдахгүй байна | 6. Процесс | AI | **Няцаасан** — худал дохио: мессеж санал болгосон хэлбэртэй нь ижил |

Засвар: commit `f609cfe` (PR #1 дотор). AI review-ийн prompt, түүхий хариулт, шийдвэрүүд: [`review-ai.md`](review-ai.md).

PR #2 дээрх олдвор: `percentOf` нь `b == 0` үед 0 буцаадаг бол `divide` exception шиддэг (5. Дизайн). Даалгаврын өгсөн зан төлөв тул хэвээр үлдээж, 0 буцаах тохиролцоог Javadoc-д бичиж, тестээр баталгаажуулсан.

## Хэсэг 4: PR #2 — улаан CI

[PR #2](https://github.com/Orgilsaikhan/lab15-sqat/pull/2), commit бүрийн CI-ийн дүн:

| Commit | Юу өөрчилсөн | CI | Унасан хаалга |
|---|---|---|---|
| [`83fe30c`](https://github.com/Orgilsaikhan/lab15-sqat/commit/83fe30c54576d236b649f6d56dd28e6307fc86c9) | Муу хувилбар | [улаан](https://github.com/Orgilsaikhan/lab15-sqat/actions/runs/50633762745) | 1. Checkstyle |
| [`58c24f0`](https://github.com/Orgilsaikhan/lab15-sqat/commit/58c24f01f9c1260f94b1b802030f76fc97adf892) | Зөвхөн хэв маяг | [улаан](https://github.com/Orgilsaikhan/lab15-sqat/actions/runs/50634293175) | 3. JaCoCo |
| [`d2bdcc6`](https://github.com/Orgilsaikhan/lab15-sqat/commit/d2bdcc629fe3466df66c229722ed67c8e2e58cbe) | 4 тест, Javadoc | [ногоон](https://github.com/Orgilsaikhan/lab15-sqat/actions/runs/50634885686) | — |

**1-р commit** (`results/pr2-1-checkstyle.txt`):

```
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[40,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[41,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[42,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[42,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[42,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[42,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-checkstyle-plugin:3.3.1:check (checkstyle-check) on project lab15-review-ci: You have 6 Checkstyle violations.
```

**2-р commit** (`results/pr2-2-coverage.txt`):

```
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 16, Failures: 0, Errors: 0, Skipped: 0
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

**3-р commit** (`results/pr2-3-green.txt`):

```
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 20, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

### Яагаад эхний логт JaCoCo гараагүй вэ?

Maven lifecycle-ийн үе шатууд дарааллаараа ажиллана: `validate` → `compile` → `test` → `package` → `verify`. Аль нэг үе шатны goal унавал Maven дараагийнх руу шилжихгүй зогсоно. `pom.xml`-д Checkstyle нь хамгийн эхний `validate`-д, JaCoCo-гийн `check` нь сүүлийн `verify`-д холбогдсон. Тиймээс 1-р commit дээр build `validate`-д зогсож, код хөрвүүлэгдээгүй, тест ажиллаагүй, хэмжих хамралт ч үүсээгүй. Хэв маягийг зассаны дараа л build `verify` хүрч, `percentOf`-ийн тестгүй 3 мөр илэрсэн: 10 мөрөөс 7 нь хучигдсан тул 0.70.

## Дүгнэлт

Review CI-ийн барьж чадахгүй зүйлсийг олсон: PR #1 бүх хаалгыг давсан ногоон байхад `divide(Integer.MIN_VALUE, -1)`-ийн халилт, мессежийг шалгадаггүй сул assertion, хуучирсан Javadoc үлдсэн байв. Эдгээр нь кодын утга, зорилготой холбоотой тул хэв маягийн дүрэм эсвэл хамралтын хувиар илрэхгүй. Харин CI нь хүний анзаарахгүй өнгөрөөж болох зүйлийг алдалгүй барьсан: операторын эргэн тойрны 4 зай дутууг мөр, баганаар нь зааж, хамралт 0.70 болсныг тоогоор хэлсэн. AI review 6 олдвороос 4 хэрэгтэй санал өгч, сөрөг хуваагчийн дутуу тестийг нэмж олсон ч 2 нь худал дохио (33%) байсан нь Лекц 15-ын ~25%-тай ойролцоо, иймээс олдвор бүрт шийдвэр гаргах хүн хэрэгтэй. «Жижиг PR, түргэн эргэлт» зарчим батлагдсан: PR #1 `src/`-д ердөө 93 мөр нэмсэн тул мөр бүрийг нь бүрэн шалгах боломжтой, CI нэг минутад багтаж хариу өгсөн. PR #2-ын алхам бүр ганц шалтгаантай байсан учраас улаан CI-ийн логоос юуг засахыг шууд мэдэж болсон. Энэ процессыг курсын төслүүдэд хэрэглэх нь зүйтэй: хамгаалагдсан main, нэг зорилготой жижиг PR, заавал ногоон CI гэсэн гурвыг төслийн эхний өдрөөс тохируулахад хэдхэн минут л шаардана.

## Репо бүтэц

```
├── pom.xml                    # 3 хаалга: Checkstyle, Surefire, JaCoCo (80%)
├── checkstyle.xml
├── .github/workflows/ci.yml   # mvn -B verify, Temurin 17
├── review-checklist.md        # 6 чиглэлийн checklist
├── review-ai.md               # AI review: prompt, түүхий хариулт, шийдвэр
├── results/                   # бүх ажиллуулалтын текст гаралт
└── src/
    ├── main/.../Calculator.java
    └── test/.../CalculatorTest.java
```
