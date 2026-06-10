import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("""
                     Main Menu
                
                1) Math Problems1
                2) Math Problems2
                3) Quit
               
                """);

        String choice = scanner.nextLine();

        switch (choice){
            case "1":
                System.out.println("""
                          Math Problems1 Menu
                        1) Product of two numbers problem
                        2) Division of two numbers problem
                        3) Quit
                        """);
                String choice2 = scanner.nextLine();

                switch (choice2){
                    case "1":
                        System.out.println("enter firsts number");
                        int num1 = scanner.nextInt();
                        System.out.println("enter second number");
                        int num2 = scanner.nextInt();
                        int result1 = num1 * num2;
                        System.out.println(" The Result is: "+ result1);
                        break;
                    case "2":
                        System.out.println("enter firsts number");
                        int num3 = scanner.nextInt();
                        System.out.println("enter second number");
                        int num4 = scanner.nextInt();
                        int result2 = num3 / num4;
                        System.out.println("Your result is: " + result2);
                        break;
                    case "3":
                        break;
                }
                break;
            case "2":
                System.out.println("""
                          Math Problems2 Menu
                        
                        1) Area of a circle Problem
                        2) Circumference of a circle problem
                        3) Quit
                       
                        """);
                String choice3 = scanner.nextLine();

                switch (choice3){
                    case "1":
                        System.out.println("Enter the radius");
                        double radius = scanner.nextInt();
                        double area = Math.PI * radius * radius;
                        System.out.println("The area is: " + area);
                        break;
                    case "2":
                        System.out.println("Enter the radius");
                        double radius1 = scanner.nextInt();
                        double circumference = 2 * Math.PI * radius1;
                        System.out.println("The circumference is: " + circumference);
                        break;
                    case "3":
                        break;

                }
                break;
            case "3":
                break;
            default:
                System.err.println("Invalid Input");
        }

    }
}
