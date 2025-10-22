import java.util.InputMismatchException;
import java.util.Scanner;
public class tryCatchExercise {

    public static void main(String []args) {
        Scanner input = new Scanner(System.in);


        //1111111111111111111111111111111111111111
//
//        int num1 =0 ;
//        int num2 =0 ;
//        try {
//            Scanner input = new Scanner(System.in);
//            System.out.println("enter first number  : ");
//            num1 = input.nextInt();
//            System.out.println("enter second number : ");
//            num2 = input.nextInt();
//        }catch (InputMismatchException e ){
//            System.out.println("Please enter a number  : ");
//        }
//
//        sum(num1,num2);
//        mul(num1,num2);
//        sub(num1,num2);
//        rim(num1,num2);
//
//
//        try {
//            div(num1,num2);
//        }catch(ArithmeticException e ){
//            System.out.println(e.getMessage());
//        }
//    }
//    public static void sum(int num1 , int num2){
//        int sum = num1 + num2 ;
//        System.out.println(num1+ " + "+num2 + " = "+sum);
//
//    }
//    public static void mul(int num1 , int num2){
//        int mul = num1 * num2 ;
//        System.out.println(num1+ " * "+num2 + " = "+ mul);
//    }
//    public static void sub(int num1 , int num2){
//        int sub = num1 - num2 ;
//        System.out.println(num1+ " - "+num2 + " = "+ sub);
//    }
//    public static void div(int num1 , int num2) throws ArithmeticException{
//            if(num2==0){
//                throw new ArithmeticException("can't divide by zero");
//            }
//            else{
//                int div = num1 / num2 ;
//                System.out.println(num1+ " - "+num2 + " = "+ div);
//            }
//    }
//    public static void rim(int num1 , int num2){
//       try{
//           int rim = num1 % num2 ;
//           System.out.println(num1+ " % "+num2 + " = "+rim);
//       }catch (ArithmeticException e ){
//           System.out.println("can't divide by zero");
//       }
//    }


        //2222222222222222222222222222222222222222222
//        try {
//            System.out.println("enter first number  : ");
//            int num1 = input.nextInt();
//
//            for(int i = 1 ;i<=10;i++){
//                int mul = num1*i;
//                System.out.println(num1+ "  x  "+i+ "="+mul);
//            }
//        }catch (InputMismatchException e ){
//           System.out.println("Please enter a number  : ");
//        }


        //3333333333333333333333333333333333333333333
//        try {
//            System.out.println("enter the Radius");
//            int R = input.nextInt();
//            int pii = 3;
//
//            int perimeter = 2 * pii * R;
//            int area = pii * R * R;
//
//            System.out.println("perimeter = " + perimeter);
//            System.out.println("area = " + area);
//        }catch (InputMismatchException e ){
//            System.out.println("Please enter a number  : ");
//        }

        //4444444444444444444444444444444444444444444
//        try {
//
//            System.out.println("enter the count of numbers");
//            int count = input.nextInt();
//            int sum = 0;
//            float ave;
//            for (int i = 0; i < count; i++) {
//                System.out.println("enter an integer");
//                int a = input.nextInt();
//                sum = sum + a;
//            }
//            ave = sum / count;
//            System.out.println("the average is :" + ave);
//        }catch(InputMismatchException e){
//            System.out.println("Please enter a number ");
//        }


        //5555555555555555555555555555555555555555555555555555

//        int sum;
//        boolean result = false ;
//        try {
//            System.out.println("input the first number :");
//            int n1 = input.nextInt();
//            System.out.println("input the second number :");
//            int n2 = input.nextInt();
//            System.out.println("input the third number :");
//            int n3 = input.nextInt();
//
//            sum = n1 + n2;
//            result = (sum == n3);
//
//        } catch (InputMismatchException e) {
//            System.out.println("Please enter a number ");
//            input.nextLine();
//        }
//        try {
//            if(result){
//                System.out.println("the result is :"+ result);
//
//            }
//            else {
//                throw new Exception("false ");
//            }
//
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }
//
//
//




        //66666666666666666666666666666666666666666
//        try {
//            System.out.println("input the word :");
//            String word = input.nextLine();
//            String rev = "";
//            for (int i = word.length() - 1; i >= 0; i--) {
//                rev = rev + word.charAt(i);
//
//            }
//            System.out.println("Reverse word :" + rev);
//        }catch(InputMismatchException e){
//            System.out.println("invalid input");
//        }






        //7777777777777777777777777777777777777777777
//        try {
//            System.out.println("Enter a number :");
//            int num = input.nextInt();
//            if(num%2 == 0){
//                System.out.println("The number is even ");
//            }
//
//            else{
//                throw new Exception("odd number");
//            }
//        }catch (InputMismatchException e){
//            System.out.println("invalid input");
//        }catch (Exception e ){
//            System.out.println(e.getMessage());
//        }




        //8888888888888888888888888888888888888
//        try {
//            System.out.println("Enter a temperture in Centigrade :");
//            int temp = input.nextInt();
//
//
//            int F = (temp * (9 / 5)) + 32;
//            System.out.println("temperture in fahrenheit :" + F);
//        }catch (InputMismatchException e ){
//            System.out.println("Please enter a number");
//        }


        //999999999999999999999999999999999999
//        try {
//            System.out.println("input the word :");
//            String word = input.nextLine();
//
//            System.out.println("Enter a number :");
//            int num = input.nextInt();
//
//            System.out.println(word.charAt(num));
//        }catch(InputMismatchException e){
//            System.out.println("Please enter a number");
//        }



        //10 10 10 10 10
//        try {
//            double length;
//            double width;
//            double area;
//            double perimeter;
//
//            System.out.print("Enter the length: ");
//            length = input.nextDouble();
//
//            System.out.print("Enter the width: ");
//            width = input.nextDouble();
//
//            area = length * width;
//
//            perimeter = 2 * (length + width);
//
//            System.out.println("The area : " + area);
//            System.out.println("The perimeter : " + perimeter);
//        }catch(InputMismatchException e){
//            System.out.println("Please enter a number : ");
//
//        }


        //11 11 11 11 11 11 11 11
//        try {
//            System.out.print("Input the first number: ");
//            int n1 = input.nextInt();
//
//            System.out.print("Input the second number: ");
//            int n2 = input.nextInt();
//
//            if (n1 == n2) {
//                System.out.println("n1 == n2");
//            }
//            if (n1 > n2) {
//                System.out.println("n1 > n2");
//            }
//            if (n1 >= n2) {
//                System.out.println("n1 >= n2");
//            }
//            if (n1 < n2) {
//                System.out.println("n1 < n2");
//            }
//            if (n1 <= n2) {
//                System.out.println("n1 <= n2");
//            }
//            if (n1 != n2) {
//                System.out.println("n1 != n2");
//            }
//        }catch(InputMismatchException e ){
//            System.out.println("invalid input");
//        }



        //12 12 12 12 12 12 12
//        try {
//            System.out.println("input the number of seconds :");
//            int sec = input.nextInt();
//
//            int hours = sec / 3600;
//            int minutes = (sec % 3600) / 60;
//            int seconds = sec % 60;
//
//            System.out.printf("%02d:%02d:%02d\n", hours, minutes, seconds);
//
//        } catch (InputMismatchException e) {
//            System.out.println("Please enter number");
//        }


        //13 13 13 13 13 13 13
//        try {
//            System.out.print("Input first number: ");
//            int n1 = input.nextInt();
//
//            System.out.print("Input second number: ");
//            int n2 = input.nextInt();
//
//            System.out.print("Input third number: ");
//            int n3 = input.nextInt();
//
//            System.out.print("Input fourth number: ");
//            int n4 = input.nextInt();
//
//            if (n1 == n2 && n2 == n3 && n3 == n4) {
//                System.out.println("Numbers are equal");
//            } else {
//                System.out.println("Numbers are not equal");
//            }
//
//        } catch (InputMismatchException e) {
//            System.out.println("Please enter valid numbers only");
//        }



        //14 14 14 14 14
//        try {
//            System.out.print("Input a number: ");
//            int num = input.nextInt();
//
//            if (num > 0) {
//                System.out.println("Number is positive");
//            } else if (num < 0) {
//                throw new Exception("Number is negative");
//            } else {
//                throw new Exception("Number is zero");
//            }
//
//        } catch (InputMismatchException e) {
//            System.out.println("Please enter a valid number!");
//        } catch (Exception e) {
//            System.out.println("Error: " + e.getMessage());
//        }



        //15 15 15 15 15 15 15
//        int num;
//        int positive = 0;
//        int negative = 0;
//        int zero = 0;
//
//        System.out.println("Enter numbers and enter -1 to stop:");
//
//        while (true) {
//            try {
//                num = input.nextInt();
//
//                if (num == -1) {
//                    break;
//                } else if (num > 0) {
//                    positive++;
//                } else if (num < 0) {
//                    negative++;
//                } else {
//                    zero++;
//                }
//
//            } catch (InputMismatchException e) {
//                System.out.println(" Please enter a valid number");
//                input.nextLine();
//            }
//        }
//
//        System.out.println(positive + " positives");
//        System.out.println(zero + " zeros");
//        System.out.println(negative + " negatives");


        //16 16 16 16 16 16 16 16 16
//        try {
//            System.out.print("Input an integer: ");
//            int number = input.nextInt();
//
//            int reversed = 0;
//            while (number != 0) {
//                int digit = number % 10;
//                reversed = reversed * 10 + digit;
//                number = number / 10;
//            }
//
//            System.out.println("Reversed number: " + reversed);
//
//        } catch (InputMismatchException e) {
//            System.out.println(" Please enter a valid integer");
//        }



        //17 17 17 17 17 17 17
//        try {
//            System.out.print("How many numbers will you enter? ");
//            int count = input.nextInt();
//            System.out.print("Enter number 1: ");
//            int num = input.nextInt();
//
//            int largest = num;
//            int smallest = num;
//            int temp;
//
//            for (int i = 2; i <= count; i++) {
//                System.out.print("Enter number " + i );
//                temp = input.nextInt();
//                if (temp > largest) {
//                    largest = temp;
//                }
//                if (temp < smallest) {
//                    smallest = temp;
//                }
//            }
//            System.out.println("The large" + largest);
//            System.out.println("The small" + smallest);
//        } catch (InputMismatchException e) {
//            System.out.println("Please enter numbers only ");
//        }



        //18 18 18 18 18 18 18 18
//        try {
//            System.out.print("Enter String: ");
//            String text = input.nextLine();
//
//            int count = 0;
//
//            for (int i = 0; i < text.length(); i++) {
//                if (text.charAt(i) == 'a') {
//                    count++;
//                }
//            }
//            System.out.println("Number of a's: " + count);
//        } catch (Exception e) {
//            System.out.println("Something went wrong ");
//        }


    }
}
