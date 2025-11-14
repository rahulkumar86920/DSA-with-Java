class Pattern_Basic {
    public static void Patterns() {
        // this is for the star pattern
        /*
         * for(int i=1;i<=50;i++){
         * for(int j=1;j<=i;j++){
         * System.out.print("* ");
         * }
         * System.out.println();
         * }
         */

        // this is for the inverted star pattern
        /*
         * for(int i=1;i<=4;i++){
         * for(int j=1;j<=4-i+1;j++){
         * System.out.print("* ");
         * }
         * System.out.println();
         * }
         */

        // print half pyramid pattern

        /*
         * for(int i=1;i<=4;i++){
         * for(int j=1;j<=i;j++){
         * System.out.print(j + " ");
         * }
         * System.out.println();
         * }
         */

        // program to print the character pattern
        /*
         * char ch = 'A';
         * for(int i=1;i<=4;i++){
         * for(int j=1;j<=i;j++){
         * System.out.print(ch +" ");
         * ch++;
         * }
         * System.out.println();
         * }
         */

        // program to print the hellop reactangle
        /*
         * int rows = 4;
         * int cols = 5;
         * 
         * for(int i=1;i<=rows;i++){
         * for(int j=1;j<=cols;j++){
         * if (i==1 || i==rows || j==1 || j==cols ) {
         * System.out.print(" * ");
         * }
         * else{
         * System.out.print(" ");
         * 
         * }
         * 
         * }
         * System.out.println();
         * }
         */

    }
 
    public static void InveretdRightTriangle() {

        // program to print the inverted right triangle
        int n=4;
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }


    // method to print the pyramid 
    public static void pyramid(){
        int n=5;
        // for number of rows 
        for(int i=1;i<=n;i++){
            // for printing the empty space
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
              // for printing actual stars
                for(int k=1;k<=(2*i-1);k++){
                    System.out.print("*");
                }
                System.out.println();
        }
    }
    public static void main(String[] args) {

        pyramid();
    }
}