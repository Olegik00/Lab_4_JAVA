package Lab_4;
import java.nio.charset.Charset;
import java.util.Scanner;

public class Car {
    private static final Scanner scan = new Scanner(System.in, Charset.forName("CP866"));
    private String gosNum;
    private final String markName;
    public enum TypeOfCar {
        Car, Truck, Bus
    };
    private final TypeOfCar type;
    private String color;
    private int powerEngine;
    private final int countWheel;
    public Car(){
        System.out.print("Введите марку автомобиля: ");
        this.markName = scan.nextLine();
        System.out.print("Введите вид автомобиля: ");
        this.type = TypeOfCar.valueOf(scan.nextLine());
        System.out.print("Введите цвет автомобиля: ");
        this.color = scan.nextLine();
        System.out.print("Введите мощность автомобиля: ");
        this.powerEngine = scan.nextInt();
        System.out.print("Введите количество колёс автомобиля: ");
        this.countWheel = CheckCount();
        this.gosNum = GosRegex();
    }

    private int CheckCount(){
        int count = scan.nextInt();
        while (true){
            if (!(count >= 4 && count % 2 == 0)){
                System.out.print("Попробуйте повторить ввод, количество колёс от 4 и чётное: ");
                count = scan.nextInt();
            }
            else{
                scan.nextLine();
                return count;
            }
        }
    }

    private String GosRegex(){
        System.out.print("Хотите получить госномер для авто? Введите (Да)/(Нет)");
        String choice = scan.nextLine();
        if (choice == null || !choice.equalsIgnoreCase("Да")){
            return null;
        }
        while(true){
            System.out.print("Введите ваш гос номер: ");
            String gosNum = scan.nextLine();
            if (gosNum.matches("^[АВЕКМНОРСТУХ] \\d{3} [АВЕКМНОРСТУХ]{2} \\d{2,3} RUS$")){
                return gosNum;
            }
            else{
                System.out.println("Некорректный ввод");
            }
        }
    }

    public void SetGosNum(){
        String newGosNum = GosRegex();
        if (!(newGosNum == null)){
            this.gosNum = newGosNum;
        }
        else{
            System.out.println("Вы решили не изменять номер");
        }
    }

    public String GetGosNum(){
        return this.gosNum;
    }

    public void SetColor(){
        System.out.print("Введите цвет автомобиля: ");
        String color = scan.nextLine();
        while (color == null || color.isBlank()){
            System.out.print("Введите цвет автомобиля пж: ");
            color = scan.nextLine();
        }
        this.color = color;
    }

    public String GetColor(){
        return this.color;
    }

    public void SetPowerEngine(){
        System.out.print("Введите мощность автомобиля: ");
        this.powerEngine = scan.nextInt();
        scan.nextLine();
    }
    
    public int GetPowerEngine(){
        return this.powerEngine;
    }

    public String GetMarkName(){
        return this.markName;
    }

    public TypeOfCar GetTypeOfCar(){
        return this.type;
    }

    public int GetCountWheel(){
        return this.countWheel;
    }

    @Override 
    public String toString(){
        return "CarStats{" + 
        "марка='" + markName + '\'' + 
        ", вид=" + type +
        ", цвет='" + color + '\'' +
        ", мощность=" + powerEngine +
        ", колёс=" + countWheel +
        ", госномер='" + (gosNum != null ? gosNum : "нет") + '\'' +
        '}';
    }

}
