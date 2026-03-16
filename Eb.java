import java.io.*;
class Eb
{
public static void main(String args[])throws IOException
{
InputStreamReader isr=new InputStreamReader(System.in);
BufferedReader br=new BufferedReader(isr);

System.out.println("Government of tamilnadu");
System.out.println("Electricity Board");
System.out.println("-----------------------");
System.out.println("Bill Receipt");
System.out.println("-----------------------");

System.out.println("Enter the EB no:");
String s1=br.readLine();
int a=Integer.parseInt(s1);

System.out.println("Enter the customer name:");
String s2=br.readLine();

System.out.println("Enter the Previous unit");
String s3=br.readLine();
int m1=Integer.parseInt(s3);

System.out.println("Enter the current unit:");
String s4=br.readLine();
int m2=Integer.parseInt(s4);

System.out.println("Report");

int ut=m2-m1;
System.out.println("unit consumed in this mounth:"+ut);

int at=ut*5;
System.out.println("Amount to be paid:"+at);

}

}