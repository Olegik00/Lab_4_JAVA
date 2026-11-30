package Lab_4;

public class Complex {
    private final double x; // Действительная часть
    private final double y; // Мнимая часть

    public Complex(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Complex(double x) {
        this(x, 0.0);
    }

    public double getRe() { return x; }
    public double getIm() { return y; }

    // Модуль и аргумент (нужны для тригонометрической формы и функций)
    public double abs() {
        return Math.hypot(x, y); // sqrt(x^2 + y^2)
    }

    public double arg() {
        return Math.atan2(y, x); // Точный угол в радианах с учётом квадранта
    }

    // Комплексное сопряжение
    public Complex conjugate() {
        return new Complex(x, -y);
    }

    // Сложение (с Complex и с double)
    public Complex add(Complex other) {
        return new Complex(this.x + other.x, this.y + other.y);
    }
    public Complex add(double val) {
        return new Complex(this.x + val, this.y);
    }

    // Вычитание
    public Complex sub(Complex other) {
        return new Complex(this.x - other.x, this.y - other.y);
    }
    public Complex sub(double val) {
        return new Complex(this.x - val, this.y);
    }

    // Умножение
    public Complex mul(Complex other) {
        return new Complex(
            this.x * other.x - this.y * other.y,
            this.x * other.y + this.y * other.x
        );
    }
    public Complex mul(double val) {
        return new Complex(this.x * val, this.y * val);
    }

    // Деление (в методичке опечатка y2^3 в знаменателе, математически верно x2^2 + y2^2)
    public Complex div(Complex other) {
        double denom = other.x * other.x + other.y * other.y;
        if (denom == 0) throw new ArithmeticException("Деление на ноль");
        return new Complex(
            (this.x * other.x + this.y * other.y) / denom,
            (other.x * this.y - this.x * other.y) / denom
        );
    }
    public Complex div(double val) {
        if (val == 0) throw new ArithmeticException("Деление на ноль");
        return new Complex(this.x / val, this.y / val);
    }

    // Проверка на равенство
    public boolean equals(Complex other) {
        if (other == null) return false;
        return Double.compare(this.x, other.x) == 0 && Double.compare(this.y, other.y) == 0;
    }

    // Алгебраическая форма
    public String toAlgebraicString() {
        if (y == 0) return String.format("%.3f", x);
        if (x == 0) return String.format("%.3fi", y);
        return String.format("%.3f %s %.3fi", x, (y >= 0 ? "+" : "-"), Math.abs(y));
    }

    // Тригонометрическая форма
    public String toTrigonometricString() {
        double r = abs();
        double phi = arg();
        return String.format("%.3f * (cos(%.3f) + i*sin(%.3f))", r, phi, phi);
    }

    @Override
    public String toString() {
        return toAlgebraicString();
    }
}
