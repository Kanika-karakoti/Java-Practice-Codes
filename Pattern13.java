public class Pattern13{
	public static void main(String[] args){
		int n = 5;
		
		//upper triangle
        for(int i = 1; i <= n; i++){

            //left triangle
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }

            //spaces between triangles
            for(int k = 1; k <= (n - i) * 2; k++){
                System.out.print(" ");
            }

            //right triangle
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
			System.out.println();
		}	
		//lower
		for(int i = n; i >= 1; i--){

            //left triangle
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }

            //spaces
            for(int k = 1; k <= (n - i) * 2; k++){
                System.out.print(" ");
            }

            //right triangle
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
			System.out.println();
		}
	}
}
/*
*        *
**      **
***    ***
****  ****
**********
**********
****  ****
***    ***
**      **
*        *
*/