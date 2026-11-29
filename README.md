 Lab 11 — Mutation Testing (PIT)

Оюутны нэр: [Н.Баярбаясгалан]
Оюутны код: [B242270012]

Орчны хувилбар 
java -version
openjdk 17.0.21.1 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-26.04.1-Ubuntu, mixed mode, sharing)

mvn -version
Apache Maven 3.9.12
Maven home: /usr/share/maven
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.33.2-microsoft-standard-wsl2", arch: "amd64", family: "unix"

## Хэсэг A — Амьд мутантуудын ангилал

`mvn test-compile org.pitest:pitest-maven:mutationCoverage` ажиллуулсны дараа `target/pit-reports/index.html` тайлан болон `results/pit-start.txt` үр дүнг шинжилж, анхны сул assertion болон заагийн тест дутуугийн улмаас амьд (`SURVIVED`) үлдсэн мутантуудыг ангиллаа.

Эхний хэмжилтийн үр дүн (`results/pit-start.txt`):
- Line Coverage: 25/25 (100%)
- Generated Mutations: 63
- Killed Mutations: 17 (27%)
- Survived Mutations: 46
- No Coverage: 0
- Test Strength: 27%

Line Coverage 100% (25/25) байсан ч Mutation Coverage ердөө 27% (17/63) гарсны шалтгаан нь анхны тестүүд кодын бүх мөрийг ажиллуулж гүйцээсэн ч үр дүнг зөвхөн `assertNotNull` эсвэл өргөн муж (`assertTrue`) шалгаж байсантай холбоотой. Ийм сул шалгалт болон заагийн утгууд дутуугаас болж мутант код буруу дүн эсвэл заагийн зөрүүтэй утга буцаасан ч тестүүд амжилттай давж байв.

Амьд үлдсэн мутантуудын нарийвчилсан ангилал (`pit-start.txt`)

| Мутатор / Төрөл | Хамаарах мөр / Нөхцөл | Ангилал | Товч тайлбар ба үндэслэл |
| --- | --- | --- | --- |
| `ConditionalsBoundaryMutator` | `letterGrade` ба `scholarship` дахь `>=`, `>` харьцуулалтын заагууд (`>= 90, 80, 70, 60`, `gpa >= 3.8`, `credits >= 15`, `gpa >= 3.4`, `credits >= 12`, `gpa >= 3.0`) | Заагийн тест дутуу / Сул assertion | Яг босго утга болон түүнээс ялимгүй бага/их утгуудыг тестээр шалгаагүй тул заагийн тэмдэг өөрчлөгдөхөд тест унаагүй. |
| `RemoveConditionalMutator_ORDER_IF` | `letterGrade` болон `scholarship` дүрмийн эрэмбэлэгдсэн `if` нөхцөлүүд | Заагийн тест дутуу / Бүрхэлт сул | Нөхцөлийн салааг алгасахад хариулах заагийн оролтууд тестэд ороогүй тул зарим мутант амьд үлдсэн. |
| `RemoveConditionalMutator_ORDER_ELSE` | `letterGrade` болон `scholarship` дүрмийн `else` / дараагийн нөхцөлийн салаанууд | Сул assertion / Зааг дутуу | Салааны зөрүүг ялгаж барих нарийн хүлээгдэх утга (`assertEquals`) болон заагийн тохиолдол дутуу байсан. |
| `RemoveConditionalMutator_EQUAL_IF` | Тэнцүүгийн нөхцөл шалгах `if` салаанууд | Заагийн тест дутуу | Яг тэнцүү заагийн цэг дээрх оролтыг шалгаагүй тул нөхцөл худал болсон ч тест давсан. |
| `RemoveConditionalMutator_EQUAL_ELSE` | Тэнцүүгийн нөхцөлийн эсрэг / `else` салаанууд | Сул assertion | Тэнцүү болон тэнцүү биш үеийн ялгаатай гаралтыг нарийн шалгаагүй тул мутант устгагдаагүй. |
| `MathMutator` | `gpa` тооцоолол дахь нийлбэр (`+` / `+=`) ба дундаж олох хуваалт (`/`) үйлдлүүд | Сул assertion (`assertTrue` муж) | Онооны нийлбэр ба дундаж нь `0..4` муж дотор байгааг л шалгасан тул арифметик тэмдэг солигдоход зөрүү илрээгүй. |
| `PrimitiveReturnsMutator` | Примитив төрлийн (`int`, `double`, `boolean` гэх мэт) буцах утгыг өөрчлөх мутациуд | Сул assertion | Буцах утгын яг тоон/логик утгыг шалгаагүй тул өөр утга буцсан ч тест амжилттай гарсан. |
| `SwitchMutator` | `switch` бүтцийн салаа / `case` сонголтын өөрчлөлт | Тест дутуу / Сул assertion | `switch` салаа бүрд харгалзах оролтыг яг утгаар нь тулгаж шалгаагүй тул мутант унаагүй. |
| `EmptyObjectReturnValsMutator` | Хоосон/анхдагч объект буцаах мутациуд (`pit-start.txt` дээр 5/5 killed) | Тестээр устгагдсан | Анхнаасаа хоосон бус утга хүлээж байсан тестүүдээр эдгээр мутант устгагдсан. |

## Хэсэг B1 — Assertion-уудыг яг утгын `assertEquals` болгосон үр дүн

`ScholarshipCalculatorTest.java` доторх сул шалгалтуудыг яг утгын `assertEquals` болгон шинэчилж, `results/pit-B1.txt` тайланг хадгалсан.

- Line Coverage: 25/25 (100%)
- Generated Mutations: 63
- Killed Mutations: 30 (48%)
- Survived Mutations: 33
- No Coverage: 0
- Test Strength: 48%
- Ran Tests: 95 (1.51 tests per mutation)

## Хэсэг B2 — Зааг утгын болон бүх үсгэн дүн/нөхцөлийн тестүүдийн үр дүн (`results/pit-B2.txt`)

Зааг утгууд (`0`, `59.99`, `60`, `69.99`, `70`, `79.99`, `80`, `89.99`, `90`, `100`, `3.8`, `3.79`, `15`, `14`, `3.4`, `3.39`, `12`, `11`, `3.0`, `2.99`), бүх үсгэн дүн/оноо болон хүчингүй оролтын тестүүдийг бүрэн нэмсний дараа `results/pit-B2.txt` тайланг гаргалаа.

Ерөнхий статистик (`pit-B2.txt`):
- Line Coverage: 25/25 (100%)
- Generated Mutations: 63
- Killed Mutations: 63 (100%)
- Survived Mutations: 0
- No Coverage: 0
- Test Strength: 100%
- Ran Tests: 86 (1.37 tests per mutation)

Мутатор тус бүрийн задаргаа (`pit-B2.txt`)

| Мутатор | Үүссэн | Устгагдсан (`KILLED`) | Амьд (`SURVIVED`) | Устгалтын хувь |
| --- | --- | --- | --- | --- |
| `RemoveConditionalMutator_ORDER_ELSE` | 14 | 14 | 0 | 100% |
| `PrimitiveReturnsMutator` | 4 | 4 | 0 | 100% |
| `ConditionalsBoundaryMutator` | 14 | 14 | 0 | 100% |
| `SwitchMutator` | 1 | 1 | 0 | 100% |
| `RemoveConditionalMutator_EQUAL_ELSE` | 3 | 3 | 0 | 100% |
| `RemoveConditionalMutator_ORDER_IF` | 14 | 14 | 0 | 100% |
| `MathMutator` | 5 | 5 | 0 | 100% |
| `EmptyObjectReturnValsMutator` | 5 | 5 | 0 | 100% |
| `RemoveConditionalMutator_EQUAL_IF` | 3 | 3 | 0 | 100% |

## Хэсэг C — Гар мутацийн шалгалт, equivalent мутант ба эцсийн дүгнэлт

Гар мутацийн шалгалт:
`ScholarshipCalculator.java` дээрх `gpa >= 3.8` нөхцөлийг түр `gpa > 3.8` болгон өөрчилж `mvn test 2>&1 | tee results/mvn-test-manual-mutant.txt` ажиллуулсан. Үүнд `ScholarshipCalculatorTest.scholarship_exactBoundaries` тест `expected: <100> but was: <70>` алдаагаар унаж (`Tests run: 8, Failures: 1, Errors: 0, Skipped: 0`, `BUILD FAILURE`), манай заагийн тест гар мутацийг амжилттай илрүүлэв. Дараа нь `git restore src/main`-ээр эх кодыг буцааж сэргээлээ.

Өөрийн зохиосон Equivalent мутант:
Жишээ мутант: оноо нэмэх илэрхийлэл дээр `score` утгыг `score + 0.0` болгон өөрчлөх (`total += (score + 0.0)`).
Аливаа бодит тоон дээр `0.0`-ийг нэмэх нь математикийн хувьд тухайн тооны утгыг огт өөрчлөхгүй тул `score + 0.0` илэрхийлэл нь бүх боломжит оролтын хувьд анхны `score` хувьсагчтай яг ижил утга гаргана. Иймд програмын гадаад төлөв, буцах утга болон салааллын замд ямар ч ялгаа үүсэхгүй тул ямар ч нэгж тест энэ мутантыг унагаж чадахгүй.

Тайланд хавсаргасан зургууд:
- `screenshots/pit-summary.png` — `target/pit-reports/index.html` ерөнхий хураангуй (Line Coverage 100%, Mutation Coverage 100% буюу 63/63 killed).
- `screenshots/pit-details.png` — PIT мутаторын болон классын дэлгэрэнгүй тайлан.
- `screenshots/manual-mutant-fail.png` — Гар мутацийн `mvn test` үр дүн (`scholarship_exactBoundaries` унаж `BUILD FAILURE` болсон).
- `screenshots/git-restore-status.png` — `git restore src/main` болон `git status` шалгалтын зураг.

Ерөнхий дүгнэлт:
Мөрийн болон салааны хамралт (Line/Branch Coverage) нь кодын аль мөр, салаа тестээр гүйгдсэнийг л харуулдаг бол Mutation Coverage нь тестүүд кодын логикийн жижиг өөрчлөлт (алдаа)-ийг илрүүлж унагаж чадаж буй эсэхийг бодитоор хэмждэг. Эхний шатанд Line Coverage 100% (25/25) байсан ч сул assertion болон заагийн тест дутуугаас mutation score ердөө 27% (17/63), B1 үе шатанд 48% (30/63) байв. Нарийн утгын `assertEquals` болон зааг утгын тестүүдийг нэмснээр B2 үе шатанд нийт 63 мутантыг 100% устгаж, мөн гар мутацийг бодит тестээр унагаан баталгаажууллаа. Ялангуяа AI ашиглан хурдан хугацаанд тест бичүүлэх үед гаднаасаа бүх тест давж, өндөр line coverage харагдах ч логикийн зааг болон алдааг үл тоосон сул assertion үүсэх эрсдэлтэй байдаг. Иймд AI-аар бичүүлсэн тестийн чанарыг зөвхөн pass/fail эсвэл мөрийн бүрхэлтээр бус, харин mutation score-оор шалгаж баталгаажуулах нь бодит дефект илрүүлэх чадварыг бодитоор үнэлэхэд зайлшгүй шаардлагатай.
