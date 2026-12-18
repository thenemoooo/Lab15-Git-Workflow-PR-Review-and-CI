package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>add, subtract нь эхлэлийн код; multiply, divide-ыг PR #1-ээр
 * тесттэй нь хамт нэмэв.</p>
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр тооны үржвэр. */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бүхэл хуваалт: Java-гийн {@code /} шиг 0 руу тасална (divide(-7, 2) == -3).
     *
     * @throws IllegalArgumentException b == 0 үед
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }
}
