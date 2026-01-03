import java.util.Scanner;
public class OperationTwoNumber{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two digit:");
		int x=sc.nextInt();
		int y=sc.nextInt();

		System.out.println("choose an operation");
		System.out.println("1.Equality");
		System.out.println("2.Less Than");
		System.out.println("3.Quotient and Remainder");
		System.out.println("4.Range");
		System.out.println("5.Swap");

		System.out.println("enter choice:");
		int choice=sc.nextInt();

		switch(choice)
		{
			case 1:{
				if(x==y)
					System.out.println("x is equal to y");
				else
					System.out.println("x is not equal to y");
				break;
				}
			case 2:{
				if(x<y)
					System.out.println("x is less than y");
				else
					System.out.println("x is not less than y");
				break;
				}
			case 3:{
				if(y!=0){
					System.out.println("Quotient="+(x/y));
					System.out.println("Remainder="+(x%y));
					}
				else
					System.out.println("division by zero is not allow");
				break;
				}
			case 4:{
				System.out.println("enter a number to check:");
				int num=sc.nextInt();
				if(num>=x && num<=y || num>=y && num<=x)
					System.out.println("number lie between x to y");
				else
					System.out.println("number not lie between x to y");
				break;
				}
			case 5:{
				int temp=x;
				x=y;
				y=temp;
				System.out.println("a after swapping:"+x);
				System.out.println("b after swapping:"+y);
				break;
				}
			default:System.out.println("	invalid choice");
		}
	}
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		