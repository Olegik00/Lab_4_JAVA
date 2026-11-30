package Lab_4;

public class ComplexMath {
    private ComplexMath() {}

    // Формула Эйлера: e^(i*x) = cos(x) + i*sin(x)
    public static Complex euler(double x) {
        return new Complex(Math.cos(x), Math.sin(x));
    }

    // e^z = e^x * (cos(y) + i*sin(y))
    public static Complex exp(Complex z) {
        double ex = Math.exp(z.getRe());
        return new Complex(ex * Math.cos(z.getIm()), ex * Math.sin(z.getIm()));
    }

    // sin(z) = (e^(i*z) - e^(-i*z)) / (2*i)
    public static Complex sin(Complex z) {
        Complex i = new Complex(0, 1);
        Complex iz = i.mul(z);
        Complex minusIz = i.mul(-1).mul(z);
        return exp(iz).sub(exp(minusIz)).div(new Complex(0, 2));
    }

    // cos(z) = (e^(i*z) + e^(-i*z)) / 2
    public static Complex cos(Complex z) {
        Complex i = new Complex(0, 1);
        Complex iz = i.mul(z);
        Complex minusIz = i.mul(-1).mul(z);
        return exp(iz).add(exp(minusIz)).div(2.0);
    }

    // tan(z) = sin(z) / cos(z)
    public static Complex tan(Complex z) {
        return sin(z).div(cos(z));
    }

    // ctan(z) (в методичке опечатка arctan, по формуле cos/sin — это котангенс)
    public static Complex ctan(Complex z) {
        return cos(z).div(sin(z));
    }

    // sh(z) = (e^z - e^(-z)) / 2
    public static Complex sh(Complex z) {
        return exp(z).sub(exp(z.mul(-1))).div(2.0);
    }

    // ch(z) = (e^z + e^(-z)) / 2
    public static Complex ch(Complex z) {
        return exp(z).add(exp(z.mul(-1))).div(2.0);
    }

    // th(z) = sh(z) / ch(z)
    public static Complex th(Complex z) {
        return sh(z).div(ch(z));
    }

    // cth(z) = ch(z) / sh(z)
    public static Complex cth(Complex z) {
        return ch(z).div(sh(z));
    }
}
