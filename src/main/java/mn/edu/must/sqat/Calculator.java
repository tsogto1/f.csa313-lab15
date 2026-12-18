package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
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
     * Хоёр тооны үржвэрийг буцаана.
     * Үржвэр нь {@code int} төрлийн хязгаараас хэтэрвэл доод 32 битийг хадгална.
     * Жишээлбэл, {@code Integer.MAX_VALUE * 2} нь {@code -2} болно.
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бүхэл тоон хуваалтын үр дүнг тэг рүү тасална.
     * {@code Integer.MIN_VALUE / -1} үед 2147483648 нь {@code int} төрөлд багтахгүй тул
     * {@code Integer.MIN_VALUE} буцаана.
     *
     * @throws IllegalArgumentException хуваагч тэг бол
     */
        public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }

}
