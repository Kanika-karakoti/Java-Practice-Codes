public class Pattern10
{
    public static void main(String[] args)
    {
        int n = 5;

        for(int i = 1; i <= n; i++){

            // first part: left triangle
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }

            // second part: spaces between triangles
            for(int k = 1; k <= (n - i) * 2; k++){
                System.out.print(" ");
            }

            // third part: right triangle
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
*/
