package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>Бүх үйлдэл int төрлийн хүрээнд ажиллана. Үр дүн int-д багтахгүй бол
 * Java-гийн дүрмээр халина (overflow), exception шидэхгүй.</p>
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
     * Бүхэл тоон хуваалт, бутархай хэсгийг 0-ийн зүг таслана: divide(-7, 2) == -3.
     *
     * <p>Цорын ганц халих тохиолдол: divide(Integer.MIN_VALUE, -1) == Integer.MIN_VALUE.</p>
     *
     * @throws IllegalArgumentException b == 0 үед
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /**
     * a тоо b-ийн хэдэн хувь болох, ж: percentOf(25, 200) == 12.5.
     *
     * @return хувь; b == 0 үед хувь тодорхойгүй тул тохиролцоогоор 0
     */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
