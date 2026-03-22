import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        miniCalculator();
    }
    public static void miniCalculator(){
        Scanner sc = new Scanner(System.in);
        boolean isOn=true;
        while(isOn){
            boolean isCorrect=false;
            boolean isCorrectNum =false;
            boolean isCorrectOn=false;
            double num1=0;
            double num2=0;
            double result=0;
            char action=' ';
            System.out.println("Введите первое чилос: ");
            num1=sc.nextDouble();
            sc.nextLine();
            while(!isCorrect){
                System.out.println("Выберите действие(+,-,*,/): ");
                action=sc.nextLine().charAt(0);
                if(action!= '+' && action!='-' && action!='*' && action!='/'){
                    System.out.println("Неверный ввод попробуй ещё раз!");
                }else{
                    isCorrect=true;
                }
            }
            while(!isCorrectNum){
                System.out.println("Введите второе число: ");
                num2= sc.nextDouble();
                sc.nextLine();
                if(action=='/'&& num2==0){
                    System.out.println("Нельзя делить на ноль!Введите другое число!");
                }else{
                    isCorrectNum=true;
                }
            }
            if(action=='+'){
                result=num1+num2;
                System.out.println(num1+" "+action+" "+num2+" = "+result);
            }else if(action=='-'){
                result=num1-num2;
                System.out.println(num1+" "+action+" "+num2+" = "+result);
            }else if(action=='*'){
                result=num1*num2;
                System.out.println(num1+" "+action+" "+num2+" = "+result);
            }else if(action=='/'){
                result=num1/num2;
                System.out.println(num1+" "+action+" "+num2+" = "+result);
            }
            System.out.println();
            int choice=0;
            while (!isCorrectOn){
                System.out.println("Продолжить? \n 1: Да \n 2: Нет");
                choice= sc.nextInt();
                if (choice==1){
                    isCorrectOn=true;
                }else if(choice==2){
                    isCorrectOn=true;
                    isOn=false;
                    System.out.println("Завершение работы...");
                }else{
                    System.out.println("Неверный ввод попробуйте ещё раз!");
                }
            }
        }
    }
}