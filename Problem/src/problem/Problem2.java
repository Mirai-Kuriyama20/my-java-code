package problem;

public class Problem2 {
    public static void main(String[] args){
        Problem2 ki = new Problem2();
        //ki.replace("Your name");
        ki.array1(6,6);
        ki.array2(6,6);
        ki.array3(5,5);
        ki.array4(4,4);
        ki.array5(5,5);
        ki.array6(4,4);
        ki.array7(6,6);
        ki.array8(8,8);

    }


    public void replace(String name) {
        String Name = name.replace("ab", "bc");
    }
    public void array1(int a, int b){
        char[][] star = new char[a][b];
        for(int i = 0; i< star.length; i++){
            System.out.println();
            for(int j = 0; j< star[0].length; j++){
                if(i==0||i== star.length-1||j==0||j== star[0].length-1){
                    star[i][j] = '*';
                }
                else{
                    star[i][j] = ' ';
                }
                System.out.print(star[i][j]+" ");
            }
        }
        System.out.println();
    }
    public void array2(int a,int b){
        int[][] number =new int[a][b];
        for(int i=0; i< number.length;i++){
            System.out.println();
            for(int j=0;j< number[0].length;j++){
                if(i>=j) {
                number[i][j] = 1 + i;
                System.out.print(number[i][j]+" ");
            }
            }
        }
        System.out.println();
    }
    public void array3(int a,int b){
        int[][] number = new int[a][b];
        for(int i=0; i< number.length;i++){
            for(int j=0;j< number[0].length;j++){
                if(i>=j){
                    number[i][j] = j+1;
                    System.out.print(number[i][j]+" ");
                }
            }
        System.out.println();
        }
        System.out.println();
    }
    public void array4(int a,int b){
        int[][] number = new int[a][b];
            for(int i=0;i< number.length;i++){
                for(int j=0;j< number[0].length;j++){
                    if(i<=j){
                        number[i][j] = (j+1)-i;
                        System.out.print(number[i][j]+" ");
                    }
                }
            System.out.println();
            }
        System.out.println();
    }
    public void array5(int a,int b){
        int[][] number = new int[a][b];
        int count =0;
        for(int i=0;i<number.length;i++){
            for(int j=0;j< number[0].length;j++){
             if(i>=j){
                 number[i][j] = count++;
                 System.out.print(number[i][j]+" ");
             }
            }
        System.out.println();
        }
        System.out.println();
    }
    public void array6(int a,int b){
        char[][] number = new char[a][b];
        for(int i=0;i< number.length;i++){
            for(int j=0;j< number[0].length;j++){
                if(i>=j){
                    if((i+j)%2==0){
                        number[i][j] ='1';
                    }
                    else{
                        number[i][j] = '0';
                    }
                }
                else{
                    number[i][j] = ' ';
                }
        System.out.print(number[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public void array7(int a, int b){
        char[][] star = new char[a][b];
        for(int i = 0; i< star.length; i++){
            for(int j = 0; j< star[0].length; j++){
                if(j==0||j== star.length-1||i==j){
                    star[i][j] ='*';
                }
                else{
                    star[i][j] =' ';
                }
            System.out.print(star[i][j]+" ");
            }
        System.out.println();
        }
        System.out.println();
    }
    public void array8(int a,int b){
        char[][] star = new char[a][b];
        for(int i=0;i<star.length;i++){
            for(int j=0;j< star[0].length;j++){
                if(j<= (star.length)/2){
                    star[i][j] = '*';
                }
                else if(j>= (star.length)/2){
                    star[i][j] = '*';
                }
                else{
                    star[i][j] = ' ';
                }
            System.out.print(star[i][j]+" ");
            }
        System.out.println();
        }
    }
}