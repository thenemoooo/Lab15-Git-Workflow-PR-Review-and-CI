# Лаб 15 — Git workflow, PR review, CI

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

- **Овог нэр:** Н.Ням-Од
- **Оюутны код:** B222270805
- **GitHub:** [thenemoooo](https://github.com/thenemoooo)
- **Хувилбар:** ганцаарчилсан (хамтрагчгүй): өөрийн review + AI review, Required approvals = 0

Орчин (`results/versions.txt`):

```
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Homebrew (build 17.0.21.1+0)
OpenJDK 64-Bit Server VM Homebrew (build 17.0.21.1+0, mixed mode, sharing)
Apache Maven 3.10.3 (4234abdc589185140e07bdddc1df8641e20288df)
Java version: 17.0.21.1, vendor: Homebrew
OS name: "mac os x", version: "27.0.1", arch: "aarch64", family: "mac"
```

Төсөл нь энгийн тооны машин бөгөөд гурван хаалгатай CI-тэй.

## CI-ийн хаалганууд (`mvn -B verify`)

1. **Checkstyle**: кодын хэв маяг (`checkstyle.xml`). Зөрчил байвал шууд улаан болно.
2. **Surefire**: нэгжийн тестүүд. Нэг ч тест унавал улаан болно.
3. **JaCoCo**: шугамын хамралт **80%-иас доош** бол улаан болно.

Локал дээр ажиллуулах: `mvn -B verify`. Эхлэлийн төлөв (`results/mvn-verify-start.txt`): `You have 0 Checkstyle violations`, `Tests run: 4`, `All coverage checks have been met`, `BUILD SUCCESS`.

## Хэсэг 1: Репо ба хамгаалагдсан main

Starter-ийг `chore: starter project with CI gates` гэсэн нэг commit-оор `main`-д push хийсэн. Дараа нь Actions дээр `ci` ногоон болсны дараа `main`-д ruleset тохируулсан. Тохиргоог `gh api` гаралтаар нь `results/ruleset.txt`-д хадгалсан.

| Тохиргоо | Утга |
|---|---|
| Ruleset | `protect-main`, Target: default branch (`main`), Enforcement: **Active** |
| Require a pull request before merging | ✅, Required approvals: **0** (ганцаарчилсан: GitHub авторыг өөрийн PR-ыг approve хийлгэдэггүй) |
| Require status checks to pass | ✅, `build` (GitHub Actions) |
| Require branches to be up to date | ✅ (`strict_required_status_checks_policy: true`) |
| Block force pushes | ✅ (`non_fast_forward`) |
| Restrict deletions | ✅ (`deletion`) |
| Bypass list | **хоосон** (`bypass_actors: []`) |

Шалгалт: `main` дээр шууд commit хийж push хийхэд GitHub татгалзсан (`results/direct-push-rejected.txt`):

```
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

Үүний дараа локал commit-оо `git reset --hard origin/main`-оор буцаасан. Ингэснээр `results/` болон README зэрэг бүх өөрчлөлт зөвхөн PR-аар орох болсон.

## Хэсэг 2: PR #1 (multiply, divide)

**PR #1:** https://github.com/thenemoooo/Lab15-Git-Workflow-PR-Review-and-CI/pull/1 (`feature/multiply-divide`)

- `multiply(a, b)` нэмсэн. `divide(a, b)` нь `b == 0` үед `IllegalArgumentException("0-д хуваах боломжгүй")` шиднэ. Бусад тохиолдолд 0 руу тасалдаг бүхэл хуваалт хийнэ: `divide(-7, 2) == -3`.
- Тестүүдийг BVA-аар (Лекц 8) сонгосон:
  - **multiply:** эерэг, 0 (хоёр талаас), нэг ба хоёр сөрөг, нэгж элемент (x·1 ба 1·x), int-ийн overflow.
  - **divide:** үлдэгдэлгүй, таслагдах (±7/2), сөрөг хуваагч, хуваагдагч 0, `MIN_VALUE / -1` overflow, `MAX_VALUE / -1`, 0-д хуваахыг `assertThrows` болон мессежийн шалгалтаар.
- Тестийн бүх нэр camelCase хэлбэртэй, жишээ нь `divideByZeroThrows`.
- `results/mvn-verify-pr1.txt` (review-ээс өмнө): `0 Checkstyle violations`, `Tests run: 13`, `All coverage checks have been met`.
- PR-ын тайлбарыг Лекц 15-ын загвараар бичсэн: **Юу өөрчилсөн / Яагаад / Яаж шалгасан / Reviewer-ээс асуух зүйл**.

## Хэсэг 3: Review (ганцаарчилсан хувилбар)

PR #1-ийг 09:14-д нээсэн. **1 цаг гаруй завсарласны дараа** (10:23-аас) хоёр review хийсэн:

1. **AI review:** Claude Opus 5.5-д кодын diff-ийг өгч `review-checklist.md`-ийн 6 чиглэлээр review хийлгэсэн. Гаралт болон олдвор бүрийн шийдвэр `review-ai.md`-д байна. Мөрийн 6 inline сэтгэгдэл тус бүр дор шийдвэрээ хариулт болгон бичсэн.
2. **Өөрийн review (хүн):** `review-checklist.md`-ээр "өөр хүний нүдээр" шалгаж, 3 inline сэтгэгдэл бичсэн.

### Олдворын хүснэгт

| # | Эх үүсвэр | Олдвор (файл:мөр) | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|---|---|
| H-1 | Хүн | `CalculatorTest.java:98`: тестийн нэр зөвхөн `MIN_VALUE / -1`-ийг заасан ч дотор нь `MAX / -1`-ийг хамт шалгадаг | Тестүүд | **Зассан** (`d9bca8e`): хоёр тест болгож салгасан |
| H-2 | Хүн | `Calculator.java:6`: class-ын Javadoc кодын үйлдлийг биш, түүхийг (аль PR-аар нэмсэн) бичсэн | Уншигдах байдал | **Зассан** (`d9bca8e`): зорилго болон онцгой тохиолдлыг л бичдэг болгосон |
| H-3 | Хүн | `CalculatorTest.java:59`: `multiplyByOne` зөвхөн `-9·1`-ийг шалгадаг, `1·x` эрэмбэ байхгүй | Тестүүд | **Зассан** (`d9bca8e`): `multiply(1, 9) == 9` нэмсэн |
| AI-1 | AI | `Calculator.java:35`: `divide(MIN_VALUE, -1)` overflow тестгүй | Зөв байдал | **Зассан** (`0b33ff0`): Javadoc болон тест нэмсэн |
| AI-2 | AI | `Calculator.java:23`: `multiply` overflow, `multiplyExact` санал болгосон | Зөв байдал | **Хэсэгчлэн** (`0b33ff0`): add/subtract-тэй нийцүүлж wrap-around-ийг баримтжуулж тестэлсэн |
| AI-3 | AI | `CalculatorTest.java:93`: `divide(0, 0)`, сөрөг хуваагдагч нэмэх | Тестүүд | **Няцаасан**: ижил `b == 0` салаа, шинэ эквивалент анги биш (худал дохио) |
| AI-4 | AI | `Calculator.java:33`: мессежийг тогтмол болгох | Уншигдах байдал | **Няцаасан**: мессеж бол хэрэглэгчийн гэрээ, тест тусад нь барих ёстой |
| AI-5 | AI | `Calculator.java:31`: аргуудыг `static` болгох | Дизайн | **Няцаасан**: starter-ийн instance дизайнтай зөрнө (худал дохио) |
| AI-6 | AI | `CalculatorTest.java:45`: нэг тестэд 2 assert | Тестүүд | **Няцаасан**: нэг тест нэг эквивалент анги шалгадаг |
| AI-7 | AI | PR: `results/` лог их | Процесс | **Засваргүй**: лабын журмаар Хэсэг 1-ийн нотолгоо PR #1-ээр орно, кодын diff ~85 мөр |

Бүх сэтгэгдэлд хариулсны дараа CI ногоон болсон. Ruleset-ийн шаардлага (PR + `build`) хангагдсан тул **Squash and merge** хийсэн.

## Хэсэг 4: PR #2 (улаан CI-ийг зориуд үзэх)

**PR #2:** https://github.com/thenemoooo/Lab15-Git-Workflow-PR-Review-and-CI/pull/2 (`feature/percent`)

PR-ыг 3 commit-оор хийсэн. Commit бүрийн Checks-ийн дүн PR-ын түүхэнд хадгалагдсан:

| Commit | Агуулга | CI | Локал лог |
|---|---|---|---|
| `d5f715c` | `Percent_Of`-ийн зориуд муу хувилбар | ❌ Checkstyle | `results/pr2-1-checkstyle.txt` |
| `3c81e87` | Зөвхөн хэв маягийг зассан (`percentOf`, `{}`, `a * 100.0 / b`), тест нэмээгүй | ❌ JaCoCo | `results/pr2-2-coverage.txt` |
| `da14ea0` | `percentOf`-д 3 тест (`b == 0` салааг оролцуулсан) | ✅ | `results/pr2-3-green.txt` |

CI-ийн логийн мөрүүдийг `results/ci-pr2-1-checkstyle.txt` болон `results/ci-pr2-2-coverage.txt`-д хадгалсан.

**1-р commit: Checkstyle-ийн 6 зөрчил:**

```
[ERROR] Calculator.java:[45,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] Calculator.java:[46,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] Calculator.java:[47,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] Calculator.java:[47,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] Calculator.java:[47,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] Calculator.java:[47,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
[ERROR] Failed to execute goal ...maven-checkstyle-plugin:3.3.1:check (checkstyle-check) ...: You have 6 Checkstyle violations.
```

**2-р commit: JaCoCo-гийн хаалга:**

```
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 16, Failures: 0, Errors: 0, Skipped: 0
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[ERROR] Failed to execute goal org.jacoco:jacoco-maven-plugin:0.8.12:check (coverage-check) ...: Coverage checks have not been met.
```

**3-р commit: ногоон:** `You have 0 Checkstyle violations`, `Tests run: 19`, `All coverage checks have been met`, `BUILD SUCCESS`. Эхний хоёр commit-ын үед PR-ын merge төлөв `BLOCKED` байсан. Ногоон болсны дараа `CLEAN` болж, **Squash and merge** хийсэн.

**Яагаад эхний логт JaCoCo гараагүй вэ?** Maven-ий lifecycle үе шатууд дарааллаар ажилладаг: `validate → compile → test → package → verify`. Аль нэг үе шат унавал дараагийнх нь ажиллахгүй. `pom.xml`-д Checkstyle-ийн `check` нь хамгийн эхний **validate** үе шатанд холбогдсон. Тиймээс хэв маягийн зөрчил байхад build тэнд зогсож, код хөрвүүлэгдэхгүй, тест ажиллахгүй. Хамгийн сүүлийн **verify** үе шатанд холбогдсон JaCoCo-гийн `check` хүртэл огт хүрээгүй. Хэв маягийг зассаны дараа л build `test`-ийг давж `verify` хүртэл очсон. Тэгэхэд л `percentOf`-ийн тестгүй 3 мөр хамралтыг 0.70 болгосныг JaCoCo илрүүлсэн.

## Нэмэлт даалгавар: AI review ба хүний review-ийн харьцуулалт

PR #1-ийн diff-ийг AI-д (Claude Opus 5.5) `review-checklist.md`-ийн 6 чиглэлээр review хийлгэсэн. Гаралт болон шийдвэрүүд `review-ai.md`-д байна. Үүний дараа өөрөө checklist-ээр review хийсэн. AI-ийн олдворуудыг өөрийн review-ийн үеэр давтаагүй.

| Хэмжүүр | Хүн (өөрийн review) | AI |
|---|---|---|
| Олдворын тоо | 3 | 7 (+1 "асуудалгүй" дүгнэлт) |
| Хүлээн авч зассан | 3 (H-1, H-2, H-3) | 2 (AI-1, AI-2 хэсэгчлэн) |
| Зөв ажиглалт, засваргүй | 0 | 1 (AI-7) |
| Үндэслэлтэйгээр няцаасан | 0 | 2 (AI-4, AI-6) |
| Худал дохио | 0 | 2 (AI-3, AI-5) → **2/7 ≈ 29%** |
| Давхцсан олдвор | 0 | 0 |
| Голлон олсон төрөл | Тестийн нэр ба агуулгын зөрүү, Javadoc-д түүх бичсэн, тестийн эрэмбийн тэгш хэм | int-ийн overflow-ийн зааг утга, загварын санал (static, constant, parameterized) |

AI нь хүний анзаараагүй **зааг утгын** асуудлыг (`MIN_VALUE / -1`, multiply overflow) секундэд олсон. Энэ нь Лекц 15-ын "AI нь мартагдсан зааг шалгалтад сайн" гэсэн дүгнэлттэй таарч байна. Харин хүний 3 олдвор бүгд **утга ба контекст** талын байсан: тестийн нэр агуулгаа илэрхийлж байгаа эсэх, Javadoc-ийн зорилго. AI эдгээрийг огт дурдаагүй. AI-ийн олдворын 2/7 ≈ 29% нь худал дохио байсан. Хоёулаа starter-ийн дизайн болон эквивалент ангийг харгалзаагүй санал байсан. Энэ нь лекцэд дурдсан ~25%-тай ойролцоо байна. Дүгнэвэл AI review нь өнгөц ба механик зүйлсийг шүүх эхний шүүлтүүр болж чадсан. Харин олдвор бүрийг хүлээн авах эсэх шийдвэр болон merge-ийн хариуцлага хүн дээр үлдсэн.

## Дүгнэлт

Review нь CI-ийн барьж чадахгүй утгын асуудлуудыг олсон: тестийн нэр доторх assert-уудтайгаа зөрөх, Javadoc кодыг биш түүхийг бичих зэрэг нь хэв маягийн дүрэм ч, хамралтын хувь ч хэзээ ч улаан болгохгүй зүйл юм. Харин CI нь хүний алгасаж магадгүй механик зүйлсийг нэг ч алдаагүй, commit бүр дээр барьсан: `Percent_Of`-ийн 6 хэв маягийн зөрчил болон тестгүй 3 мөрийг (хамралт 0.70) секундэд илрүүлж, merge-ийг платформын түвшинд түгжсэн. Branch protection нь "яаралтай" гэсэн шалтгаар main руу шууд push хийх боломжийг бүрэн хаасныг `GH013`-ийн татгалзал харуулсан. Лекц 15-ын "жижиг PR, түргэн эргэлт" зарчим миний туршлагаар батлагдсан. PR #1-ийн кодын diff ердөө ~85 мөр байсан тул 1 цагийн завсарлагын дараа мөр бүрийг уншиж 3 бодит олдвор олж чадсан бөгөөд засвар бүр тусдаа commit болж PR-ын түүхэнд үлдсэн. PR #2-ын улаан → улаан → ногоон түүх Maven-ий lifecycle-ийн хаалгууд дарааллаар ажилладгийг бодитоор харуулсан. AI review нь хурдан эхний шүүлтүүр болсон ч олдворынх нь гуравны нэг орчим нь худал эсвэл хүрээнээс гадуур байсан тул эцсийн шийдвэрийг хүн гаргах ёстой гэдгийг ойлгосон. Энэ процессыг (feature branch, тайлбартай PR, checklist-тэй review, CI gate) курсын болон цаашдын төслүүддээ хэрэглэнэ.

## Review

PR бүрийг `review-checklist.md`-ээр шалгана.
