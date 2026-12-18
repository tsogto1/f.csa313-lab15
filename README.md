# Лаб 15 — Git workflow, PR review, CI

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

Maven төсөл: энгийн тооны машин + гурван хаалгатай CI.

## Оюутны мэдээлэл

- Нэр: Х.Цогтбаяр
- Оюутны код: B232270072
- GitHub: [tsogto1](https://github.com/tsogto1)
- Гүйцэтгэсэн хэлбэр: ганцаарчилсан (хамтрагчгүй, Хэсэг 3-ын ганцаарчилсан хувилбараар)
- Үйлдлийн систем: Debian Linux (amd64)

### Орчны хувилбар (`results/versions.txt`)

```text
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (build 21.0.13.1+2-1-deb13u1-Debian)
OpenJDK 64-Bit Server VM (build 21.0.13.1+2-1-deb13u1-Debian, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 21.0.13.1, vendor: Debian, runtime: /usr/lib/jvm/java-21-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "6.12.118+deb13-amd64", arch: "amd64", family: "unix"
```

Локал дээр JDK 21 ашигласан бол GitHub Actions дээрх CI нь Temurin JDK 17 дээр ажилладаг.

## CI-ийн хаалганууд (`mvn -B verify`)

1. **Checkstyle** — кодын хэв маяг (`checkstyle.xml`), зөрчил байвал шууд улаан
2. **Surefire** — нэгжийн тестүүд, нэг ч тест унавал улаан
3. **JaCoCo** — шугамын хамралт **80%-иас доош** бол улаан

## Локал ажиллуулах

```bash
mvn verify
```

## Ажлын урсгал

Шууд `main`-д push хийхгүй! Feature branch -> PR -> review -> CI ногоон -> merge.

PR бүрийг `review-checklist.md`-ийн 6 чиглэлээр шалгана.

## Хэсэг 1: Хамгаалагдсан main

`main` branch-ийг **Settings → Rules → Rulesets** хэсэгт `protect-main` нэртэй branch ruleset-ээр хамгаалсан:

| Тохиргоо | Утга |
|---|---|
| Enforcement status | Active |
| Target branches | `main` (default branch) |
| Require a pull request before merging | Идэвхтэй, Required approvals: **0** (ганцаараа хийсэн тул — GitHub авторыг өөрийн PR-ыг approve хийлгэдэггүй) |
| Require status checks to pass | Идэвхтэй, шаардлагатай check: **`build`** |
| Require branches to be up to date before merging | Идэвхтэй |
| Block force pushes | Идэвхтэй |
| Bypass list | Хоосон |

Шалгалт: `main` дээр шууд commit хийж push хийхэд GitHub татгалзсан (`results/direct-push-rejected.txt`):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
error: failed to push some refs to 'https://github.com/tsogto1/f.csa313-lab15.git'
```

Татгалзсаны дараа локал commit-ийг `git reset --hard origin/main`-ээр буцаасан. Үүнээс хойш `main` руу орсон бүх өөрчлөлт (results/, README) зөвхөн PR-аар орсон.

## Хэсэг 2-3: PR #1 — multiply, divide ба review

- PR #1: https://github.com/tsogto1/f.csa313-lab15/pull/1
- 2 commit: `feat: multiply and divide with tests` → `fix: address review comments`; хоёр commit-ийн CI хоёулаа ногоон.
- Тестийн тоо 4 → 17 (анхны commit) → 19 (review-ийн засварын дараа), хамралт 100%, Checkstyle 0 зөрчил (`results/mvn-verify-pr1.txt`).
- Review: PR нээснээс хойш 1 цаг завсарласны дараа өөрийн PR-аа checklist-ийн дагуу "өөр хүний нүдээр" шалгаж, мөн diff-ийг AI туслахад (Claude) өгч review хийлгэсэн. AI-ийн гаралт болон миний шийдвэр `review-ai.md`-д хадгалагдсан. Олдвор бүрийг Files changed дээр тухайн мөрөнд inline сэтгэгдлээр бичиж, бүгдэд нь хариулсан.
- Бүх сэтгэгдэлд хариулж, CI ногоон болсны дараа **Squash and merge** хийсэн.

### Review-ийн олдворууд

| # | Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|---|
| A1 | `multiply(Integer.MAX_VALUE, 2)` int overflow болж `-2` буцаана | 1. Зөв байдал | **Зассан** — Javadoc-д overflow-ийн зан төлөвийг тайлбарлаж, `multiplyOverflowWraps` тест нэмсэн (commit `949d887`) |
| A2 | `divide(Integer.MIN_VALUE, -1)` overflow болж `Integer.MIN_VALUE` буцаана, тест байхгүй | 1. Зөв байдал | **Зассан** — Javadoc-д тайлбар болон `divideMinValueByMinusOneOverflows` тест нэмсэн (`949d887`) |
| A3 | `multiplyIntLimitsByOne` зөвхөн ×1-ийг шалгадаг, нэг тестэд хоёр assert | 2. Тест | **Зассан** — `assertAll` ашиглаж нэгтгэсэн (`949d887`) |
| A4 | Java файлуудын төгсгөлд newline байхгүй | 3. Уншигдах байдал | **Зассан** — хоёр файлын төгсгөлд newline нэмсэн (`949d887`) |
| A5 | 0-д хуваахад `ArithmeticException` илүү тохиромжтой юу | 5. Дизайн | **Няцаасан** — лабын заавар `IllegalArgumentException` шаардсан |
| A6 | Төлөвгүй класс тул методуудыг `static` болгох | 5. Дизайн | **Няцаасан** — add/subtract static биш, тестүүд объект үүсгэж ашигладаг; нэгэн жигд байдлыг хадгалсан |
| A7 | `results/direct-push-rejected.txt` feature PR-д холбоогүй | 6. Процесс | **Няцаасан** — заавар Хэсэг 1-ийн results/ файлуудыг PR #1-д нэмэхийг шаардсан |
| A8 | Классын Javadoc-ийн `<p>` догол мөрийг устгасан | 3. Уншигдах байдал | **Няцаасан** — устгасан тайлбар нь "multiply, divide-ыг нэмнэ" гэсэн хуучирсан тайлбар байсан |

## Хэсэг 4: PR #2 — улаан CI-ийг зориуд үзэх

- PR #2: https://github.com/tsogto1/f.csa313-lab15/pull/2
- 3 commit, Checks-ийн түүх: ❌ → ❌ → ✅

| Commit | Мессеж | CI | Нотолгоо |
|---|---|---|---|
| `82c381c` | feat: percent (deliberately bad) | ❌ Checkstyle | `results/pr2-1-checkstyle.txt` |
| `c77e5ab` | style: fix checkstyle violations in percentOf | ❌ JaCoCo | `results/pr2-2-coverage.txt` |
| `1fb2120` | test: add percentOf tests | ✅ | `results/pr2-3-green.txt` |

### 1-р commit — Checkstyle-ийн 6 зөрчил

```text
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[41,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[42,10] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[43,18] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[43,18] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[43,24] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[43,24] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-checkstyle-plugin:3.3.1:check (checkstyle-check) on project lab15-review-ci: You have 6 Checkstyle violations.
```

### 2-р commit — хэв маяг засагдсан, JaCoCo-гийн хаалга унасан

Нэрийг `percentOf` болгож, `if`-д `{}` нэмж, операторуудын хоёр талд зай авсан. Тест нэмээгүй тул `percentOf`-ийн 3 мөр хамрагдаагүй:

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 19, Failures: 0, Errors: 0, Skipped: 0
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[INFO] BUILD FAILURE
```

### 3-р commit — ногоон

`percentOf`-д 3 тест нэмсэн (`b == 0` салааг оролцуулан):

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 22, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

Ногоон болсны дараа `percentOf`-ийн мөрөн дээр review сэтгэгдэл бичиж ("divide() exception шиддэг боловч percentOf() 0 буцааж байна — зориуд уу?"), хариулсны дараа merge хийсэн.

### Яагаад эхний логт JaCoCo гараагүй вэ (Maven lifecycle)

Maven-ий default lifecycle-ийн үе шатууд дараалан ажилладаг: `validate → compile → test → package → verify`. `pom.xml`-д Checkstyle-ийн `check` goal нь **`validate`** үе шатад, JaCoCo-гийн `check` goal нь **`verify`** үе шатад холбогдсон. Нэг үе шатын goal унахад Maven бүх build-ийг тэр дор нь зогсоодог. Тиймээс 1-р commit дээр Checkstyle хамгийн эхний `validate` үе шатад унасан бөгөөд `compile`, `test` (Surefire), `verify` (JaCoCo) үе шатууд огт ажиллаагүй — логт JaCoCo-гийн мөр байхгүй нь үүнийг харуулж байна. Хэв маягийг засахад л build `verify` хүртэл явж, хамралтын хаалга ажилласан.

## Дүгнэлт

Review нь CI-ийн барьж чадахгүй логик эрсдэлийг олсон: PR #1-д бүх тест ногоон, шугамын хамралт 100% байсан ч `multiply`, `divide`-ийн int overflow (A1, A2) огт тестлэгдээгүй байсан. Хамралт 100% байх нь бүх хилийн утга шалгагдсан гэсэн үг биш гэдгийг үүнээс ойлгосон. Харин CI нь хүн амархан анзааралгүй өнгөрөх зүйлсийг — операторын эргэн тойрны зай, нэршлийн дүрэм, тестгүй үлдсэн 3 мөрийг — нэг ч алдаагүй, автоматаар барьсан. Мөн CI улаан үед merge товч түгжигдсэн тул "дараа нь засна" гэж муу код оруулах боломжгүй байсан. PR #2 нь 185 мөртэй, 15 минутын дотор улаан → улаан → ногоон болж merge хийгдсэн тул "жижиг PR, түргэн эргэлт" зарчим миний туршлагаар батлагдсан. PR #1-д 1 цагийн завсарлагааны дараа кодоо дахин харахад анх бичихдээ анзаараагүй асуудлуудыг олсон. Ганцаараа хийхэд AI review нь хамтрагчийг бүрэн орлохгүй ч эхний шүүлтүүрийн үүргийг гүйцэтгэсэн. Энэ процессыг (хамгаалагдсан main, PR, CI хаалга) курсын болон дипломын төслүүддээ хэрэглэнэ.

## Нэмэлт даалгавар: AI ба хүний review

AI нийт 8 олдвор илрүүлснээс 4-ийг хүлээн зөвшөөрч, 4-ийг няцаасан (`review-ai.md`).

| Үзүүлэлт | Үр дүн |
|---|---:|
| Нийт олдвор | 8 |
| Хүлээн зөвшөөрсөн | 4 |
| Няцаасан | 4 |
| Няцаасан хувь | 50% |

| Олдвор | AI | Хүн (өөрийн review) |
|---|:---:|:---:|
| A1–A2 overflow | ✅ | ✅ |
| A3 сул тест (×1, assertAll) | ✅ | ✅ |
| A4 файлын төгсгөлийн newline | ✅ | ✅ |
| A5–A8 (няцаасан) | ✅ | — |
| PR #2: `percentOf` b == 0 үед 0, `divide` exception — зөрчилдөөн | — (PR #2-ыг AI review хийгээгүй) | ✅ |

AI-ийн гаргасан нийт 8 олдворын 50%-ийг няцаасан. Няцаасан бүх олдворыг худал дохио гэж ангилбал энэ үзүүлэлт лекцэд дурдсан ойролцоогоор 25%-аас хоёр дахин өндөр байна. Гэхдээ зарим олдвор нь бодит алдаа бус, дизайны хувилбар болон сайжруулалтын санал байсан. AI нь лабораторийн тусгай шаардлага болон төслийн нөхцөл байдлыг бүрэн харгалзан үзээгүй (A5, A7 нь лабын зааврыг мэдэхгүйгээс үүссэн) тул гаргасан санал бүрийг шууд хэрэгжүүлэхээс өмнө шаардлагатай тулгаж, хүний оролцоотойгоор үнэлэх нь чухал гэж дүгнэсэн.
