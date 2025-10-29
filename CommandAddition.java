public class CommandAddition  
{
	public static void main(String[] args) 
	{
		String x = args[0];
		String y = args[1];
		int num1 = Integer.parseInt(x);
		int num2 = Integer.parseInt(y);
		System.out.println("sum is:"+(num1 + num2));
	}
}
