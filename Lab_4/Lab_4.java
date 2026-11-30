package Lab_4;
import java.util.Scanner;

public class Lab_4 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        boolean flag = true;
        while (flag){
            System.out.print("Выберите номер задания для просмотра, 0 - выход из программы: ");
            int UserChoice = scan.nextInt();
            scan.nextLine();
            switch(UserChoice){
                case 0:
                    flag = false;
                    break;
                case 1:
                    Car myCar = new Car();
                    System.out.println("\n--- Изменение характеристик ---");
                    myCar.SetGosNum();
                    myCar.SetColor();
                    myCar.SetPowerEngine();
                    System.out.println(myCar);
                    break;
                case 2:
                    Complex z1 = new Complex(3, 4);
                    Complex z2 = new Complex(1, -2);
                    System.out.println("z1 = " + z1.toAlgebraicString() + " | Триг: " + z1.toTrigonometricString());
                    System.out.println("Сумма: " + z1.add(z2));
                    System.out.println("Частное: " + z1.div(z2));
                    System.out.println("Сопряжённое: " + z1.conjugate());
                    break;

                case 3:
                    Complex z = new Complex(1, Math.PI / 2);
                    System.out.println("exp(z) = " + ComplexMath.exp(z));
                    System.out.println("sin(z) = " + ComplexMath.sin(z));
                    System.out.println("cos(z) = " + ComplexMath.cos(z));
                    System.out.println("Эйлер(pi) = " + ComplexMath.euler(Math.PI));
                    break;

                case 4:
                case 5:
                case 6:
                    Engine eng1 = new Engine("SN-101", 150, 2.0, "Бензин", 4);
                    Engine eng2 = new Engine("SN-202", 320, 6.5, "Дизель", 8);
                    PassengerCar pCar = new PassengerCar("Toyota", "Белый", eng1, "А 123 ВС 61 RUS", "Седан");
                    Bus bus = new Bus("ЛИАЗ", "Жёлтый", eng2, 6, "В 555 ЕК 61 RUS", 45);
                    SpecialCar spec = new SpecialCar("Ford", "Синий", eng1, 4, "А 1234 61 RUS", "Полиция");
                    System.out.println(pCar);
                    System.out.println(bus);
                    System.out.println(spec);
                    break;

                case 7:
                    AutoBase base = new AutoBase(5);
                    Engine e = new Engine("EN-99", 180, 2.4, "Бензин", 4);
                    base.addCar(new PassengerCar("Kia", "Чёрный", e, "Е 111 КХ 61 RUS", "Универсал"));
                    base.addCar(new Truck("КАМАЗ", "Оранжевый", e, 6, "М 777 ОР 61 RUS", 15.0));
                    base.sendToTrip(0);
                    base.sendToRepair(1);
                    base.printOnBaseCars();
                    base.printInTripCars();
                    base.printInRepairCars();
                    break;

                case 8:
                case 9:
                    Curve[] curves = {
                        new Curve("y(x) = x", "Синий"),
                        new Curve("y(x) = x^2", "Красный"),
                        new Curve("y(x) = 2^x", "Зелёный")
                    };
                    Plot plot = new Plot(
                        "Графики элементарных функций",
                        new Axes("X", "Y", -6, 6, -5, 30),
                        new Grid(2.0, 5.0, true),
                        curves,
                        new Legend("Сверху по центру", curves)
                    );
                    plot.draw();
                    break;

            }
        }
        scan.close();
    }
}