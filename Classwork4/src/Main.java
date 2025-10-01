import java.util.Scanner;

// Наследование
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите данные авто");
        System.out.println("Введите марку");
        String marka = sc.nextLine();
        System.out.println("Введите номер");
        String number = sc.nextLine();
        System.out.println("Введите Вин");
        String vin = sc.nextLine();
        System.out.println("Введите год");
        int year = sc.nextInt();
        System.out.println("Введите Объем");
        double vol = sc.nextDouble();
        System.out.println("Введите Цену");
        int price = sc.nextInt();
        System.out.println("Введите Пробег");
        int km = sc.nextInt();
        Avto a = new Avto(marka,number,vin,year,vol,price,km);
        System.out.println("Данные авто");
        System.out.println(a.toString());
        String q = sc.nextLine();
        System.out.println("Введите ФИО водителя");
        String f = sc.nextLine();
        System.out.println("Введите стоимость за км");
        int pricekm = sc.nextInt();
        System.out.println("Данные авто");
        System.out.println(a.toString());
        Taxi t = new Taxi(marka,number,vin,year,vol,price,km,pricekm);
        System.out.println("Введите расстояние");
        double km1=sc.nextInt();
        System.out.println("Стоимость поездки"+t.stoim(km1)+"\n За вами приедет"+ t.getDriver());
        System.out.print("Данные такси");
        System.out.println(t.toString());
    }
}