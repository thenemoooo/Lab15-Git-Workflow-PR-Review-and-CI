package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин: int-ийн дөрвөн үйлдэл.
 *
 * <p>Бүх арга Java-гийн int арифметикийг дагана. Цорын ганц онцгой тохиолдол нь
 * 0-д хуваах бөгөөд {@link #divide(int, int)} үед IllegalArgumentException шиднэ.</p>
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

    /**
     * Хоёр тооны үржвэр.
     *
     * <p>add, subtract-тэй адил int-ийн арифметик: хязгаараас хэтэрвэл exception шидэлгүй
     * эргэж ороно (multiply(65536, 65536) == 0).</p>
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бүхэл хуваалт: Java-гийн {@code /} шиг 0 руу тасална (divide(-7, 2) == -3).
     *
     * <p>Цорын ганц overflow: divide(Integer.MIN_VALUE, -1) нь Integer.MIN_VALUE буцаана.</p>
     *
     * @throws IllegalArgumentException b == 0 үед
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /** a нь b-ийн хэдэн хувь вэ; b == 0 үед 0 буцаана. */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
