import java.io.*;
class Arith
{
public static void main(String args[])throws IOException
{
InputStreamReader isr=new InputStreamReader(System.in);
BufferedReader br=new BufferedReader(isr);
System.out.println("Arithmetic Operation");
System.out.println("--------------------");
System.out.println("Enter the First number:");
String s1=br.readLine();
int a=Integer.parseInt(s1);
System.out.println("Enter the second number:");
String s2=br.readLine();
int b=Integer.parseInt(s2);
System.out.println("Result");
int c=a+b;
System.out.println("Add =" +c);
int d=a - b;
System.out.println("Sub =" +d);
int e=a * b;
System.out.println("mul ="+e);
int f=a / b;
System.out.println("div ="+f);
}

}