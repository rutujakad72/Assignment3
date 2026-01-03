import java.util.Scanner;
public class ArithmaticOperation{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two digits:");
		int a=sc.nextInt();
		int b=sc.nextInt();

		System.out.println("enter operator:");
		char op=sc.next().charAt(0);

		switch(op)
		{
			case '+':{
					int result=a+b;
					System.out.println(result);
					break;
				}
			case '-':{
					int result=a-b;
					System.out.println(result);
					break;
				}
			case '*':{
					int result=a*b;
					System.out.println(result);
					break;
				}
			case '/':{
					int result=a/b;
					System.out.println(result);
					break;
				}
			case '%':{
					int result=a%b;
					System.out.println(result);
					break;
				}
			default:System.out.println("invalid input");
		}
	}
}
