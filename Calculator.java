public class Calculator{
 public static void main(String[] arg){
System.out.println("*****Arithmatic Operators*****");
int a=20;
int b=10;
 int c=a+b;
 System.out.println("addition="+(a+b));

 int s=a-b;
 System.out.println("substration="+(a-b));
  
 int m=a*b;
 System.out.println("multiplication="+(a*b)); 

 int p=a/b;
 System.out.println("division="+(a/b));
 
 int mod=a%b;
 System.out.println("modulus="+(a%b));

System.out.println("*****Relational Operators*****");

 System.out.println("Equal="+(a==b));
 System.out.println(" Not Equal="+(a!=b));
 System.out.println(" Greater="+(a>b));
 System.out.println(" Less="+(a<b));
 System.out.println(" Greater Equal="+(a>=b));
 System.out.println(" Less Equal="+(a<=b));

System.out.println("*****Logical Operators*****");
 System.out.println("AND="+(a<b && b>a));
 System.out.println("OR="+(a>b || b>a));
 System.out.println("NOR="+(!(a<b)));

System.out.println("*****Increment And Decrement*****");
System.out.println("*****Post*****");
 a++;
 System.out.println("Increment="+ a);
 a--;
 System.out.println("Decrement="+ a);
 b++;
 System.out.println("Increment="+ b);
 b--;
 System.out.println("Decrement="+ b);

System.out.println("*****Pre*****");
 ++a;
 System.out.println("Increment="+ a);
 --a;
 System.out.println("Decrement="+ a);
 ++b;
 System.out.println("Increment="+ b);
 --b;
 System.out.println("Decrement="+ b);
}
}
