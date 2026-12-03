# Lab 11 — Mutation Testing (PIT)

Оюутны нэр: Н.Баярбаясгалан
Оюутны код: B242270012

## Орчны хувилбар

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

## Эхний хэмжилт (Starter)

JaCoCo (`results/jacoco-start.csv`): Line 25/25 (100%), Branch 38/41.

![JaCoCo starter](screenshots/jacoco-start.png)

PIT (`results/pit-start.txt`): Generated 63, Killed 17 (27%), Survived 46, No Coverage 0, Test Strength 27%, Ran 97 tests.

Line Coverage 100%, Branch 38/41 байсан ч Mutation Coverage ердөө 27% байна. Энэ нь тестүүд кодын мөр бүрийг ажиллуулсан боловч үр дүнг зөвхөн `assertNotNull`, `assertTrue(муж)` зэргээр сул шалгаж, заагийн утгыг шалгаагүйг харуулж байна. Хамралт нь "ажилласан эсэх"-ийг, mutation score нь "алдааг барьж чадах эсэх"-ийг хэмждэг.

## Хэсэг A — 46 амьд мутантын ангилал

Эх сурвалж: `results/pit-start.txt` дахь 46 SURVIVED мутант (мөр + мутатороор нэгтгэсэн, `scripts/mutant_table.py`-ээр PIT-ийн `mutations.xml`-ээс үүсгэсэн).

Мутатороор: `RemoveConditionalMutator_ORDER_IF` 10, `ConditionalsBoundaryMutator` 13, `RemoveConditionalMutator_ORDER_ELSE` 9, `EmptyObjectReturnValsMutator` 5, `PrimitiveReturnsMutator` 4, `MathMutator` 2, `SwitchMutator` 1, `RemoveConditionalMutator_EQUAL_IF` 1, `RemoveConditionalMutator_EQUAL_ELSE` 1 (нийт 46).

| Мөр | Мутаци (PIT-ийн тайлбар) | Тоо | Ангилал ба үндэслэл | Арга хэмжээ |
| --- | --- | --- | --- | --- |
| 20 | `ConditionalsBoundaryMutator`: changed conditional boundary | 2 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 23 | `ConditionalsBoundaryMutator`: changed conditional boundary | 1 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 23 | `EmptyObjectReturnValsMutator`: replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | 1 | Тест дутуу: String буцаах утга "" болоход зан төлөв өөрчлөгддөг боловч letterGrade-ийн яг үсгийг шалгаагүй. | B1: letterGrade-ийн яг "A"/"B"/"C"/"D"/"F" assertEquals. |
| 23 | `RemoveConditionalMutator_ORDER_ELSE`: removed conditional - replaced comparison check with false | 1 | Тест дутуу: нөхцөлийг үргэлж худал болгоход дараагийн салаа руу орж утга өөрчлөгддөг боловч assertion сул. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 23 | `RemoveConditionalMutator_ORDER_IF`: removed conditional - replaced comparison check with true | 1 | Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 24 | `ConditionalsBoundaryMutator`: changed conditional boundary | 1 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 24 | `EmptyObjectReturnValsMutator`: replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | 1 | Тест дутуу: String буцаах утга "" болоход зан төлөв өөрчлөгддөг боловч letterGrade-ийн яг үсгийг шалгаагүй. | B1: letterGrade-ийн яг "A"/"B"/"C"/"D"/"F" assertEquals. |
| 24 | `RemoveConditionalMutator_ORDER_ELSE`: removed conditional - replaced comparison check with false | 1 | Тест дутуу: нөхцөлийг үргэлж худал болгоход дараагийн салаа руу орж утга өөрчлөгддөг боловч assertion сул. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 24 | `RemoveConditionalMutator_ORDER_IF`: removed conditional - replaced comparison check with true | 1 | Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 25 | `ConditionalsBoundaryMutator`: changed conditional boundary | 1 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 25 | `EmptyObjectReturnValsMutator`: replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | 1 | Тест дутуу: String буцаах утга "" болоход зан төлөв өөрчлөгддөг боловч letterGrade-ийн яг үсгийг шалгаагүй. | B1: letterGrade-ийн яг "A"/"B"/"C"/"D"/"F" assertEquals. |
| 25 | `RemoveConditionalMutator_ORDER_ELSE`: removed conditional - replaced comparison check with false | 1 | Тест дутуу: нөхцөлийг үргэлж худал болгоход дараагийн салаа руу орж утга өөрчлөгддөг боловч assertion сул. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 25 | `RemoveConditionalMutator_ORDER_IF`: removed conditional - replaced comparison check with true | 1 | Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 26 | `ConditionalsBoundaryMutator`: changed conditional boundary | 1 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 26 | `EmptyObjectReturnValsMutator`: replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | 1 | Тест дутуу: String буцаах утга "" болоход зан төлөв өөрчлөгддөг боловч letterGrade-ийн яг үсгийг шалгаагүй. | B1: letterGrade-ийн яг "A"/"B"/"C"/"D"/"F" assertEquals. |
| 26 | `RemoveConditionalMutator_ORDER_ELSE`: removed conditional - replaced comparison check with false | 1 | Тест дутуу: нөхцөлийг үргэлж худал болгоход дараагийн салаа руу орж утга өөрчлөгддөг боловч assertion сул. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 26 | `RemoveConditionalMutator_ORDER_IF`: removed conditional - replaced comparison check with true | 1 | Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 27 | `EmptyObjectReturnValsMutator`: replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | 1 | Тест дутуу: String буцаах утга "" болоход зан төлөв өөрчлөгддөг боловч letterGrade-ийн яг үсгийг шалгаагүй. | B1: letterGrade-ийн яг "A"/"B"/"C"/"D"/"F" assertEquals. |
| 36 | `SwitchMutator`: Changed switch default to be first case | 1 | Тест дутуу: switch-ийн case/default солигдоход голч өөрчлөгддөг боловч бүх үсгэн дүнгийн оноог шалгаагүй. | B2: A, B, C, D, F бүх үсгэн дүнтэй gpa тест нэмнэ. |
| 38 | `MathMutator`: Replaced double addition with subtraction | 1 | Тест дутуу: арифметик үйлдэл (+ → -, / → *) солигдоход голчийн утга өөрчлөгддөг боловч мужийн (0..4) шалгалт үүнийг барьдаггүй. | B2: gpa-гийн яг утгыг assertEquals(…, delta)-аар, бүх үсгэн дүнгээр шалгана. |
| 40 | `MathMutator`: Replaced double addition with subtraction | 1 | Тест дутуу: арифметик үйлдэл (+ → -, / → *) солигдоход голчийн утга өөрчлөгддөг боловч мужийн (0..4) шалгалт үүнийг барьдаггүй. | B2: gpa-гийн яг утгыг assertEquals(…, delta)-аар, бүх үсгэн дүнгээр шалгана. |
| 44 | `PrimitiveReturnsMutator`: replaced double return with 0.0d for mn/edu/must/sqat/ScholarshipCalculator::gpa | 1 | Тест дутуу: буцах тоон утга 0 болоход зан төлөв өөрчлөгддөг боловч яг утгыг шалгаагүй. | B1/B2: gpa болон scholarship-ийн яг утгыг assertEquals-ээр шалгана. |
| 48 | `ConditionalsBoundaryMutator`: changed conditional boundary | 2 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 48 | `RemoveConditionalMutator_ORDER_IF`: removed conditional - replaced comparison check with true | 1 | Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 51 | `RemoveConditionalMutator_EQUAL_ELSE`: removed conditional - replaced equality check with false | 1 | Тест дутуу: шалгалтыг үргэлж худал болгоход зан төлөв өөрчлөгддөг боловч assertThrows/яг утгын шалгалт дутуу. | B2: null, хоосон массив, hasViolation тестүүдийг яг утгаар шалгана. |
| 51 | `RemoveConditionalMutator_EQUAL_IF`: removed conditional - replaced equality check with true | 1 | Тест дутуу: null/хоосон/зөрчлийн шалгалтыг үргэлж үнэн болгоход зан төлөв өөрчлөгддөг боловч тухайн оролтын тест дутуу. | B2: null, хоосон массив, hasViolation=true тест нэмнэ. |
| 52 | `ConditionalsBoundaryMutator`: changed conditional boundary | 2 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 52 | `PrimitiveReturnsMutator`: replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship | 1 | Тест дутуу: буцах тоон утга 0 болоход зан төлөв өөрчлөгддөг боловч яг утгыг шалгаагүй. | B1/B2: gpa болон scholarship-ийн яг утгыг assertEquals-ээр шалгана. |
| 52 | `RemoveConditionalMutator_ORDER_ELSE`: removed conditional - replaced comparison check with false | 2 | Тест дутуу: нөхцөлийг үргэлж худал болгоход дараагийн салаа руу орж утга өөрчлөгддөг боловч assertion сул. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 52 | `RemoveConditionalMutator_ORDER_IF`: removed conditional - replaced comparison check with true | 2 | Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 53 | `ConditionalsBoundaryMutator`: changed conditional boundary | 2 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 53 | `PrimitiveReturnsMutator`: replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship | 1 | Тест дутуу: буцах тоон утга 0 болоход зан төлөв өөрчлөгддөг боловч яг утгыг шалгаагүй. | B1/B2: gpa болон scholarship-ийн яг утгыг assertEquals-ээр шалгана. |
| 53 | `RemoveConditionalMutator_ORDER_ELSE`: removed conditional - replaced comparison check with false | 2 | Тест дутуу: нөхцөлийг үргэлж худал болгоход дараагийн салаа руу орж утга өөрчлөгддөг боловч assertion сул. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 53 | `RemoveConditionalMutator_ORDER_IF`: removed conditional - replaced comparison check with true | 2 | Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 54 | `ConditionalsBoundaryMutator`: changed conditional boundary | 1 | Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй. | B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ. |
| 54 | `PrimitiveReturnsMutator`: replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship | 1 | Тест дутуу: буцах тоон утга 0 болоход зан төлөв өөрчлөгддөг боловч яг утгыг шалгаагүй. | B1/B2: gpa болон scholarship-ийн яг утгыг assertEquals-ээр шалгана. |
| 54 | `RemoveConditionalMutator_ORDER_ELSE`: removed conditional - replaced comparison check with false | 1 | Тест дутуу: нөхцөлийг үргэлж худал болгоход дараагийн салаа руу орж утга өөрчлөгддөг боловч assertion сул. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |
| 54 | `RemoveConditionalMutator_ORDER_IF`: removed conditional - replaced comparison check with true | 1 | Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй. | B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана. |

Нийт амьд мутант: 46

Equivalent гэж ангилсан мутант байхгүй: 46 бүгд бодит зан төлөвийг өөрчилдөг тул тест дутуу гэж үзсэн бөгөөд B2-д 63/63 устсан нь үүнийг батална.

## Хэсэг B — Гурван хэмжилтийн явц

| Хэмжилт | Файл | Line | Killed / Generated | Mutation Coverage | Ran tests |
| --- | --- | --- | --- | --- | --- |
| Эхлэл | `results/pit-start.txt` | 25/25 | 17 / 63 | 27% | 97 |
| B1 | `results/pit-B1.txt` | 25/25 | 30 / 63 | 48% | 95 |
| B2 | `results/pit-B2.txt` | 25/25 | 63 / 63 | 100% | 86 |

Мутатор тус бүрийн устгагдсан тоо:

| Мутатор | Үүссэн | Эхлэл | B1 | B2 |
| --- | --- | --- | --- | --- |
| `RemoveConditionalMutator_ORDER_ELSE` | 14 | 5 | 9 | 14 |
| `RemoveConditionalMutator_ORDER_IF` | 14 | 4 | 8 | 14 |
| `ConditionalsBoundaryMutator` | 14 | 1 | 1 | 14 |
| `PrimitiveReturnsMutator` | 4 | 0 | 0 | 4 |
| `MathMutator` | 5 | 3 | 3 | 5 |
| `EmptyObjectReturnValsMutator` | 5 | 0 | 5 | 5 |
| `RemoveConditionalMutator_EQUAL_IF` | 3 | 2 | 2 | 3 |
| `RemoveConditionalMutator_EQUAL_ELSE` | 3 | 2 | 2 | 3 |
| `SwitchMutator` | 1 | 0 | 0 | 1 |

B1: зөвхөн `letterGrade`-ийн сул assertion-уудыг яг утгын `assertEquals` болгосон (`"A"`, `"B"`, …). Ингэснээр `EmptyObjectReturnValsMutator` 0 → 5 болсон. `gpa` болон `scholarship`-ийн assertion B1-д өөрчлөгдөөгүй тул `PrimitiveReturnsMutator` 0 хэвээр байсан.

B2: заагийн утгууд (`0`, `59.99`, `60`, `69.99`, `70`, `79.99`, `80`, `89.99`, `90`, `100`, `3.8`/`3.79`, `15`/`14`, `3.4`/`3.39`, `12`/`11`, `3.0`/`2.99`), бүх үсгэн дүнтэй `gpa`, `scholarship`-ийн яг утга болон хүчингүй оролтын тестүүдийг нэмсэн.

Эцсийн тайлан (JaCoCo Line 100%, Mutation Coverage 63/63):

![PIT summary](screenshots/pit-summary.png)
![PIT details](screenshots/pit-details.png)

## Хэсэг C — Гар мутац ба equivalent мутант

Гар мутац: `scholarship()` доторх `gpa >= 3.8`-г түр `gpa > 3.8` болгож `mvn test 2>&1 | tee results/mvn-test-manual-mutant.txt` ажиллуулсан.
`ScholarshipCalculatorTest.scholarship_exactBoundaries` тест `expected: <100> but was: <70>` алдаагаар унав (`Tests run: 8, Failures: 1`, `BUILD FAILURE`). Дараа нь `git restore src/main`-ээр кодыг сэргээж, `src/main` Starter-тэй ижил (`results/git-restore-status.txt`) болохыг баталгаажуулсан.

![Гар мутац унасан](screenshots/manual-mutant-fail.png)
![git restore ба status](screenshots/git-restore-status.png)

Өөрийн зохиосон equivalent мутант: `gpa()` доторх `default: break;`-ийг `default: total += 0;` болгох.
`total`-д 0 нэмэх нь `total`-ийн утгыг огт өөрчлөхгүй, F дүнгийн (default салаа) голчид 0 орох анхны зан төлөвтэй ижил байна. Иймд буцах утга, алдаа, салаалалт ямар ч оролтод адил тул ямар ч нэгж тест энэ мутантыг унагаж чадахгүй.

## Дүгнэлт

Line/Branch Coverage нь тестээр кодын аль мөр, салаа ажилласныг харуулдаг бол Mutation Coverage нь тест кодын жижиг алдааг бодитоор барьж унаж чадаж буйг хэмждэг. Starter дээр Line Coverage 100% (25/25), Branch 38/41 байсан ч mutation score ердөө 27% (17/63) байв. B1-д `letterGrade`-ийн assertion-уудыг яг утгын болгоход 48% (30/63) болсон. B2-д зааг утга, бүх үсгэн дүн, яг утгын шалгалт нэмэхэд 100% (63/63) болж, гар мутац `scholarship_exactBoundaries`-д баригдсан. AI-аар тест бичүүлбэл бүх тест давж, мөрийн хамралт өндөр харагдах ч заагийн утга, буцах утгыг сул шалгасан тест гарах эрсдэлтэй. Иймд AI-ийн тестийг pass/fail эсвэл Line Coverage-аар бус mutation score-оор шалгаж, амьд мутант бүрийг ангилах хэрэгтэй. Equivalent мутантыг болгоомжтой ялгах ёстой, учир нь ихэнх амьд мутант нь үнэндээ тест дутуу байдаг.
