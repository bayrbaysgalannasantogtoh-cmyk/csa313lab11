#!/usr/bin/env python3
# Ashiglah: python3 scripts/mutant_table.py <mutations.xml>
# SURVIVED mutantiig mur + mutatoroor negtgeed Markdown husnegt gargana.
import sys
import xml.etree.ElementTree as ET

root = ET.parse(sys.argv[1]).getroot()
groups = {}
total = 0
for m in root.iter("mutation"):
    if m.get("status") != "SURVIVED":
        continue
    total += 1
    line = int(m.findtext("lineNumber"))
    mutator = m.findtext("mutator").split(".")[-1]
    desc = (m.findtext("description") or "").replace("|", "/")
    g = groups.setdefault((line, mutator), {"n": 0, "d": []})
    g["n"] += 1
    if desc not in g["d"]:
        g["d"].append(desc)

RULES = {
    "ConditionalsBoundaryMutator": (
        "Тест дутуу: заагийн тэмдэг (>= ↔ >, < ↔ <=) солигдоход яг зааг дээрх үр дүн өөрчлөгддөг боловч зааг утгыг шалгаагүй.",
        "B2: заагийн утга болон түүнээс ялимгүй бага/их утгын тест нэмнэ."),
    "RemoveConditionalMutator_ORDER_IF": (
        "Тест дутуу: нөхцөлийг үргэлж үнэн болгоход буцах утга өөрчлөгддөг боловч assertion сул/тухайн салаа шалгагдаагүй.",
        "B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана."),
    "RemoveConditionalMutator_ORDER_ELSE": (
        "Тест дутуу: нөхцөлийг үргэлж худал болгоход дараагийн салаа руу орж утга өөрчлөгддөг боловч assertion сул.",
        "B1/B2: салаа бүрийн оролтыг яг утгын assertEquals-ээр шалгана."),
    "RemoveConditionalMutator_EQUAL_IF": (
        "Тест дутуу: null/хоосон/зөрчлийн шалгалтыг үргэлж үнэн болгоход зан төлөв өөрчлөгддөг боловч тухайн оролтын тест дутуу.",
        "B2: null, хоосон массив, hasViolation=true тест нэмнэ."),
    "RemoveConditionalMutator_EQUAL_ELSE": (
        "Тест дутуу: шалгалтыг үргэлж худал болгоход зан төлөв өөрчлөгддөг боловч assertThrows/яг утгын шалгалт дутуу.",
        "B2: null, хоосон массив, hasViolation тестүүдийг яг утгаар шалгана."),
    "MathMutator": (
        "Тест дутуу: арифметик үйлдэл (+ → -, / → *) солигдоход голчийн утга өөрчлөгддөг боловч мужийн (0..4) шалгалт үүнийг барьдаггүй.",
        "B2: gpa-гийн яг утгыг assertEquals(…, delta)-аар, бүх үсгэн дүнгээр шалгана."),
    "PrimitiveReturnsMutator": (
        "Тест дутуу: буцах тоон утга 0 болоход зан төлөв өөрчлөгддөг боловч яг утгыг шалгаагүй.",
        "B1/B2: gpa болон scholarship-ийн яг утгыг assertEquals-ээр шалгана."),
    "EmptyObjectReturnValsMutator": (
        "Тест дутуу: String буцаах утга \"\" болоход зан төлөв өөрчлөгддөг боловч letterGrade-ийн яг үсгийг шалгаагүй.",
        "B1: letterGrade-ийн яг \"A\"/\"B\"/\"C\"/\"D\"/\"F\" assertEquals."),
    "SwitchMutator": (
        "Тест дутуу: switch-ийн case/default солигдоход голч өөрчлөгддөг боловч бүх үсгэн дүнгийн оноог шалгаагүй.",
        "B2: A, B, C, D, F бүх үсгэн дүнтэй gpa тест нэмнэ."),
}

print("| Мөр | Мутаци (PIT-ийн тайлбар) | Тоо | Ангилал ба үндэслэл | Арга хэмжээ |")
print("| --- | --- | --- | --- | --- |")
for (line, mutator), g in sorted(groups.items()):
    why, action = RULES.get(mutator, ("Тест дутуу", "Тест нэмнэ"))
    print(f"| {line} | `{mutator}`: {'; '.join(g['d'])} | {g['n']} | {why} | {action} |")
print()
print(f"Нийт амьд мутант: {total}")
