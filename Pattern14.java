public class Pattern14{
	public static void main(String[] args){
		int n = 5;
		
		//upper triangle
        for(int i = 1; i <= n; i++){

            //left triangle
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
			System.out.println();
		}	
	}
}
/*
*
**
***
****
*****
*****
****
***
**
*
*/