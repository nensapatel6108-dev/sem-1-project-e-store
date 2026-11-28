import java.util.Scanner;

public class Store {
    static {
        System.out.println("wellcome");
    }
    public static void main(String[] args) {
        Order o = new Order();
    }
}
class Management{

    int id;
    String name;
    double price;

    public Management() {
    }

    public Management(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}
class Order extends Management{

    Scanner sc = new Scanner(System.in);
    Order(){

        int choice;
        System.out.println("........MENU........");
        System.out.println("1.Give order");
        System.out.println("2.search order");
        System.out.println("3.delete order");
        System.out.println("4.display order");
        System.out.println("5.update order");
        System.out.println("6.exit");
        System.out.println("*********************");
        System.out.println("enter your choice");
        choice = sc.nextInt();
        do{

            switch (choice){

                case 1:
                    System.out.println("enter your id,name,price");
                    break;

                case 2:
                    break;

                case 3:
                    break;

                case 4:
                    break;

                case 5:
                    break;

                case 6:
                    break;


            }
        }while (choice == 6);
    }
}