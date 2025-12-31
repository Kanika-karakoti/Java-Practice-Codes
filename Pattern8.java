public class Pattern8
{
	public static void main(String[] args)
	{
		int n =5;
		for(int i=1; i <=n; i++){
			for(int k = 1; k <= n-1; k++){
				System.out.print(" ");
			}
			for(int j=i; j<=i; j++){
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
/*
    *
    *
    *
    *
    *
*/