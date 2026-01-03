import java.util.Scanner;
public class CircleMenu{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter radius:");
		double r=sc.nextDouble();
		double pi=3.14;
		System.out.println("1.area of circle");
		System.out.println("2.circumference of circle");
		System.out.println("3.volume of circle");
	
		System.out.println("enter choice:");
		int choice=sc.nextInt();

		switch(choice)
		{
			case 1:{
				double area=pi*r*r;
				System.out.println(area);
				break;	
				}
		
		case 2:{
				double circumference=2*pi*r;
				System.out.println(circumference);
				break;	
				}
		case 3:{
				double volume=((4.0/3)*pi*r*r*r*r);
				System.out.println(volume);
				break;	
				}
		default:System.out.println("invalid choice");
		}
	}
}
		
		
		