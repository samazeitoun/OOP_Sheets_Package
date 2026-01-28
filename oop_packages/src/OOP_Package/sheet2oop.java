package OOP_Package;
//  Name : Sama Zeitoun
//  ID   : 245040

//  To run a specific problem code please select it and type Ctrl + /
//  and Comment it back again using Ctrl + / to run other problems
//  and Make sure the code isn't selected when running it
//  because it will cause errors.
//  Thank you

/*  Problem 1
    Write a Java program that creates a function disFun() to calculate the
    discount for a fixed purchase amount stored in a variable.
    If the amount is greater than 1000 the discount is 15%, otherwise it is 5%.
    Return the value of purchase after discount.
 */

// import java.util.Scanner;
// public class sheet2oop{
//     public static double disFun(double amount){
//         double newAmount;
//         if (amount>1000){
//             newAmount=amount-(amount*0.15);
//         }
//         else{
//             newAmount=amount-(amount*0.05);
//         }
//         return newAmount;
//     }
//     public static void main(String[] args) {
//         Scanner input=new Scanner(System.in);
//         System.out.print("Enter Purchase Amount : ");
//         double purchase=input.nextDouble();
//         System.out.println("Amount after Discount : "+disFun(purchase));
//     }
// }



/*  Problem 2
    Write a Java program that uses two fixed numbers stored in variables num1
    and num2 to calculate the value of 𝑛𝑢𝑚1 power 𝑛𝑢𝑚2 with a function called
    powFun().
 */

// import java.lang.Math;
// public class sheet2oop{
//     public static int powFun(int n1,int n2){
//         return (int) Math.pow(n1,n2);
//     }
//     public static void main(String[] args) {
//         int num1=2;
//         int num2=3;
//         System.out.println(powFun(num1,num2));
//     }
// }



/*  Problem 3
    Write a Java program that creates a function called multTable() to calculate
    and print the values of the multiplication table for a fixed number stored in a
    variable.
 */

// public class sheet2oop{
//     public static void multTable(int n){
//         System.out.println("+++++++++ Multiplication Table "+n+" +++++++++");
//         for (int c=1; c<=10; c++){
//             System.out.println(n+" x "+c+" = "+n*c);
//         }
//     }
//     public static void main(String[] args) {
//         int num=3;
//         multTable(num);
//     }
// }



/*  Problem 4
    Write a Java program that creates a function gradeFun() to calculate the
    percentage and grade for a student using fixed marks of five subjects
    (programming, discrete, math, linear, physics).
    The percentage is the average of the marks, and the grade is:
    o Percentage >= 90% → Grade is A
    o Percentage >= 80% → Grade is B
    o Percentage >= 70% → Grade is C
    o Percentage >= 60% → Grade is D
    o Percentage >= 50% → Grade is E
    o Percentage < 50% → Grade is F
 */

// public class sheet2oop{
//     public static String gradeFun(double pper,double dper, double mper, double lper, double phper){
//         double totalPercent= (pper+dper+mper+lper+phper)/5;
//         String Grade;
//         if (totalPercent>=90)
//             Grade="A";
//         else if(totalPercent>=80)
//             Grade="B";
//         else if(totalPercent>=70)
//             Grade="C";
//         else if(totalPercent>=60)
//             Grade="D";
//         else if(totalPercent>=50)
//             Grade="E";
//         else if(totalPercent<50)
//             Grade="F";
//         else
//             Grade="Invalid";
//         return Grade;
//     }
//     public static void main(String[] args) {
//         int prog_per=70;
//         int dis_per=67;
//         int math_per=50;
//         int lin_per=98;
//         int phy_per=45;
//         System.out.println("Total Grade : "+gradeFun(prog_per,dis_per,math_per,lin_per,phy_per));
//     }
// }



/*  Problem 5
    (Distance Between Points) Write a function distance that calculates the
    distance between two points (x1, y1) and (x2, y2). All numbers and return
    values should be of type float.
 */

// import java.lang.Math;
// public class sheet2oop{
//     public static float distance(float x1, float y1, float x2, float y2){
//         return (float) Math.sqrt(((y2-y1)*(y2-y1))+((x2-x1)*(x2-x1)));
//     }
//     public static void main(String[] args) {
//         float x1=2, x2=4, y1=6, y2=8;
//         System.out.println("Distance : "+distance(x1,y1,x2,y2));
//     }
// }



/*  Problem 6
    Write a Java program that stores 5 fixed elements in an array and finds their
    average.
 */

// public class sheet2oop{
//     public static double average(double[]nums){
//         double sum=0,count=0;
//         for (int i=0; i<nums.length; i++){
//             sum+=nums[i];
//             count+=1;
//         }
//         return sum/count;
//     }
//     public static void main(String[] args) {
//         double [] arr={34,56.8,23,890,14.73};
//         System.out.println("Average of Array : "+average(arr));
//     }
// }



/*  Problem 7
    Write a Java program that stores 10 fixed elements in an array and finds the
    multiplication of even values and odd values separately.
 */

// public class sheet2oop{
//     public static void Mult(int [] arr){
//         int multEven=1, multOdd=1;
//         for (int c=0; c<arr.length; c++){
//             if (arr[c]%2==0){
//                 multEven*=arr[c];
//             }
//             else if(arr[c]%2!=0){
//                 multOdd*=arr[c];
//             }
//         }
//         System.out.println("Multiplication of Even Numbers : "+multEven);
//         System.out.println("Multiplication of Odd Numbers : "+multOdd);
//     }
//     public static void main(String[] args) {
//         int [] array={34,67,89,27,58,49,12,52,99,10};
//         Mult(array);
//     }
// }



/*  Problem 8
    Write a Java program that stores 5 fixed elements in an array and creates a
    function maxFun() to find the maximum value.
 */

// public class sheet2oop{
//     public static double maxFun(double [] arr){
//         double max=-100000000.0;
//         for (int i=0; i<arr.length; i++){
//             if (arr[i]>max)
//                 max=arr[i];
//         }
//         return max;
//     }
//     public static void main(String[] args) {
//         double [] array={23,45,56,987,10};
//         System.out.println("Maximum Number : "+maxFun(array));
//     }
// }