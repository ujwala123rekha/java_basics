import java.util.*;

public class java_basics{
    public static void main(String[] args){
// 1.Addition of two numbers
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter the first element: ");
     int a = sc.nextInt();
     System.out.print("Enter the Second element: ");
     int b = sc.nextInt();
     System.out.println("The sum of two numbers is " + (a+b));

// 2.Check even or odd
    System.out.print("Enter the number for checking Even or odd: ");
     int num = sc.nextInt();
     if(num%2 == 0 ){
        System.out.println("Even");
     }
     else{
        System.out.println("Odd");
     }
     //System,out.print(num%2 ==0?"Even" : "Odd");
// 3.Find the largest of two numbers
    System.out.print("Enter the two numbers to find largest number:");
    int num1 = sc.nextInt();
    int num2 = sc.nextInt();
    if(num1>num2){
        System.out.println(num1 +"is greater than"+num2);
    }
    else{
        System.out.println(num2 +"is greater than "+num1);
    }
    //System.out.println(num1>num2?num1:num2);
// 4.Find the largest among three numbers
System.out.print("Enter the elements for finding largest of three numbers ");
int c = sc.nextInt();int d= sc.nextInt();int e = sc.nextInt();
    System.out.println(a>b?((a>c ? a : c)):(b > c ? b : c));
// 5.Swap two numbers (using third variable)
    int f = sc.nextInt();
    int g = sc.nextInt();
    int temp = f;f=g;g=temp;
     System.out.println("f=" + f + " g=" + g);
// 6.Swap two numbers (without using third variable)
    int swap1 = sc.nextInt();
    int swap2 = sc.nextInt();
    swap1 = swap1^swap2;
    swap2 = swap2^swap1;
    swap1 = swap1^swap2;
     System.out.println("swap1=" + swap1 + " swap2 =" + swap2);
// 7.Factorial of a number
    System.out.print("Enter the number for factorial: ");
    int n = sc.nextInt();
    int fact =1 ;
    for(int i=1;i<=n;i++){
        fact = fact*i;
    }
    System.out.println("Factorial: " + fact);
// 8.Fibonacci series
   System.out.print("Enter the number for fibonacci series : ");
   int n1 = sc.nextInt();
   int start =0;
   int next = 1;
   for(int i=0;i<=n;i++){
    start =next;
    System.out.println(start+", ");
    next = start + next;
   }
// 9.Reverse a number
System.out.print("Reversing number: ");
  int rev = sc.nextInt();
  int l =0;
  while(rev>0){
    l =l*10+rev%10;
    rev = rev/10;
  }
  System.out.println("Reversed: " + l);
// 10.Check prime number
System.out.print("Enter the number for prime: ");
   int p =sc.nextInt();
        boolean prime = n > 1;
        for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) { prime = false; break; }
        System.out.println(prime ? "Prime" : "Not Prime");
        }
    }
}
