Lab 11 — Mutation Testing (PIT)
Хэсэг A — Амьд мутантуудын ангилал

`mvn test-compile org.pitest:pitest-maven:mutationCoverage` ажиллуулсны дараа `target/pit-reports/index.html` тайланг шинжилж, анхны сул assertion-уудын улмаас амьд (`SURVIVED`) үлдсэн мутантуудыг ангилсан[cite: 11, 14].

Ангиллын хүснэгт

| Мутант / Мөр | Мутацийн өөрчлөлт | Ангилал | Товч тайлбар |
| --- | --- | --- | --- |
| `letterGrade` нөхцөлүүд | Буцах үсгэн дүн / заагийн нөхцөл (`>= 90, 80, 70, 60`) | Сул assertion (`assertNotNull`) ба зааг дутуу | Эхэндээ зөвхөн `assertNotNull` шалгасан тул буруу дүн буцаасан ч давдаг байсан; заагийн утгууд дутуу байсан |
| `gpa` тооцоолол & `switch` | `+=` оноо нэмэх, хуваалт (`/ scores.length`), `switch` салаа | Сул assertion (`assertTrue` муж) ба тест дутуу | Зөвхөн `0..4` муж дотор байгааг шалгасан тул нарийн утга ба мутаци унаагүй |
| `scholarship` дүрэм & зааг | `gpa >= 3.8 && credits >= 15`, `>= 3.4 && >= 12`, `>= 3.0`, `hasViolation` | Сул assertion (`assertTrue` муж) ба зааг дутуу | Яг босго утга (`3.8`, `15`, `3.4`, `12`, `3.0`) болон түүнээс ялимгүй зөрүүтэй утгуудыг шалгаагүй |


Хэсэг B1 — Assertion-уудыг яг утгын `assertEquals` болгосон үр дүн

`ScholarshipCalculatorTest.java` доторх сул шалгалтуудыг яг утгын `assertEquals` болгон шинэчилж, `results/pit-B1.txt` тайланг хадгалсан.

Line Coverage:** 25/25 (100%)
Generated Mutations:** 63
Killed Mutations:** 30 (48%)
Survived Mutations:** 33
No Coverage:** 0
Test Strength:** 48%
Ran Tests:** 95 (1.51 tests per mutation)


Хэсэг B2 — Зааг утгын болон бүх үсгэн дүн/нөхцөлийн тестүүдийн үр дүн (`results/pit-B2.txt`)

Зааг утгууд (`0`, `59.99`, `60`, `69.99`, `70`, `79.99`, `80`, `89.99`, `90`, `100`, `3.8`, `3.79`, `15`, `14`, `3.4`, `3.39`, `12`, `11`, `3.0`, `2.99`), бүх үсгэн дүн/оноо болон хүчингүй оролтын тестүүдийг бүрэн нэмсний дараа `results/pit-B2.txt` тайланг гаргалаа[cite: 15].

Ерөнхий статистик (`pit-B2.txt`)

line Coverage:** 25/25 (100%)
Generated Mutations:** 63
Killed Mutations:** 63 (100%)
Survived Mutations:** 0
No Coverage:** 0
Test Strength:** 100%
Ran Tests:** 86 (1.37 tests per mutation)[cite: 15]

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
| `RemoveConditionalMutator_EQUAL_IF` | 3 | 3 | 0 | 100%|


Хэсэг C — Гар мутацийн шалгалт ба эцсийн дүгнэлт

`ScholarshipCalculator.java` дээрх `gpa >= 3.8` нөхцөлийг түр `gpa > 3.8` болгон өөрчилж `mvn test 2>&1 | tee results/mvn-test-manual-mutant.txt` ажиллуулсан. Үүнд `ScholarshipCalculatorTest.scholarship_exactBoundaries` тест `expected: <100> but was: <70>` алдаагаар унаж (`Tests run: 8, Failures: 1, Errors: 0, Skipped: 0`, `BUILD FAILURE`), манай заагийн тест гар мутацийг амжилттай илрүүлэв. Дараа нь `git restore src/main`-ээр эх кодыг буцааж сэргээлээ[cite: 17].

Тайланд хавсаргасан зургууд

PIT HTML тайлангийн ерөнхий хураангуй (`target/pit-reports/index.html`):** Line Coverage 100% ба Mutation Coverage 100% (63/63 killed) харагдах зураг.
PIT мутаторын болон классын дэлгэрэнгүй тайлан:** Бүх мутаторууд 100% устгагдсаныг харуулсан зураг.
Гар мутацийн `mvn test` үр дүн (`results/mvn-test-manual-mutant.txt`):** `scholarship_exactBoundaries` унаж `BUILD FAILURE` болсон терминалын зураг.
`git status` / `git restore src/main` шалгалтын зураг:** `src/main` хэвийн сэргээгдэж, commit-д орох файлууд цэгцтэй байгааг харуулсан зураг.

Ерөнхий дүгнэлт

Мөрийн бүрхэлт (Line Coverage) 100% байсан ч сул assertion болон заагийн тест дутуу үед мутацийн устгалт 48% байсан бол яг утгын `assertEquals` болон зааг утгын тестүүдийг нэмснээр нийт 63 мутантыг 100% устгаж, мөн гар мутацийг бодит тестээр унагаан баталгаажууллаа.
