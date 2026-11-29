package mn.edu.must.sqat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new ScholarshipCalculator();
    }

    // ---- letterGrade: муж ба яг зааг утгууд (0, 60, 70, 80, 90, 100) ----

    @Test
    void letterGrade_returnsExactGradeForRanges() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_exactBoundaries() {
        assertEquals("A", calc.letterGrade(100.0));
        assertEquals("A", calc.letterGrade(90.0));
        assertEquals("B", calc.letterGrade(89.99));
        assertEquals("B", calc.letterGrade(80.0));
        assertEquals("C", calc.letterGrade(79.99));
        assertEquals("C", calc.letterGrade(70.0));
        assertEquals("D", calc.letterGrade(69.99));
        assertEquals("D", calc.letterGrade(60.0));
        assertEquals("F", calc.letterGrade(59.99));
        assertEquals("F", calc.letterGrade(0.0));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-0.01));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(100.01));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    // ---- gpa: бүх үсгэн дүнгийн оноо ба дундаж тооцоолол ----

    @Test
    void gpa_exactValuesForAllGrades() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}), 0.0001);
        assertEquals(1.5, calc.gpa(new double[]{75, 65}), 0.0001);
        assertEquals(0.0, calc.gpa(new double[]{40}), 0.0001);
        assertEquals(2.0, calc.gpa(new double[]{92, 82, 72, 62, 50}), 0.0001);
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    // ---- scholarship: бүх дүрэм, нөхцөл ба зааг утгууд ----

    @Test
    void scholarship_exactValuesForAllBranches() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_exactBoundaries() {
        // Хязгаарын зөвшөөрөгдөх доод/дээд утгууд (gpa = 0, gpa = 4, credits = 0)
        assertEquals(0, calc.scholarship(0.0, 0, false));
        assertEquals(100, calc.scholarship(4.0, 15, false));

        // 100%-ийн зааг: gpa >= 3.8 && credits >= 15
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(70, calc.scholarship(3.79, 15, false));
        assertEquals(70, calc.scholarship(3.8, 14, false));

        // 70%-ийн зааг: gpa >= 3.4 && credits >= 12
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.39, 12, false));
        assertEquals(50, calc.scholarship(3.4, 11, false));

        // 50%-ийн зааг: gpa >= 3.0
        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(0, calc.scholarship(2.99, 20, false));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(-0.01, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.01, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }
}