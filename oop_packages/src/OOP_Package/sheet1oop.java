package OOP_Package;
//  Name : Sama Zeitoun
//  ID   : 245040

//  To run a specific problem code please select it and type Ctrl + /
//  and Comment it back again using Ctrl + / to run other problems
//  and Make sure the code isn't selected when running it
//  because it will cause errors.
//  Thank you

/*  Problem 1 :-
    Write a program that displays ( Welcome to Java,
    Welcome to Computer Science, and Programming is fun. )
*/

// public class sheet1oop {
//     public static void main(String[] args){
//         System.out.println("Welcome to Java\nWelcome to Computer Science\nProgramming is fun.");
//     }
// }



/*  Problem 2
    Write a program that displays the following pattern:
          A
        A   A
       A A A A
      A       A
*/

// public class sheet1oop{
//     public static void main(String[] args){
//         System.out.println("    A  ");
//         System.out.println("  A   A");
//         System.out.println(" A A A A");
//         System.out.println("A       A");
//     }
// }



/*  Problem 3
    Write a program that displays the following table:
    a a^2 a^3
    1 1 1
    2 4 8
    3 9 27
    4 16 64
*/

// public class sheet1oop{
//     public static void main(String[] args){
//         for (int a=1; a<=4; a++){
//             System.out.println(a+" "+a*a+" "+a*a*a);
//         }
//     }
// }



/*  Problem 4
    Write a program that displays the area and perimeter of a circle that
    has a radius of 5.5 using the following formula:
    perimeter = 2 * radius * p
    area = radius * radius * p
*/

// public class sheet1oop{
//     public static void main(String [] args){
//         double r=5.5;
//         double perimeter=2*r*(22/7);
//         double area=r*r*(22/7);
//         System.out.println("Area = "+area+"\nPerimeter = "+perimeter);
//     }
// }



/*  Problem 5
    Assume a runner runs 14 kilometers in 45 minutes and 30 seconds.
    Write a program that displays the average speed in miles per hour.
    (Note that 1 mile is 1.6 kilometers.)
 */

// import java.util.Scanner;
// public class sheet1oop{
//     public static void main(String[] args){
//         Scanner input= new Scanner(System.in);
//         System.out.print("Enter distance in KM : ");
//         double distance=input.nextDouble();
//         System.out.print("Enter time in minutes and seconds : ");
//         double min=input.nextDouble();
//         double sec=input.nextDouble();
//         double miles=distance/1.6;
//         double time=(min/60)+(sec/3600);
//         System.out.println("Average Speed : "+miles/time);
//     }
// }



/*  Problem 6
    Write a program that reads a Celsius degree in a double value from
    the console, then converts it to Fahrenheit and displays the result.
    The formula for the conversion is as follows:
    fahrenheit = (9 / 5) * celsius + 32
 */

// import java.util.Scanner;
// public class sheet1oop{
//     public static void main(String[] args){
//         Scanner input=new Scanner(System.in);
//         System.out.print("Enter Celsius Degree : ");
//         double c=input.nextDouble();
//         double f=(9 / 5) * c + 32;
//         System.out.println("Fahrenheit : "+f);
//     }
// }



/*  Problem 7
    Write a program that reads a number in feet, converts it to meters,
    and displays the result. One foot is 0.305 meter.
 */

// import java.util.Scanner;
// public class sheet1oop{
//     public static void main(String[] args){
//         Scanner input=new Scanner(System.in);
//         System.out.print("Enter distance in feet : ");
//         double f=input.nextDouble();
//         System.out.println("Distance in meters : "+f*0.305);
//     }
// }



/*  Problem 8
    Write a program that converts pounds into kilograms. The program
    prompts the user to enter a number in pounds, converts it to
    kilograms, and displays the result. One pound is 0.454 kilograms.
 */

// import java.util.Scanner;
// public class sheet1oop{
//     public static void main(String[] args){
//         Scanner input=new Scanner(System.in);
//         System.out.print("Enter Pounds : ");
//         double p=input.nextDouble();
//         System.out.println("In Kilograms : "+p*0.454);
//     }
// }



/*  Problem 9
    Write a program that calculates the energy needed to heat water from
    an initial temperature to a final temperature. Your program should
    prompt the user to enter the amount of water in kilograms and the
    initial and final temperatures of the water. The formula to compute
    the energy is:
    Q = M * (finalTemperature – initialTemperature) * 4184
    where M is the weight of water in kilograms, temperatures are in
    degrees Celsius, and energy Q is measured in joules.
 */

// import java.util.Scanner;
// public class sheet1oop{
//     public static void main(String[] args){
//         Scanner input=new Scanner(System.in);
//         System.out.print("Enter the weight of water in kilograms : ");
//         double m=input.nextDouble();
//         System.out.print("Enter initial temperature in celsius : ");
//         double it=input.nextDouble();
//         System.out.print("Enter final temperature in celsius : ");
//         double ft=input.nextDouble();
//         double e = m * (ft - it) * 4184;
//         System.out.println("Energy needed to heat water : "+e+" joules");
//     }
// }



/*  Problem 10
    Given an airplane’s acceleration a and take-off speed v, you can
    compute the minimum runway length needed for an airplane to take
    off using the following formula:
    length = v2 / 2a
    Write a program that prompts the user to enter v in meters/second
    (m/s) and the acceleration a in meters/second squared (m/s2 ), and
    displays the minimum runway length.
 */

// import java.util.Scanner;
// public class sheet1oop{
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.print("Enter take-off speed of the airplane : ");
//         double v=input.nextDouble();
//         System.out.print("Enter acceleration : ");
//         double a=input.nextDouble();
//         double l=(v*v)/(2*a);
//         System.out.println("Minimum runway length needed : "+l);
//     }
// }



/*  Problem 11
    If you know the balance and the annual percentage interest rate, you
    can compute the interest on the next monthly payment using the
    following formula:
    interest = balance * (annualInterestRate/1200)
    Write a program that reads the balance and the annual percentage
    interest rate and displays the interest for the next month.
 */

// import java.util.Scanner;
// public class sheet1oop{
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.print("Enter Balance : ");
//         double b=input.nextDouble();
//         System.out.print("Enter Annual Interest Rate : ");
//         double air=input.nextDouble();
//         double i= b * (air/1200);
//         System.out.println("Interest : "+i);
//     }
// }



/*  Problem 12
    Write a program that reads in investment amount, annual interest
    rate, and number of years, and displays the future investment value
    using the following formula:
    futureInvestmentValue = investmentAmount * (1 +
    monthlyInterestRate)numberOfYears*12
    For example, if you enter amount 1000, annual interest rate 3.25%,
    and number of years 1, the future investment value is 1032.98.
 */

// import java.util.Scanner;
// import java.lang.Math;
// public class sheet1oop{
//     public static void main(String[] args) {
//         Scanner input=new Scanner(System.in);
//         System.out.print("Enter Investment Amount : ");
//         double ia=input.nextDouble();
//         System.out.print("Enter Annual Interest Rate : ");
//         double air=input.nextDouble();
//         System.out.print("Enter number of years : ");
//         int noy=input.nextInt();
//         double fi= ia*(Math.pow((1+(air/1200)),12*noy));
//         System.out.println("Future Investment : "+ fi);
//     }
// }
